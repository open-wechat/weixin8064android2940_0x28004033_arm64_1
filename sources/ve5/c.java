package ve5;

import android.os.Build;
import com.tencent.tinker.entry.ApplicationLike;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareReflectUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public abstract class c {
    public static boolean a(ApplicationLike applicationLike, String str) {
        if (!af5.c.c(applicationLike)) {
            ShareTinkerLog.e("Tinker.LoadLibrary", "no loaded patch, skip installation.", new Object[0]);
            return false;
        }
        String strB = af5.c.b(applicationLike);
        if (ShareTinkerInternals.isNullOrNil(strB)) {
            ShareTinkerLog.e("Tinker.LoadLibrary", "failed to get current patch version.", new Object[0]);
            return false;
        }
        File patchDirectory = SharePatchFileUtil.getPatchDirectory(applicationLike.getApplication());
        if (patchDirectory == null) {
            ShareTinkerLog.e("Tinker.LoadLibrary", "failed to get current patch directory.", new Object[0]);
            return false;
        }
        File file = new File(new File(patchDirectory.getAbsolutePath() + "/" + SharePatchFileUtil.getPatchVersionDirectory(strB)).getAbsolutePath() + "/lib/lib/" + str);
        if (!file.exists()) {
            ShareTinkerLog.e("Tinker.LoadLibrary", "tinker lib path [%s] is not exists.", file);
            return false;
        }
        ClassLoader classLoader = applicationLike.getApplication().getClassLoader();
        if (classLoader == null) {
            ShareTinkerLog.e("Tinker.LoadLibrary", "classloader is null", new Object[0]);
            return false;
        }
        ShareTinkerLog.i("Tinker.LoadLibrary", "before hack classloader:" + classLoader.toString(), new Object[0]);
        try {
            Method declaredMethod = c.class.getDeclaredMethod("b", ClassLoader.class, File.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, classLoader, file);
            ShareTinkerLog.i("Tinker.LoadLibrary", "after hack classloader:" + classLoader.toString(), new Object[0]);
            return true;
        } catch (Throwable th6) {
            try {
                ShareTinkerLog.e("Tinker.LoadLibrary", "installNativeLibraryPath fail:" + file + ", thr: " + th6, new Object[0]);
                ShareTinkerLog.i("Tinker.LoadLibrary", "after hack classloader:" + classLoader.toString(), new Object[0]);
                return false;
            } catch (Throwable th7) {
                ShareTinkerLog.i("Tinker.LoadLibrary", "after hack classloader:" + classLoader.toString(), new Object[0]);
                throw th7;
            }
        }
    }

    public static void b(ClassLoader classLoader, File file) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (file == null || !file.exists()) {
            ShareTinkerLog.e("Tinker.LoadLibrary", "installNativeLibraryPath, folder %s is illegal", file);
            return;
        }
        int i16 = Build.VERSION.SDK_INT;
        if ((i16 == 25 && Build.VERSION.PREVIEW_SDK_INT != 0) || i16 > 25) {
            try {
                b.a(classLoader, file);
                return;
            } catch (Throwable th6) {
                ShareTinkerLog.e("Tinker.LoadLibrary", "installNativeLibraryPath, v25 fail, sdk: %d, error: %s, try to fallback to V23", Integer.valueOf(Build.VERSION.SDK_INT), th6.getMessage());
                a.a(classLoader, file);
                return;
            }
        }
        try {
            a.a(classLoader, file);
        } catch (Throwable th7) {
            ShareTinkerLog.e("Tinker.LoadLibrary", "installNativeLibraryPath, v23 fail, sdk: %d, error: %s, try to fallback to V14", Integer.valueOf(Build.VERSION.SDK_INT), th7.getMessage());
            Object obj = ShareReflectUtil.findField(classLoader, "pathList").get(classLoader);
            Field fieldFindField = ShareReflectUtil.findField(obj, "nativeLibraryDirectories");
            File[] fileArr = (File[]) fieldFindField.get(obj);
            ArrayList arrayList = new ArrayList(fileArr.length + 1);
            arrayList.add(file);
            for (File file2 : fileArr) {
                if (!file.equals(file2)) {
                    arrayList.add(file2);
                }
            }
            fieldFindField.set(obj, arrayList.toArray(new File[0]));
        }
    }
}

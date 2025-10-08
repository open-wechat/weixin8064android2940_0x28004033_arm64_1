package com.tencent.tinker.loader;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import dalvik.system.DelegateLastClassLoader;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes11.dex */
final class NewClassLoaderInjector {
    private NewClassLoaderInjector() {
        throw new UnsupportedOperationException();
    }

    private static ClassLoader createNewClassLoader(ClassLoader classLoader, File file, boolean z16, boolean z17, String... strArr) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ClassLoader tinkerClassLoader;
        Object obj = findField(Class.forName("dalvik.system.BaseDexClassLoader", false, classLoader), "pathList").get(classLoader);
        StringBuilder sb6 = new StringBuilder();
        if (strArr != null && strArr.length > 0) {
            for (int i16 = 0; i16 < strArr.length; i16++) {
                if (i16 > 0) {
                    sb6.append(File.pathSeparator);
                }
                sb6.append(strArr[i16]);
            }
        }
        String string = sb6.toString();
        Field fieldFindField = findField(obj.getClass(), "nativeLibraryDirectories");
        List<File> listAsList = fieldFindField.getType().isArray() ? Arrays.asList((File[]) fieldFindField.get(obj)) : (List) fieldFindField.get(obj);
        StringBuilder sb7 = new StringBuilder();
        boolean z18 = true;
        for (File file2 : listAsList) {
            if (file2 != null) {
                if (z18) {
                    z18 = false;
                } else {
                    sb7.append(File.pathSeparator);
                }
                sb7.append(file2.getAbsolutePath());
            }
        }
        String string2 = sb7.toString();
        if (!z16 || !ShareTinkerInternals.isNewerOrEqualThanVersion(27, true)) {
            tinkerClassLoader = new TinkerClassLoader(string, file, string2, classLoader);
        } else if (ShareTinkerInternals.isNewerOrEqualThanVersion(31, true)) {
            tinkerClassLoader = new DelegateLastClassLoader(string, string2, classLoader);
        } else {
            tinkerClassLoader = new DelegateLastClassLoader(string, string2, ClassLoader.getSystemClassLoader());
            Field declaredField = ClassLoader.class.getDeclaredField("parent");
            declaredField.setAccessible(true);
            declaredField.set(tinkerClassLoader, classLoader);
        }
        if (z17 && !ShareTinkerInternals.isNewerOrEqualThanVersion(26, true)) {
            findField(obj.getClass(), "definingContext").set(obj, tinkerClassLoader);
        }
        return tinkerClassLoader;
    }

    private static void doInject(Application application, ClassLoader classLoader) throws IllegalAccessException, IllegalArgumentException {
        Thread.currentThread().setContextClassLoader(classLoader);
        Context context = (Context) findField(application.getClass(), "mBase").get(application);
        try {
            findField(context.getClass(), "mClassLoader").set(context, classLoader);
        } catch (Throwable unused) {
        }
        Object obj = findField(context.getClass(), "mPackageInfo").get(context);
        findField(obj.getClass(), "mClassLoader").set(obj, classLoader);
        Resources resources = application.getResources();
        try {
            findField(resources.getClass(), "mClassLoader").set(resources, classLoader);
        } catch (Throwable unused2) {
        }
        try {
            Object obj2 = findField(resources.getClass(), "mDrawableInflater").get(resources);
            if (obj2 != null) {
                findField(obj2.getClass(), "mClassLoader").set(obj2, classLoader);
            }
        } catch (Throwable unused3) {
        }
    }

    private static Field findField(Class<?> cls, String str) throws NoSuchFieldException {
        Class<?> superclass = cls;
        while (true) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (Throwable unused) {
                if (superclass == Object.class) {
                    throw new NoSuchFieldException("Cannot find field " + str + " in class " + cls.getName() + " and its super classes.");
                }
                superclass = superclass.getSuperclass();
            }
        }
    }

    public static ClassLoader inject(Application application, ClassLoader classLoader, File file, boolean z16, List<File> list) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int size = list.size();
        String[] strArr = new String[size];
        for (int i16 = 0; i16 < size; i16++) {
            strArr[i16] = list.get(i16).getAbsolutePath();
        }
        ClassLoader classLoaderCreateNewClassLoader = createNewClassLoader(classLoader, file, z16, true, strArr);
        doInject(application, classLoaderCreateNewClassLoader);
        return classLoaderCreateNewClassLoader;
    }

    public static ClassLoader triggerDex2Oat(Context context, File file, boolean z16, String... strArr) {
        return createNewClassLoader(context.getClassLoader(), file, z16, false, strArr);
    }
}

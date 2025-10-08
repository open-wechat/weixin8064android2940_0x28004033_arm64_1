package ve5;

import com.tencent.tinker.loader.shareutil.ShareReflectUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class a {
    public static void a(ClassLoader classLoader, File file) throws IllegalAccessException, IllegalArgumentException {
        Object obj = ShareReflectUtil.findField(classLoader, "pathList").get(classLoader);
        List arrayList = (List) ShareReflectUtil.findField(obj, "nativeLibraryDirectories").get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList(2);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (file.equals((File) it.next())) {
                it.remove();
                break;
            }
        }
        arrayList.add(0, file);
        List arrayList2 = (List) ShareReflectUtil.findField(obj, "systemNativeLibraryDirectories").get(obj);
        if (arrayList2 == null) {
            arrayList2 = new ArrayList(2);
        }
        ArrayList arrayList3 = new ArrayList(arrayList.size() + arrayList2.size() + 1);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        ShareReflectUtil.findField(obj, "nativeLibraryPathElements").set(obj, (Object[]) ShareReflectUtil.findMethod(obj, "makePathElements", (Class<?>[]) new Class[]{List.class, File.class, List.class}).invoke(obj, arrayList3, null, new ArrayList()));
    }
}

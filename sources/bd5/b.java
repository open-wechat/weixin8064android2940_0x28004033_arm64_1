package bd5;

import android.os.ParcelFileDescriptor;
import com.tencent.shadow.core.common.InstalledApk;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import dalvik.system.InMemoryDexClassLoader;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public class b extends ClassLoader {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f14669a = LoggerFactory.getLogger("Shadow.ApkClassLoader");

    public b(ClassLoader classLoader) {
        super(classLoader);
    }

    public static b a(InstalledApk installedApk, String[] strArr, ParcelFileDescriptor parcelFileDescriptor) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        String string;
        Object obj;
        Object[] objArr = new Object[3];
        int i16 = 0;
        objArr[0] = installedApk.apkFilePath;
        objArr[1] = installedApk.apkFd;
        Field field = null;
        if (strArr == null) {
            string = null;
        } else {
            StringBuilder sb6 = new StringBuilder("[");
            for (int i17 = 0; i17 < strArr.length; i17++) {
                if (i17 != 0) {
                    sb6.append(", ");
                }
                sb6.append("\"");
                sb6.append(strArr[i17]);
                sb6.append("\"");
            }
            sb6.append("]");
            string = sb6.toString();
        }
        objArr[2] = string;
        Logger logger = f14669a;
        logger.info("ApkClassLoader create for path:%s, fd:%s, whiteList:%s", objArr);
        ClassLoader classLoader = b.class.getClassLoader();
        ClassLoader parent = classLoader;
        while (parent != null) {
            ClassLoader parent2 = parent.getParent();
            if (parent2 == null ? false : parent2.getClass().getName().equals("java.lang.BootClassLoader")) {
                break;
            }
            parent = parent.getParent();
        }
        if (parent == null) {
            parent = classLoader;
        }
        logger.info("hostClassLoader:" + classLoader + ", appPathClassLoader:" + parent);
        if (parcelFileDescriptor != null) {
            InMemoryDexClassLoader inMemoryDexClassLoader = new InMemoryDexClassLoader(d.c(parcelFileDescriptor), parent.getParent());
            ClassLoader classLoader2 = d.class.getClassLoader();
            ClassLoader parent3 = classLoader2.getParent();
            Field[] declaredFields = ClassLoader.class.getDeclaredFields();
            int length = declaredFields.length;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                Field field2 = declaredFields[i16];
                try {
                    boolean zIsAccessible = field2.isAccessible();
                    field2.setAccessible(true);
                    obj = field2.get(classLoader2);
                    field2.setAccessible(zIsAccessible);
                } catch (IllegalAccessException unused) {
                }
                if (obj == parent3) {
                    field = field2;
                    break;
                }
                i16++;
            }
            if (field == null) {
                throw new RuntimeException("\u5728ClassLoader.class\u4e2d\u6ca1\u627e\u5230\u7c7b\u578b\u4e3aClassLoader\u7684parent\u57df");
            }
            field.setAccessible(true);
            field.set(parent, inMemoryDexClassLoader);
        }
        ClassLoader parent4 = parent.getParent();
        logger.info("grandClassLoader:" + parent4);
        return new b(d.a(installedApk, new a(classLoader, strArr, parent4)));
    }
}

package bd5;

/* loaded from: classes11.dex */
public class a extends ClassLoader {

    /* renamed from: a */
    public final String[] f14667a;

    /* renamed from: b */
    public final ClassLoader f14668b;

    public a(ClassLoader classLoader, String[] strArr, ClassLoader classLoader2) {
        super(classLoader);
        classLoader2 = classLoader2 == null ? classLoader.getParent() : classLoader2;
        this.f14668b = classLoader2;
        b.f14669a.info("WhiteListClassLoader#mGrandClassLoader " + classLoader2);
        this.f14667a = strArr == null ? new String[0] : strArr;
    }

    @Override // java.lang.ClassLoader
    public Class loadClass(String str, boolean z16) {
        Class<?> clsFindLoadedClass = findLoadedClass(str);
        if (clsFindLoadedClass != null) {
            return clsFindLoadedClass;
        }
        String[] strArr = this.f14667a;
        int length = strArr.length;
        boolean z17 = false;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            if (str.startsWith(strArr[i16])) {
                z17 = true;
                break;
            }
            i16++;
        }
        return z17 ? super.loadClass(str, z16) : this.f14668b.loadClass(str);
    }
}

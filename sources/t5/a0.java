package t5;

/* loaded from: classes11.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    public static a0 f361453a;

    public a0(int i16) {
    }

    public static synchronized a0 c() {
        if (f361453a == null) {
            f361453a = new z(3);
        }
        return f361453a;
    }

    public static String e(String str) {
        int length = str.length();
        StringBuilder sb6 = new StringBuilder(23);
        sb6.append("WM-");
        if (length >= 20) {
            sb6.append(str.substring(0, 20));
        } else {
            sb6.append(str);
        }
        return sb6.toString();
    }

    public abstract void a(String str, String str2, Throwable... thArr);

    public abstract void b(String str, String str2, Throwable... thArr);

    public abstract void d(String str, String str2, Throwable... thArr);

    public abstract void f(String str, String str2, Throwable... thArr);
}

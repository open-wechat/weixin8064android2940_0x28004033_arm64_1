package je0;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f279565a = new ThreadLocal();

    public static a a() {
        ThreadLocal threadLocal = f279565a;
        a aVar = (a) threadLocal.get();
        threadLocal.remove();
        return aVar;
    }

    public static a b(boolean z16, a aVar) {
        aVar.c(Boolean.valueOf(z16));
        return aVar;
    }

    public static a c(float f16, a aVar) {
        aVar.c(Float.valueOf(f16));
        return aVar;
    }

    public static a d(int i16, a aVar) {
        aVar.c(Integer.valueOf(i16));
        return aVar;
    }
}

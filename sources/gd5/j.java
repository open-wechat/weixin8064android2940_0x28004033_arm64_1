package gd5;

/* loaded from: classes15.dex */
public class j {

    /* renamed from: b, reason: collision with root package name */
    public static volatile j f237614b;

    /* renamed from: a, reason: collision with root package name */
    public String f237615a = b.f237611a;

    public static j a() {
        j jVar;
        if (f237614b != null) {
            return f237614b;
        }
        synchronized (j.class) {
            if (f237614b == null) {
                f237614b = new j();
            }
            jVar = f237614b;
        }
        return jVar;
    }
}

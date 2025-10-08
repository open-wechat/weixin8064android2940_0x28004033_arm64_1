package f65;

import android.os.Looper;

/* loaded from: classes8.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final j f226142a = new j(Looper.getMainLooper(), "Vending.UI");

    /* renamed from: b, reason: collision with root package name */
    public static final j f226143b = new j(g65.b.f236433b.f236434a.getLooper(), "Vending.LOGIC");

    /* renamed from: c, reason: collision with root package name */
    public static final j f226144c = new j(g65.a.f236431b.f236432a.getLooper(), "Vending.HEAVY_WORK");

    static {
        i.f();
    }

    public abstract void a(Runnable runnable);

    public abstract void b(Runnable runnable, long j16);

    public abstract void c();

    public abstract String d();
}

package x1;

/* loaded from: classes12.dex */
public final class m implements b {

    /* renamed from: a, reason: collision with root package name */
    public static final m f419343a = new m();

    /* renamed from: b, reason: collision with root package name */
    public static final long f419344b;

    /* renamed from: c, reason: collision with root package name */
    public static final i3.s f419345c;

    /* renamed from: d, reason: collision with root package name */
    public static final i3.f f419346d;

    static {
        int i16 = z1.k.f441027d;
        f419344b = z1.k.f441026c;
        f419345c = i3.s.Ltr;
        f419346d = new i3.g(1.0f, 1.0f);
    }

    @Override // x1.b
    public long a() {
        return f419344b;
    }

    @Override // x1.b
    public i3.f getDensity() {
        return f419346d;
    }

    @Override // x1.b
    public i3.s getLayoutDirection() {
        return f419345c;
    }
}

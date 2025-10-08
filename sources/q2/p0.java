package q2;

/* loaded from: classes12.dex */
public abstract class p0 {

    /* renamed from: d, reason: collision with root package name */
    public final c1 f332453d;

    /* renamed from: e, reason: collision with root package name */
    public final v1.t f332454e;

    /* renamed from: f, reason: collision with root package name */
    public p0 f332455f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f332456g;

    public p0(c1 layoutNodeWrapper, v1.t modifier) {
        kotlin.jvm.internal.o.g(layoutNodeWrapper, "layoutNodeWrapper");
        kotlin.jvm.internal.o.g(modifier, "modifier");
        this.f332453d = layoutNodeWrapper;
        this.f332454e = modifier;
    }

    public void a() {
        this.f332456g = true;
    }

    public void b() {
        this.f332456g = false;
    }
}

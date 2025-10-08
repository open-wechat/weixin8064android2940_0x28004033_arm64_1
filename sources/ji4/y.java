package ji4;

import android.view.View;

/* loaded from: classes9.dex */
public final class y extends ei4.m {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f280318d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f280319e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f280320f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f280321g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f280322h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f280323i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f280324m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f280325n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f280326o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f280327p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f280328q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f280329r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(View v16) {
        super(v16);
        kotlin.jvm.internal.o.g(v16, "v");
        this.f280318d = oh5.h.a(new t(v16));
        this.f280319e = oh5.h.a(new q(this));
        this.f280320f = oh5.h.a(new r(this));
        this.f280321g = oh5.h.a(new m(this));
        this.f280322h = oh5.h.a(new o(this));
        this.f280323i = oh5.h.a(new v(this));
        this.f280324m = oh5.h.a(new u(this));
        this.f280325n = oh5.h.a(new x(this));
        this.f280326o = oh5.h.a(new w(this));
        this.f280327p = oh5.h.a(new n(this));
        this.f280328q = oh5.h.a(new s(v16));
        this.f280329r = oh5.h.a(new p(v16));
    }

    @Override // ei4.m
    public View h() {
        return (View) ((oh5.n) this.f280329r).getValue();
    }

    @Override // ei4.m
    public View i() {
        return (View) ((oh5.n) this.f280328q).getValue();
    }
}

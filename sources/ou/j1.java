package ou;

import com.tencent.mm.sdk.platformtools.m2;

@cv4.b
/* loaded from: classes8.dex */
public final class j1 extends bv4.w implements nu.j {

    /* renamed from: d, reason: collision with root package name */
    public boolean f322399d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f322400e = oh5.h.a(new h1(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f322401f = oh5.h.a(new f1(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f322402g = oh5.h.a(g1.f322389d);

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f322403h = oh5.h.a(new i1(this));

    public static final void aa(j1 j1Var) {
        if (j1Var.f322399d) {
            return;
        }
        oh5.g gVar = lu.e.f300530a;
        if (((Number) ((oh5.n) lu.e.f300532c).getValue()).intValue() <= 0) {
            return;
        }
        eo.d0.n("owl");
        eo.d0.n("ilink_protobuf");
        eo.d0.n("magic_brush_zidl");
        m2.j("MicroMsg.MagicFlutterPluginFeatureService", "load mb zidl lib", null);
        j1Var.f322399d = true;
    }

    public final mu.h da() {
        return (mu.h) ((oh5.n) this.f322401f).getValue();
    }

    public final mu.w fa() {
        return (mu.w) ((oh5.n) this.f322402g).getValue();
    }
}

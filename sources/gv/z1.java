package gv;

import com.tencent.mm.sdk.platformtools.m2;

@cv4.b
/* loaded from: classes8.dex */
public final class z1 extends bv4.w implements fv.w {

    /* renamed from: d, reason: collision with root package name */
    public boolean f256358d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f256359e = oh5.h.a(new x1(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f256360f = oh5.h.a(new v1(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f256361g = oh5.h.a(new u1(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f256362h = oh5.h.a(w1.f256347d);

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f256363i = oh5.h.a(new y1(this));

    public static final void aa(z1 z1Var) {
        if (z1Var.f256358d || cv.m0.f206268a.a() <= 0) {
            return;
        }
        eo.d0.n("owl");
        eo.d0.n("ilink_protobuf");
        eo.d0.n("magic_brush_zidl");
        m2.j("MicroMsg.MagicFlutterPluginFeatureService", "load mb zidl lib", null);
        z1Var.f256358d = true;
    }

    public final ev.a da() {
        return (ev.a) ((oh5.n) this.f256361g).getValue();
    }

    public final ev.b fa() {
        return (ev.b) ((oh5.n) this.f256360f).getValue();
    }

    public final lk0.p ga() {
        return (lk0.p) ((oh5.n) this.f256359e).getValue();
    }
}

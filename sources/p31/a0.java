package p31;

import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class a0 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f323980d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f323981e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f323982f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MagicBrushView f323983g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q0 f323984h;

    public a0(q0 q0Var, t0 t0Var, s0 s0Var, l0 l0Var, MagicBrushView magicBrushView) {
        this.f323984h = q0Var;
        this.f323980d = t0Var;
        this.f323981e = s0Var;
        this.f323982f = l0Var;
        this.f323983g = magicBrushView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            this.f323984h.f324046a.postToWorker(new y(this));
        } else {
            m2.s("MicroMsg.GameRecorderMgr", "hy: switch failed!", null);
            this.f323980d.a(1, -1, "view switch failed", null);
            this.f323983g.b(true, 0, new z(this));
        }
        return null;
    }
}

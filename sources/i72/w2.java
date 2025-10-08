package i72;

import com.tencent.mm.plugin.finder.live.plugin.sa;
import com.tencent.mm.plugin.finder.live.view.kc;
import md2.k4;
import zd2.d4;

/* loaded from: classes3.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f267984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f267985e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(y2 y2Var, String str) {
        super(0);
        this.f267984d = y2Var;
        this.f267985e = str;
    }

    @Override // di5.a
    public Object invoke() {
        y2 y2Var = this.f267984d;
        ((zd2.p2) y2Var.business(zd2.p2.class)).f443989s = null;
        sa saVar = (sa) y2Var.E3(sa.class);
        if (saVar != null) {
            saVar.A1();
        }
        ((d4) y2Var.business(d4.class)).Y = null;
        y2Var.R3(this.f267985e);
        kc kcVar = y2Var.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            com.tencent.mm.plugin.finder.live.view.k0.fillBlurBg$default(k0Var, ((zd2.v0) y2Var.business(zd2.v0.class)).f444185n, false, 2, null);
        }
        if (((zd2.x0) y2Var.business(zd2.x0.class)).S3()) {
            y2Var.T3(-1);
        } else if (k4.f304092a.B1()) {
            if (y2Var.f268010o == 2) {
                y2Var.f268010o = 1;
            }
            if (y2Var.f268010o == 4) {
                y2Var.f268010o = 3;
            }
            ei0.v0 v0VarD3 = y2Var.D3();
            if (v0VarD3 != null) {
                v0VarD3.f0(y2Var.f268010o, "");
            }
        }
        return oh5.f0.f319900a;
    }
}

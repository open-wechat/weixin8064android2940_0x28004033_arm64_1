package ck1;

import bu0.x2;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizContactListView;
import com.tencent.mm.ui.widget.dialog.r3;
import java.lang.ref.WeakReference;
import r53.i3;
import wq4.f56;
import wq4.f65;
import wq4.g56;
import wq4.mc4;

/* loaded from: classes7.dex */
public class s0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public String f24543d;

    /* renamed from: e, reason: collision with root package name */
    public y45.q1 f24544e;

    /* renamed from: f, reason: collision with root package name */
    public r3 f24545f;

    /* renamed from: g, reason: collision with root package name */
    public final WeakReference f24546g;

    public s0(EnterpriseBizContactListView enterpriseBizContactListView) {
        this.f24546g = new WeakReference(enterpriseBizContactListView);
    }

    public void finalize() throws Throwable {
        rg0.j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.finder.p0.CTRL_INDEX, this);
        super.finalize();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        f65 f65Var;
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.protobuf.f fVar2;
        r3 r3Var = this.f24545f;
        if (r3Var != null && r3Var.isShowing()) {
            this.f24545f.dismiss();
        }
        if (i16 == 0 && i17 == 0 && n1Var.getType() == 1394) {
            g56 g56Var = null;
            com.tencent.mm.modelbase.o oVar = ((vf3.f) n1Var).f381399e;
            f56 f56Var = (oVar == null || (fVar2 = oVar.f66620a.f66594a) == null) ? null : (f56) fVar2;
            if (oVar != null && (fVar = oVar.f66621b.f66604a) != null) {
                g56Var = (g56) fVar;
            }
            if (g56Var == null || (f65Var = g56Var.f399650d) == null || f65Var.f398833d != 0) {
                if (g56Var == null || g56Var.f399650d == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BrandService.EnterpriseBizContactListView", "chuangchen onSceneEnd type:%s, err:resp == null", Integer.valueOf(n1Var.getType()));
                    return;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BrandService.EnterpriseBizContactListView", "chuangchen onSceneEnd type:%s, err:code:%s", Integer.valueOf(n1Var.getType()), Integer.valueOf(g56Var.f399650d.f398833d));
                    return;
                }
            }
            if (f56Var.f398809e) {
                vj.o oVarB = bu0.z.b(f56Var.f398808d);
                oVarB.field_brandFlag |= 1;
                mc4 mc4Var = new mc4();
                mc4Var.f404841d = oVarB.field_brandFlag;
                mc4Var.f404842e = f56Var.f398808d;
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(47, mc4Var));
                x2.Ka().update(oVarB, new String[0]);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().k(oVarB.field_username);
                if (((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().u(oVarB.field_enterpriseFather) <= 0) {
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().k(oVarB.field_enterpriseFather);
                } else {
                    ((bu0.b1) ((bu0.e2) bv4.n0.c(bu0.e2.class))).da().b(oVarB.field_enterpriseFather);
                }
                EnterpriseBizContactListView enterpriseBizContactListView = (EnterpriseBizContactListView) this.f24546g.get();
                if (enterpriseBizContactListView == null) {
                    return;
                }
                enterpriseBizContactListView.i();
            }
        }
    }
}

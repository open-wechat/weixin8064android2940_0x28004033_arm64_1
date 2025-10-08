package ia0;

import com.tencent.mm.sdk.platformtools.m2;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import rg0.e2;
import rg0.i2;
import wq4.cc3;
import wq4.cj6;

/* loaded from: classes7.dex */
public final class p1 implements e2, i2, com.tencent.mm.modelbase.j1 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f268661d;

    @Override // rg0.i2
    public void Cf(int i16) {
        if (i16 != com.tencent.mm.sdk.platformtools.z.f182623h) {
            SimpleDateFormat simpleDateFormat = s44.r1.f351856a;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_text_state_input_level, 1) == 1) {
                m2.j("MicroMsg.TextStatusStaticCallbacks", "onClientUpgraded: " + i16 + ", " + com.tencent.mm.sdk.platformtools.z.f182623h, null);
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_text_status_permission_check_enable, false)) {
                    rg0.j1.d().g(new t54.i());
                }
                this.f268661d = true;
            }
        }
    }

    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        cj6 cj6Var;
        e64.e1 e1Var;
        m2.j("MicroMsg.TextStatusStaticCallbacks", "onSceneEnd: errType\uff1a" + i16 + " errCode:" + i17 + " errMsg:" + str + " scene:" + n1Var, null);
        if (n1Var instanceof t54.e) {
            if (i16 == 0 && i17 == 0 && (e1Var = ((t54.e) n1Var).f361619g) != null) {
                ah0.v.N("TextStatusThread", new o1(e1Var, n1Var));
                return;
            }
            return;
        }
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.modelsimple.o0 o0Var = n1Var instanceof com.tencent.mm.modelsimple.o0 ? (com.tencent.mm.modelsimple.o0) n1Var : null;
            com.tencent.mm.network.v0 reqResp = o0Var != null ? o0Var.getReqResp() : null;
            com.tencent.mm.modelbase.o oVar = reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null;
            com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
            cc3 cc3Var = fVar instanceof cc3 ? (cc3) fVar : null;
            if (cc3Var != null && (cj6Var = cc3Var.f396307e) != null) {
                if (u44.c.f369894a.d()) {
                    StringBuilder sb6 = new StringBuilder("statusData is empty ");
                    String str2 = cj6Var.P;
                    sb6.append(str2 == null || str2.length() == 0);
                    m2.j("MicroMsg.TextStatusStaticCallbacks", sb6.toString(), null);
                    ((q44.k) bv4.n0.c(q44.k.class)).da(cj6Var.P, p64.f1.a());
                } else {
                    String str3 = cj6Var.X;
                    String str4 = cj6Var.Y;
                    m2.j("MicroMsg.TextStatusStaticCallbacks", "statusID: " + str3 + ", extInfo: " + str4, null);
                    ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
                    Boolean bool = Boolean.TRUE;
                    ((f1) k0Var).Ta(str3, str4, bool, bool);
                }
            }
        }
        if (this.f268661d) {
            return;
        }
        SimpleDateFormat simpleDateFormat = s44.r1.f351856a;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_text_state_input_level, 1) == 1) {
            rg0.j1.d().g(new t54.i());
        }
    }

    @Override // rg0.e2
    public HashMap p5() {
        return ph5.c1.h(new oh5.l(1719732168, n1.f268645a));
    }
}

package bk1;

import bv4.n0;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;
import wq4.b95;
import wq4.c95;
import wq4.jk3;
import wq4.kk3;
import wq4.rk5;

/* loaded from: classes4.dex */
public class c0 extends n1 implements l0 {

    /* renamed from: f */
    public static long f16595f;

    /* renamed from: d */
    public u0 f16596d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f16597e;

    public static LinkedList K() throws Throwable {
        try {
            byte[] bArrO = w6.O(j1.u().e() + "search_biz_recommend", 0, Integer.MAX_VALUE);
            if (bArrO != null) {
                c95 c95Var = new c95();
                c95Var.parseFrom(bArrO);
                return c95Var.f396243e;
            }
        } catch (Exception e16) {
            e16.getMessage();
            m2.n("MicroMsg.BrandService.NetSceneGroupRecommendBiz", e16, "", new Object[0]);
        }
        return new LinkedList();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        f16595f = System.currentTimeMillis();
        this.f16596d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new jk3();
        lVar.f66575b = new kk3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/grouprecommendbiz";
        lVar.f66577d = 456;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f16597e = oVarA;
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 456;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            kk3 kk3Var = (kk3) this.f16597e.f66621b.f66604a;
            if (kk3Var.f403198d.f396242d > 0) {
                try {
                    w6.S(j1.u().e() + "search_biz_recommend", kk3Var.f403198d.toByteArray());
                    Iterator it = kk3Var.f403198d.f396243e.iterator();
                    while (it.hasNext()) {
                        Iterator it5 = ((b95) it.next()).f395378f.iterator();
                        while (it5.hasNext()) {
                            rk5 rk5Var = (rk5) it5.next();
                            q0 q0Var = new q0();
                            q0Var.f66410a = yy0.j1.g(rk5Var.f409118d);
                            q0Var.f66414e = rk5Var.f409133v;
                            q0Var.f66413d = rk5Var.f409134w;
                            q0Var.f66418i = -1;
                            q0Var.f66411b = 3;
                            q0Var.f66415f = 1;
                            ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
                            b1.ma().x0(q0Var);
                        }
                    }
                } catch (IOException e16) {
                    e16.getMessage();
                    m2.n("MicroMsg.BrandService.NetSceneGroupRecommendBiz", e16, "", new Object[0]);
                }
            } else {
                w6.h(j1.u().e() + "search_biz_recommend");
            }
        }
        this.f16596d.onSceneEnd(i17, i18, str, this);
    }
}

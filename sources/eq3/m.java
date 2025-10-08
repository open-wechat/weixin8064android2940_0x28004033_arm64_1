package eq3;

import bu0.x2;
import bv4.n0;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;
import nt0.w1;
import rg0.j1;
import wq4.hs6;
import wq4.i70;
import wq4.nh5;
import wq4.xq5;
import wq4.yq5;
import wq4.zq5;

/* loaded from: classes9.dex */
public class m extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public u0 f223151d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f223152e;

    /* renamed from: f */
    public List f223153f;

    /* renamed from: g */
    public int f223154g;

    /* renamed from: h */
    public int f223155h;

    public m(byte[] bArr) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new yq5();
        lVar.f66575b = new zq5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/shakeget";
        lVar.f66577d = 162;
        lVar.f66578e = 57;
        lVar.f66579f = 1000000057;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f223152e = oVarA;
        yq5 yq5Var = (yq5) oVarA.f66620a.f66594a;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        yq5Var.f415431d = nh5Var;
        yq5Var.f415432e = 1;
        try {
            hs6 hs6Var = new hs6();
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(xc3.r.INSTANCE.l());
            hs6Var.f401007f = nh5Var2;
            nh5 nh5Var3 = new nh5();
            nh5Var3.d(hs6Var.toByteArray());
            yq5Var.f415434g = nh5Var3;
        } catch (Throwable unused) {
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f223151d = u0Var;
        return dispatch(sVar, this.f223152e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 162;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        zq5 zq5Var = (zq5) this.f223152e.f66621b.f66604a;
        this.f223153f = new LinkedList();
        this.f223154g = zq5Var.f416342g;
        this.f223155h = zq5Var.f416343h;
        int i19 = zq5Var.f416339d;
        h7 h7VarR = n8.b().r();
        if (i19 >= 1) {
            s sVarMa = h0.ma();
            sVarMa.S0();
            m2.j("MicroMsg.NewShakeItemStorage", "delOldRecord count:" + i19, null);
            StringBuilder sb6 = new StringBuilder("DELETE FROM shakeitem1 WHERE shakeItemID NOT IN ( SELECT shakeItemID FROM shakeitem1 ORDER BY shakeItemID DESC LIMIT ");
            sb6.append(100 > i19 ? 100 - i19 : 0);
            sb6.append(" )");
            if (sVarMa.f223178d.i("shakeitem1", sb6.toString())) {
                m2.j("MicroMsg.NewShakeItemStorage", "delOldRecord success count:" + i19, null);
                sVarMa.doNotify();
            }
            for (int i26 = i19 - 1; i26 >= 0; i26--) {
                String strS = w1.s();
                LinkedList linkedList = zq5Var.f416340e;
                if (!strS.equals(((xq5) linkedList.get(i26)).f414557d)) {
                    vj.o oVarG1 = x2.Ka().g1(((xq5) linkedList.get(i26)).f414557d);
                    oVarG1.field_username = ((xq5) linkedList.get(i26)).f414557d;
                    oVarG1.field_brandList = ((xq5) linkedList.get(i26)).C;
                    i70 i70Var = ((xq5) linkedList.get(i26)).D;
                    if (i70Var != null) {
                        oVarG1.field_brandFlag = i70Var.f401386d;
                        oVarG1.field_brandInfo = i70Var.f401388f;
                        oVarG1.field_brandIconURL = i70Var.f401389g;
                        oVarG1.field_extInfo = i70Var.f401387e;
                    }
                    if (!x2.Ka().replace(oVarG1)) {
                        x2.Ka().insert(oVarG1);
                    }
                }
                r rVar = new r((xq5) linkedList.get(i26));
                q0 q0Var = new q0();
                q0Var.f66410a = rVar.field_username;
                q0Var.f66415f = rVar.field_hasHDImg > 0 ? 1 : 0;
                q0Var.f66411b = rVar.field_imgstatus;
                q0Var.f66414e = ((xq5) linkedList.get(i26)).A;
                q0Var.f66413d = ((xq5) linkedList.get(i26)).B;
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
                b1.ma().x0(q0Var);
                q0Var.f66418i = -1;
                o3 o3Var = (o3) h7VarR;
                rVar.field_reserved2 = o3Var.h(rVar.field_username) ? 1 : 0;
                d3 d3VarN = o3Var.n(rVar.field_username, true);
                if (d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
                    sVarMa.O0(d3VarN.h1());
                    sVarMa.O0(d3VarN.Q0());
                }
                sVarMa.R0(rVar, false);
                n8.b().getClass();
                j1.i();
                j1.b().c();
                e11.e.da().aa().x0(rVar.field_username, this.f223154g, ((xq5) linkedList.get(i26)).E);
                rVar.f223176x0 = this.f223154g;
                ((LinkedList) this.f223153f).add(rVar);
            }
        }
        this.f223151d.onSceneEnd(i17, i18, str, this);
    }
}

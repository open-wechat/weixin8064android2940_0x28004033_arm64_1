package cd3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import tq4.eh;
import tq4.hh;
import wq4.ck0;
import wq4.ek0;

/* loaded from: classes4.dex */
public class o0 implements u0 {
    public final void a() {
        j1.d().a(3644, this);
        j1.d().a(3789, this);
        j1.d().a(836, this);
        j1.d().a(3944, this);
    }

    public final void b() {
        j1.d().s(3644, this);
        j1.d().s(3789, this);
        j1.d().s(836, this);
        j1.d().s(3944, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        com.tencent.mm.protobuf.g gVar;
        ck0 ck0Var;
        com.tencent.mm.protobuf.g gVar2;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = str;
        objArr[3] = Integer.valueOf(n1Var == null ? -1 : n1Var.getType());
        m2.j("TrustRequestManager", String.format("onSceneEnd: errType = %s errCode = %s errMsg =  %s reqType = %s", objArr), null);
        xc3.r rVar = xc3.r.INSTANCE;
        if (i16 == 0 && i17 == 0) {
            if (n1Var.getType() == 3644 || n1Var.getType() == 3789) {
                ek0 ek0Var = ((hh) ((yc3.b) n1Var).getReqResp().getRespObj()).f366605a;
                if (ek0Var != null && (gVar = ek0Var.f398246d) != null) {
                    rVar.nd(gVar.g(), 1, i17);
                }
            } else if ((n1Var.getType() == 836 || n1Var.getType() == 3944) && (ck0Var = ((eh) ((yc3.a) n1Var).getReqResp().getRespObj()).f366596a) != null && (gVar2 = ck0Var.f396498d) != null) {
                rVar.nd(gVar2.g(), 2, i17);
            }
        }
        if (i17 != 0) {
            rVar.nd(null, 0, i17);
        }
        b();
    }
}

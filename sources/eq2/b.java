package eq2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tenpay.android.wechat.TenpayUtil;
import cq2.m0;
import f14.g;
import wq4.jz5;
import wq4.kz5;
import z00.m;

/* loaded from: classes8.dex */
public class b extends g implements m {

    /* renamed from: d */
    public u0 f223106d;

    /* renamed from: e */
    public final o f223107e;

    /* renamed from: f */
    public final int f223108f;

    public b(String str, String str2, String str3, int i16) {
        l lVar = new l();
        lVar.f66574a = new jz5();
        lVar.f66575b = new kz5();
        lVar.f66576c = "/cgi-bin/mmpay-bin/soteropenfppayment";
        lVar.f66577d = 1638;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f223107e = oVarA;
        jz5 jz5Var = (jz5) oVarA.f66620a.f66594a;
        jz5Var.f402772d = str;
        jz5Var.f402773e = str2;
        jz5Var.f402774f = str3;
        jz5Var.f402775g = TenpayUtil.signWith3Des("passwd=" + jz5Var.f402774f);
        jz5Var.f402776h = i16;
        jz5Var.f402777i = 1;
        r4 r4VarH = r4.H("mmkv.wallet");
        jz5Var.f402778m = r4VarH.getInt("MMKV_KEY_SOTER_OPEN_SCENE", 0);
        r4VarH.putInt("MMKV_KEY_SOTER_OPEN_SCENE", -1);
        this.f223108f = i16;
        m2.j("MicroMsg.NetSceneSoterOpenTouchPay", "soter_type: %s open_scene: %s", Integer.valueOf(i16), Integer.valueOf(jz5Var.f402778m));
    }

    @Override // f14.g
    public void K() {
        m2.j("MicroMsg.NetSceneSoterOpenTouchPay", "hy: authkey required", null);
        u0 u0Var = this.f223106d;
        if (u0Var != null) {
            u0Var.onSceneEnd(4, -1, "", this);
        }
    }

    @Override // f14.g
    public void L(int i16, int i17, String str) {
        m2.j("MicroMsg.NetSceneSoterOpenTouchPay", "hy: onError: errType: %d, errcode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        u0 u0Var = this.f223106d;
        if (u0Var != null) {
            u0Var.onSceneEnd(4, -1, "", this);
        }
    }

    @Override // f14.g
    public void M(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneSoterOpenTouchPay", "hy: errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.NetSceneSoterOpenTouchPay", "open fingerprintpay success", null);
            if (this.f223108f == 1) {
                m0.b(true);
                m0.c(false);
            } else {
                m0.c(true);
                m0.b(false);
            }
        } else {
            m2.e("MicroMsg.NetSceneSoterOpenTouchPay", "open fingerprintpay failed", null);
        }
        this.f223106d.onSceneEnd(i17, i18, "", this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f223106d = u0Var;
        return dispatch(sVar, this.f223107e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1638;
    }
}

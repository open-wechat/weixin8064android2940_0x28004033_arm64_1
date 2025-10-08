package eq2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tenpay.android.wechat.TenpayUtil;
import f14.g;
import i14.g0;
import i14.u;
import org.json.JSONObject;
import rg0.j1;
import wq4.lz5;
import wq4.mz5;

/* loaded from: classes8.dex */
public class c extends g implements pd5.e {

    /* renamed from: d */
    public u0 f223109d;

    /* renamed from: e */
    public pd5.b f223110e = null;

    /* renamed from: f */
    public o f223111f;

    /* renamed from: g */
    public final String f223112g;

    /* renamed from: h */
    public final int f223113h;

    /* renamed from: i */
    public final int f223114i;

    public c(String str, int i16) {
        this.f223112g = null;
        this.f223112g = str;
        this.f223113h = i16;
        this.f223114i = i16;
    }

    @Override // pd5.a
    public void D(pd5.b bVar) {
        this.f223110e = bVar;
    }

    @Override // f14.g
    public void K() {
        m2.j("MicroMsg.NetSceneSoterPayUploadAuthKeyManually", "hy: authkey required", null);
        u0 u0Var = this.f223109d;
        if (u0Var != null) {
            u0Var.onSceneEnd(4, -1, "", this);
        }
        if (this.f223110e != null) {
            m2.e("MicroMsg.NetSceneSoterPayUploadAuthKeyManually", "pay auth key expired when upload pay auth key", null);
            this.f223110e.a(new pd5.d(false));
        }
    }

    @Override // f14.g
    public void L(int i16, int i17, String str) {
        m2.j("MicroMsg.NetSceneSoterPayUploadAuthKeyManually", "hy: onError: errType: %d, errcode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        u0 u0Var = this.f223109d;
        if (u0Var != null) {
            u0Var.onSceneEnd(4, -1, "", this);
        }
    }

    @Override // f14.g
    public void M(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f223109d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        g0.f266254c = str;
        pd5.b bVar = this.f223110e;
        if (bVar != null) {
            if (i17 == 0 && i18 == 0) {
                bVar.a(new pd5.d(true));
            } else {
                bVar.a(new pd5.d(false));
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f223109d = u0Var;
        return dispatch(sVar, this.f223111f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1665;
    }

    @Override // pd5.a
    public void k(Object obj) {
        pd5.c cVar = (pd5.c) obj;
        l lVar = new l();
        lVar.f66574a = new lz5();
        lVar.f66575b = new mz5();
        lVar.f66576c = "/cgi-bin/mmpay-bin/soterupdateauthkey";
        lVar.f66577d = 1665;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f223111f = oVarA;
        lz5 lz5Var = (lz5) oVarA.f66620a.f66594a;
        lz5Var.f404533e = this.f223112g;
        String str = cVar.f326684a;
        lz5Var.f404532d = str;
        String str2 = cVar.f326685b;
        lz5Var.f404534f = str2;
        lz5Var.f404535g = TenpayUtil.signWith3Des("passwd=" + lz5Var.f404533e);
        lz5Var.f404536h = this.f223113h;
        lz5Var.f404537i = this.f223114i;
        try {
            JSONObject jSONObject = new JSONObject(str);
            u.b(jSONObject.getString("cpu_id"), jSONObject.getString("uid"));
        } catch (Exception e16) {
            m2.n("MicroMsg.NetSceneSoterPayUploadAuthKeyManually", e16, "save device info exception", new Object[0]);
        }
        m2.j("MicroMsg.NetSceneSoterPayUploadAuthKeyManually", "json: %s, sign: %s", str, str2);
    }

    @Override // pd5.a
    public void z() {
        j1.d().g(this);
    }
}

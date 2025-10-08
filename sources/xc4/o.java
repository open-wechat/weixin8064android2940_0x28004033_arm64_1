package xc4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dw0.n0;
import nt0.y8;
import rg0.j1;
import wq4.kl6;
import wq4.ll6;
import wq4.nh5;
import wq4.xn6;

/* loaded from: classes8.dex */
public class o extends n1 implements l0 {

    /* renamed from: d */
    public u0 f422431d;

    /* renamed from: e */
    public final String f422432e;

    /* renamed from: f */
    public int f422433f;

    /* renamed from: g */
    public final v0 f422434g;

    /* renamed from: h */
    public boolean f422435h;

    /* renamed from: m */
    public int f422437m;

    /* renamed from: i */
    public boolean f422436i = false;

    /* renamed from: n */
    public int f422438n = 0;

    /* renamed from: o */
    public String f422439o = "";

    public o(String str, int i16, int i17, String str2) {
        this.f422433f = 0;
        this.f422435h = false;
        this.f422437m = 0;
        boolean z16 = x8.f182599a;
        d dVar = new d();
        this.f422434g = dVar;
        nt0.x8 x8Var = (nt0.x8) dVar.getReqObj();
        this.f422432e = str;
        this.f422433f = 0;
        kl6 kl6Var = x8Var.f314544a;
        kl6Var.f403237f = i16;
        kl6Var.f403238g = str2;
        this.f422437m = i17;
        kl6Var.f403236e = i17;
        m2.j("MicroMsg.NetSceneRsaVertifyVoicePrint", "voiceRegist %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f422435h = true;
        K();
    }

    public final int K() {
        nt0.x8 x8Var = (nt0.x8) this.f422434g.getReqObj();
        xn6 xn6Var = new xn6();
        x8Var.f314544a.f403235d = xn6Var;
        String str = this.f422432e;
        n0 n0Var = new n0(u.a(str, false));
        int iL = (int) w6.l(u.a(str, false));
        int i16 = this.f422433f;
        dw0.t tVarD = iL - i16 >= 6000 ? n0Var.d(i16, 6000) : n0Var.d(i16, iL - i16);
        if (tVarD.f216720b == 0) {
            return -2;
        }
        int i17 = tVarD.f216722d;
        if (i17 < 0) {
            m2.s("MicroMsg.NetSceneRsaVertifyVoicePrint", "readerror %d", Integer.valueOf(i17));
            return -1;
        }
        int i18 = this.f422433f;
        if (i18 >= 469000) {
            m2.j("MicroMsg.NetSceneRsaVertifyVoicePrint", "moffset > maxfile %d", Integer.valueOf(i18));
            return -1;
        }
        nh5 nh5Var = new nh5();
        nh5Var.d(tVarD.f216719a);
        xn6Var.f414503g = nh5Var;
        xn6Var.f414500d = this.f422433f;
        xn6Var.f414501e = tVarD.f216720b;
        xn6Var.f414502f = 0;
        int i19 = this.f422437m;
        kl6 kl6Var = x8Var.f314544a;
        kl6Var.f403236e = i19;
        if (this.f422435h) {
            if (tVarD.f216721c >= ((int) w6.l(u.a(str, false)))) {
                xn6Var.f414502f = 1;
                this.f422436i = true;
                m2.j("MicroMsg.NetSceneRsaVertifyVoicePrint", "the last one pack for uploading totallen %d", Integer.valueOf(iL));
            }
        }
        this.f422433f = tVarD.f216721c;
        kl6Var.f403235d = xn6Var;
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f422431d = u0Var;
        return dispatch(sVar, this.f422434g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 617;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        y8 y8Var = (y8) v0Var.getRespObj();
        if (i17 == 4 && i18 == -102) {
            j1.e().j(new n(this, v0Var.getReqObj().getRsaInfo().f366586c));
            return;
        }
        if (i17 != 0 && i18 != 0) {
            this.f422431d.onSceneEnd(i17, i18, str, this);
            return;
        }
        ll6 ll6Var = y8Var.f314551a;
        int i19 = ll6Var.f404209f;
        this.f422437m = i19;
        this.f422438n = ll6Var.f404208e;
        this.f422439o = ll6Var.f404210g;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i19);
        objArr[1] = Integer.valueOf(this.f422438n);
        objArr[2] = Boolean.valueOf(x8.K0(this.f422439o));
        objArr[3] = Integer.valueOf(x8.K0(this.f422439o) ? 0 : this.f422439o.length());
        m2.j("MicroMsg.NetSceneRsaVertifyVoicePrint", "voice VoiceTicket %d mResult %d mAuthPwd is null: %b, mAuthPwd.len: %d", objArr);
        if (this.f422436i) {
            this.f422431d.onSceneEnd(i17, i18, str, this);
            return;
        }
        m2.j("MicroMsg.NetSceneRsaVertifyVoicePrint", "tryDoScene ret %d", Integer.valueOf(K()));
        doScene(dispatcher(), this.f422431d);
        m2.j("MicroMsg.NetSceneRsaVertifyVoicePrint", "loop doscene", null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 240;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }
}

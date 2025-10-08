package xc4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import dw0.n0;
import wq4.il6;
import wq4.jl6;
import wq4.nh5;
import wq4.xn6;

/* loaded from: classes8.dex */
public class q extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f422444d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f422445e;

    /* renamed from: f, reason: collision with root package name */
    public final String f422446f;

    /* renamed from: g, reason: collision with root package name */
    public int f422447g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f422448h;

    /* renamed from: m, reason: collision with root package name */
    public int f422450m;

    /* renamed from: i, reason: collision with root package name */
    public boolean f422449i = false;

    /* renamed from: n, reason: collision with root package name */
    public int f422451n = 0;

    public q(String str, int i16, int i17) {
        this.f422447g = 0;
        this.f422448h = false;
        this.f422450m = 0;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new il6();
        lVar.f66575b = new jl6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/verifyvoiceprint";
        lVar.f66577d = 613;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f422445e = oVarA;
        il6 il6Var = (il6) oVarA.f66620a.f66594a;
        this.f422446f = str;
        this.f422447g = 0;
        il6Var.f401712f = i16;
        this.f422450m = i17;
        il6Var.f401711e = i17;
        m2.j("MicroMsg.NetSceneVerifyVoicePrint", "voiceRegist %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f422448h = true;
        K();
    }

    public final int K() {
        il6 il6Var = (il6) this.f422445e.f66620a.f66594a;
        xn6 xn6Var = new xn6();
        il6Var.f401710d = xn6Var;
        String str = this.f422446f;
        n0 n0Var = new n0(u.a(str, false));
        int iL = (int) w6.l(u.a(str, false));
        int i16 = this.f422447g;
        dw0.t tVarD = iL - i16 >= 6000 ? n0Var.d(i16, 6000) : n0Var.d(i16, iL - i16);
        if (tVarD.f216720b == 0) {
            return -2;
        }
        int i17 = tVarD.f216722d;
        if (i17 < 0) {
            m2.s("MicroMsg.NetSceneVerifyVoicePrint", "readerror %d", Integer.valueOf(i17));
            return -1;
        }
        int i18 = this.f422447g;
        if (i18 >= 469000) {
            m2.j("MicroMsg.NetSceneVerifyVoicePrint", "moffset > maxfile %d", Integer.valueOf(i18));
            return -1;
        }
        nh5 nh5Var = new nh5();
        nh5Var.d(tVarD.f216719a);
        xn6Var.f414503g = nh5Var;
        xn6Var.f414500d = this.f422447g;
        xn6Var.f414501e = tVarD.f216720b;
        xn6Var.f414502f = 0;
        il6Var.f401711e = this.f422450m;
        if (this.f422448h) {
            if (tVarD.f216721c >= ((int) w6.l(u.a(str, false)))) {
                xn6Var.f414502f = 1;
                this.f422449i = true;
                m2.j("MicroMsg.NetSceneVerifyVoicePrint", "the last one pack for uploading totallen %d", Integer.valueOf(iL));
            }
        }
        this.f422447g = tVarD.f216721c;
        il6Var.f401710d = xn6Var;
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f422444d = u0Var;
        return dispatch(sVar, this.f422445e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 613;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        jl6 jl6Var = (jl6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 != 0 && i18 != 0) {
            this.f422444d.onSceneEnd(i17, i18, str, this);
            return;
        }
        int i19 = jl6Var.f402528f;
        this.f422450m = i19;
        this.f422451n = jl6Var.f402527e;
        m2.j("MicroMsg.NetSceneVerifyVoicePrint", "voice VoiceTicket %d mResult %d", Integer.valueOf(i19), Integer.valueOf(this.f422451n));
        if (this.f422449i) {
            this.f422444d.onSceneEnd(i17, i18, str, this);
            return;
        }
        m2.j("MicroMsg.NetSceneVerifyVoicePrint", "tryDoScene ret %d", Integer.valueOf(K()));
        doScene(dispatcher(), this.f422444d);
        m2.j("MicroMsg.NetSceneVerifyVoicePrint", "loop doscene", null);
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

package xc4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import dw0.n0;
import wq4.nb5;
import wq4.nh5;
import wq4.ob5;
import wq4.xn6;

/* loaded from: classes8.dex */
public class i extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f422412d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f422413e;

    /* renamed from: f, reason: collision with root package name */
    public final String f422414f;

    /* renamed from: g, reason: collision with root package name */
    public int f422415g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f422416h;

    /* renamed from: m, reason: collision with root package name */
    public int f422418m;

    /* renamed from: n, reason: collision with root package name */
    public final int f422419n;

    /* renamed from: i, reason: collision with root package name */
    public boolean f422417i = false;

    /* renamed from: o, reason: collision with root package name */
    public int f422420o = 0;

    public i(String str, int i16, int i17, int i18) {
        this.f422415g = 0;
        this.f422416h = false;
        this.f422418m = 0;
        this.f422419n = 0;
        this.f422419n = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new nb5();
        lVar.f66575b = new ob5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/registervoiceprint";
        lVar.f66577d = 612;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f422413e = oVarA;
        nb5 nb5Var = (nb5) oVarA.f66620a.f66594a;
        this.f422414f = str;
        this.f422415g = 0;
        nb5Var.f405564g = i17;
        nb5Var.f405561d = i16;
        this.f422418m = i18;
        nb5Var.f405562e = i18;
        m2.j("MicroMsg.NetSceneRegisterVoicePrint", "voiceRegist %d %d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f422416h = true;
        K();
    }

    public final int K() {
        nb5 nb5Var = (nb5) this.f422413e.f66620a.f66594a;
        xn6 xn6Var = new xn6();
        nb5Var.f405563f = xn6Var;
        String str = this.f422414f;
        n0 n0Var = new n0(u.a(str, false));
        int iL = (int) w6.l(u.a(str, false));
        int i16 = this.f422415g;
        dw0.t tVarD = iL - i16 >= 6000 ? n0Var.d(i16, 6000) : n0Var.d(i16, iL - i16);
        if (tVarD.f216720b == 0) {
            return -2;
        }
        int i17 = tVarD.f216722d;
        if (i17 < 0) {
            m2.s("MicroMsg.NetSceneRegisterVoicePrint", "readerror %d", Integer.valueOf(i17));
            return -1;
        }
        int i18 = this.f422415g;
        if (i18 >= 469000) {
            m2.j("MicroMsg.NetSceneRegisterVoicePrint", "moffset > maxfile %d", Integer.valueOf(i18));
            return -1;
        }
        nh5 nh5Var = new nh5();
        nh5Var.d(tVarD.f216719a);
        xn6Var.f414503g = nh5Var;
        xn6Var.f414500d = this.f422415g;
        xn6Var.f414501e = tVarD.f216720b;
        xn6Var.f414502f = 0;
        nb5Var.f405562e = this.f422418m;
        if (this.f422416h) {
            if (tVarD.f216721c >= ((int) w6.l(u.a(str, false)))) {
                xn6Var.f414502f = 1;
                this.f422417i = true;
                m2.j("MicroMsg.NetSceneRegisterVoicePrint", "the last one pack for uploading totallen %d", Integer.valueOf(iL));
            }
        }
        this.f422415g = tVarD.f216721c;
        nb5Var.f405563f = xn6Var;
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f422412d = u0Var;
        return dispatch(sVar, this.f422413e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 612;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        ob5 ob5Var = (ob5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 != 0 && i18 != 0) {
            this.f422412d.onSceneEnd(i17, i18, str, this);
            return;
        }
        m2.j("MicroMsg.NetSceneRegisterVoicePrint", "voice ticket %d ret %d nextstep %d %d ", Integer.valueOf(ob5Var.f406432g), Integer.valueOf(ob5Var.f406429d), Integer.valueOf(ob5Var.f406430e), Integer.valueOf(ob5Var.f406429d));
        this.f422418m = ob5Var.f406432g;
        this.f422420o = ob5Var.f406429d;
        if (this.f422417i) {
            this.f422412d.onSceneEnd(i17, i18, str, this);
            return;
        }
        m2.j("MicroMsg.NetSceneRegisterVoicePrint", "tryDoScene ret %d", Integer.valueOf(K()));
        doScene(dispatcher(), this.f422412d);
        m2.j("MicroMsg.NetSceneRegisterVoicePrint", "loop doscene", null);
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

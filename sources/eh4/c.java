package eh4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.UUID;
import nt0.n8;
import wq4.ch6;
import wq4.dh6;
import wq4.nh5;

/* loaded from: classes10.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f221346d;

    /* renamed from: e, reason: collision with root package name */
    public o f221347e;

    /* renamed from: f, reason: collision with root package name */
    public final String f221348f;

    /* renamed from: g, reason: collision with root package name */
    public final String f221349g;

    /* renamed from: h, reason: collision with root package name */
    public final int f221350h;

    /* renamed from: i, reason: collision with root package name */
    public final int f221351i;

    /* renamed from: q, reason: collision with root package name */
    public String f221356q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f221357r;

    /* renamed from: m, reason: collision with root package name */
    public boolean f221352m = false;

    /* renamed from: o, reason: collision with root package name */
    public int f221354o = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f221355p = false;

    /* renamed from: s, reason: collision with root package name */
    public final e4 f221358s = new e4(new b(this), true);

    /* renamed from: n, reason: collision with root package name */
    public final String f221353n = UUID.randomUUID().toString();

    public c(String str, int i16, String str2, int i17) {
        this.f221349g = null;
        this.f221351i = 0;
        this.f221350h = i17;
        this.f221348f = str2;
        this.f221349g = str;
        this.f221351i = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) throws Throwable {
        this.f221346d = u0Var;
        String str = this.f221349g;
        int iL = (int) w6.l(str);
        if (iL <= 0) {
            m2.e("MicroMsg.Wear.NetSceneVoiceToText", "doScene file length is zero: %s", str);
            return -1;
        }
        int i16 = iL - this.f221354o;
        if (i16 > 3960) {
            i16 = 3960;
        } else {
            if (i16 < 3300 && !this.f221352m) {
                m2.e("MicroMsg.Wear.NetSceneVoiceToText", "try to send a buf less than MIN_SEND_BYTE_PER_PACK: canReadLen=%d | isRecordFinished=%b", Integer.valueOf(i16), Boolean.valueOf(this.f221352m));
                return -1;
            }
            if (this.f221352m) {
                this.f221355p = true;
            }
        }
        m2.j("MicroMsg.Wear.NetSceneVoiceToText", "fileLength: %d | readOffset: %d | isRecordFinish=%b | endFlag=%b | filename=%s", Integer.valueOf(iL), Integer.valueOf(this.f221354o), Boolean.valueOf(this.f221352m), Boolean.valueOf(this.f221355p), str);
        byte[] bArrO = w6.O(str, this.f221354o, i16);
        if (bArrO == null) {
            if (this.f221355p) {
                return 0;
            }
            m2.e("MicroMsg.Wear.NetSceneVoiceToText", "Can not read file: canReadLen=%d | isRecordFinish=%b | endFlag=%b", Integer.valueOf(i16), Boolean.valueOf(this.f221352m), Boolean.valueOf(this.f221355p));
            return -1;
        }
        l lVar = new l();
        lVar.f66574a = new ch6();
        lVar.f66575b = new dh6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadinputvoice";
        lVar.f66577d = 349;
        lVar.f66578e = 158;
        lVar.f66579f = 1000000158;
        o oVarA = lVar.a();
        this.f221347e = oVarA;
        ch6 ch6Var = (ch6) oVarA.f66620a.f66594a;
        ch6Var.f396418d = (String) n8.b().q().l(2, "");
        nh5 nh5Var = new nh5();
        nh5Var.d(bArrO);
        ch6Var.f396419e = nh5Var;
        ch6Var.f396420f = this.f221354o;
        ch6Var.f396421g = this.f221353n;
        ch6Var.f396422h = this.f221355p ? 1 : 0;
        ch6Var.f396423i = 0;
        ch6Var.f396424m = 0;
        ch6Var.f396425n = this.f221351i;
        ch6Var.f396426o = 0;
        int iDispatch = dispatch(sVar, this.f221347e, this);
        this.f221354o = ch6Var.f396420f + ch6Var.f396419e.f405658d;
        long j16 = this.f221352m ? 0L : 500L;
        m2.j("MicroMsg.Wear.NetSceneVoiceToText", "doScene filename=%s | delay=%d | ret=%d", str, Long.valueOf(j16), Integer.valueOf(iDispatch));
        this.f221358s.c(j16, j16);
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 349;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        g gVar;
        g gVar2;
        m2.j("MicroMsg.Wear.NetSceneVoiceToText", "onGYNetEnd errorType=%d | errorCode=%d |filename=%s", Integer.valueOf(i17), Integer.valueOf(i18), this.f221349g);
        dh6 dh6Var = (dh6) ((o) v0Var).f66621b.f66604a;
        if (i17 != 0 || i18 != 0) {
            this.f221346d.onSceneEnd(i17, i18, str, this);
            return;
        }
        Integer numValueOf = Integer.valueOf(dh6Var.f397365d);
        nh5 nh5Var = dh6Var.f397366e;
        String strI = null;
        m2.j("MicroMsg.Wear.NetSceneVoiceToText", "resp EndFlag=%d | Text=%s", numValueOf, (nh5Var == null || (gVar2 = nh5Var.f405660f) == null) ? null : gVar2.i());
        if (dh6Var.f397365d == 1) {
            this.f221357r = true;
            nh5 nh5Var2 = dh6Var.f397366e;
            if (nh5Var2 != null && (gVar = nh5Var2.f405660f) != null) {
                strI = gVar.i();
            }
            if (strI != null) {
                this.f221356q = strI;
            }
            this.f221346d.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 20;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 o1Var) {
        this.f221346d.onSceneEnd(3, 0, "securityCheckError", this);
    }
}

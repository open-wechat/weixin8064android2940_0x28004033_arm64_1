package gw0;

import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.List;
import rg0.j1;
import wq4.ch6;
import wq4.dh6;
import wq4.nh5;

/* loaded from: classes10.dex */
public class k extends a implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f256546d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f256547e;

    /* renamed from: i, reason: collision with root package name */
    public final String f256551i;

    /* renamed from: m, reason: collision with root package name */
    public final long f256552m;

    /* renamed from: o, reason: collision with root package name */
    public final int f256554o;

    /* renamed from: f, reason: collision with root package name */
    public int f256548f = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f256549g = false;

    /* renamed from: h, reason: collision with root package name */
    public int f256550h = 0;

    /* renamed from: n, reason: collision with root package name */
    public boolean f256553n = false;

    /* renamed from: p, reason: collision with root package name */
    public String[] f256555p = new String[0];

    /* renamed from: q, reason: collision with root package name */
    public final e4 f256556q = new e4(new j(this), true);

    public k(String str, int i16) {
        this.f256551i = null;
        this.f256552m = -1L;
        this.f256554o = 0;
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        this.f256552m = sb6.toString().hashCode();
        this.f256551i = str;
        this.f256554o = i16;
    }

    @Override // gw0.a
    public String K() {
        return "";
    }

    @Override // gw0.a
    public String L() {
        return "";
    }

    @Override // gw0.a
    public int M() {
        return 0;
    }

    @Override // gw0.a
    public int N() {
        return this.f256548f;
    }

    @Override // gw0.a
    public String[] O() {
        return this.f256555p;
    }

    @Override // gw0.a
    public long P() {
        return this.f256552m;
    }

    @Override // gw0.a
    public List Q() {
        return null;
    }

    @Override // gw0.a
    public boolean R() {
        return false;
    }

    @Override // gw0.a
    public void S() {
        this.f256549g = true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) throws Throwable {
        this.f256546d = u0Var;
        String str = this.f256551i;
        int iL = (int) w6.l(str);
        if (iL <= 0) {
            m2.e("MicroMsg.NetSceneVoiceInput", "read failed :" + str, null);
            this.f256548f = eo.k.a() + CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;
            return -1;
        }
        int i16 = iL - this.f256550h;
        if (i16 > 3960) {
            i16 = 3960;
        } else {
            if (i16 < 3300 && !this.f256549g) {
                m2.e("MicroMsg.NetSceneVoiceInput", eo.k.c() + " read failed :" + str + "can read:" + i16 + " isfinish:" + this.f256549g, null);
                this.f256548f = eo.k.a() + CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;
                return -1;
            }
            if (this.f256549g) {
                this.f256553n = true;
            }
        }
        byte[] bArrO = w6.O(str, this.f256550h, i16);
        if (bArrO == null) {
            m2.e("MicroMsg.NetSceneVoiceInput", eo.k.c() + " read failed :" + str + " read:" + i16, null);
            this.f256548f = eo.k.a() + CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;
            return -1;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ch6();
        lVar.f66575b = new dh6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadinputvoice";
        lVar.f66577d = 349;
        lVar.f66578e = 158;
        lVar.f66579f = 1000000158;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f256547e = oVarA;
        ch6 ch6Var = (ch6) oVarA.f66620a.f66594a;
        ch6Var.f396418d = (String) j1.u().d().l(2, "");
        nh5 nh5Var = new nh5();
        nh5Var.d(bArrO);
        ch6Var.f396419e = nh5Var;
        eo.k.c();
        ch6Var.f396419e.f405660f.g();
        int i17 = ch6Var.f396419e.f405658d;
        rj.k.g(bArrO);
        rj.k.g(ch6Var.f396419e.f405660f.g());
        ch6Var.f396420f = this.f256550h;
        ch6Var.f396421g = "" + this.f256552m;
        ch6Var.f396422h = this.f256553n ? 1 : 0;
        ch6Var.f396423i = 0;
        ch6Var.f396424m = 0;
        ch6Var.f396425n = this.f256554o;
        ch6Var.f396426o = 0;
        return dispatch(sVar, this.f256547e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 349;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        com.tencent.mm.protobuf.g gVar;
        updateDispatchId(i16);
        com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) v0Var;
        ch6 ch6Var = (ch6) oVar.f66620a.f66594a;
        dh6 dh6Var = (dh6) oVar.f66621b.f66604a;
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneVoiceInput", eo.k.c() + " onGYNetEnd file:" + this.f256551i + " errType:" + i17 + " errCode:" + i18, null);
            this.f256546d.onSceneEnd(i17, i18, str, this);
            return;
        }
        eo.k.c();
        int i19 = dh6Var.f397365d;
        if (ch6Var.f396422h != 1) {
            this.f256550h = ch6Var.f396420f + ch6Var.f396419e.f405658d;
            long j16 = this.f256549g ? 0L : 500L;
            this.f256556q.c(j16, j16);
        } else {
            nh5 nh5Var = dh6Var.f397366e;
            if (nh5Var != null && (gVar = nh5Var.f405660f) != null) {
                this.f256555p = new String[]{gVar.i()};
            }
            this.f256546d.onSceneEnd(i17, i18, str, this);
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
        this.f256546d.onSceneEnd(3, eo.k.a() + CodecError.DEQUEUEINPUTBUFFER_ILLEGAL, "ecurityCheckError", this);
    }
}

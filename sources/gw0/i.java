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
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import rg0.j1;
import wq4.nh5;
import wq4.oh5;
import wq4.rn6;
import wq4.sn6;

/* loaded from: classes9.dex */
public class i extends a implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f256534d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f256535e;

    /* renamed from: h, reason: collision with root package name */
    public final String f256538h;

    /* renamed from: i, reason: collision with root package name */
    public final long f256539i;

    /* renamed from: o, reason: collision with root package name */
    public final int f256542o;

    /* renamed from: f, reason: collision with root package name */
    public int f256536f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f256537g = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f256540m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f256541n = false;

    /* renamed from: p, reason: collision with root package name */
    public String[] f256543p = new String[0];

    /* renamed from: q, reason: collision with root package name */
    public final e4 f256544q = new e4(new h(this), true);

    public i(String str, int i16) {
        this.f256538h = null;
        this.f256539i = -1L;
        boolean z16 = x8.f182599a;
        this.f256539i = System.currentTimeMillis();
        this.f256538h = str;
        this.f256542o = i16;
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
        return this.f256536f;
    }

    @Override // gw0.a
    public String[] O() {
        return this.f256543p;
    }

    @Override // gw0.a
    public long P() {
        return this.f256539i;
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
        this.f256541n = true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) throws Throwable {
        this.f256534d = u0Var;
        String str = this.f256538h;
        long jL = w6.l(str);
        eo.k.c();
        int i16 = this.f256537g;
        boolean z16 = this.f256541n;
        if (jL <= 0) {
            m2.e("MicroMsg.NetSceneVoiceAddr", "read failed :" + str, null);
            this.f256536f = eo.k.a() + CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;
            return -1;
        }
        int i17 = (int) (jL - i16);
        if (i17 > 3960) {
            i17 = 3960;
        } else {
            if (i17 < 3300 && !z16) {
                m2.e("MicroMsg.NetSceneVoiceAddr", eo.k.c() + " read failed :" + str + "can read:" + i17 + " isfinish:" + this.f256541n, null);
                this.f256536f = eo.k.a() + CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;
                return -1;
            }
            if (z16) {
                this.f256540m = true;
            }
        }
        eo.k.c();
        byte[] bArrO = w6.O(str, this.f256537g, i17);
        if (bArrO == null) {
            m2.e("MicroMsg.NetSceneVoiceAddr", eo.k.c() + " read failed :" + str + " read:" + i17, null);
            this.f256536f = eo.k.a() + CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;
            return -1;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new rn6();
        lVar.f66575b = new sn6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voiceaddr";
        lVar.f66577d = 206;
        lVar.f66578e = 94;
        lVar.f66579f = 1000000094;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f256535e = oVarA;
        rn6 rn6Var = (rn6) oVarA.f66620a.f66594a;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArrO);
        rn6Var.f409190e = nh5Var;
        eo.k.c();
        rn6Var.f409190e.f405660f.g();
        int i18 = rn6Var.f409190e.f405658d;
        rj.k.g(bArrO);
        rj.k.g(rn6Var.f409190e.f405660f.g());
        rn6Var.f409189d = (String) j1.u().d().l(2, "");
        rn6Var.f409191f = this.f256537g;
        rn6Var.f409192g = "" + this.f256539i;
        rn6Var.f409193h = this.f256540m ? 1 : 0;
        rn6Var.f409194i = 0;
        rn6Var.f409195m = 0;
        rn6Var.f409196n = 0;
        rn6Var.f409197o = 0;
        rn6Var.f409198p = this.f256542o;
        return dispatch(sVar, this.f256535e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 206;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        eo.k.c();
        updateDispatchId(i16);
        com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) v0Var;
        rn6 rn6Var = (rn6) oVar.f66620a.f66594a;
        sn6 sn6Var = (sn6) oVar.f66621b.f66604a;
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneVoiceAddr", eo.k.c() + " onGYNetEnd file:" + this.f256538h + " errType:" + i17 + " errCode:" + i18, null);
            this.f256534d.onSceneEnd(i17, i18, str, this);
            return;
        }
        eo.k.c();
        int i19 = sn6Var.f410044d;
        LinkedList linkedList = sn6Var.f410046f;
        Objects.toString(linkedList);
        if (rn6Var.f409193h != 1) {
            this.f256537g = rn6Var.f409191f + rn6Var.f409190e.f405658d;
            long j16 = this.f256541n ? 0L : 500L;
            this.f256544q.c(j16, j16);
        } else {
            this.f256543p = new String[linkedList.size()];
            for (int i26 = 0; i26 < linkedList.size(); i26++) {
                this.f256543p[i26] = ((oh5) linkedList.get(i26)).f406577d;
            }
            this.f256534d.onSceneEnd(i17, i18, str, this);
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
        this.f256534d.onSceneEnd(3, eo.k.a() + CodecError.DEQUEUEINPUTBUFFER_ILLEGAL, "ecurityCheckError", this);
    }
}

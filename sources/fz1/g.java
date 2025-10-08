package fz1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.j9;
import wq4.k9;
import wq4.l9;
import wq4.p9;

/* loaded from: classes9.dex */
public class g extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f234282d;

    /* renamed from: e, reason: collision with root package name */
    public o f234283e;

    /* renamed from: f, reason: collision with root package name */
    public final int f234284f;

    /* renamed from: g, reason: collision with root package name */
    public final String f234285g;

    /* renamed from: h, reason: collision with root package name */
    public final int f234286h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f234287i;

    /* renamed from: m, reason: collision with root package name */
    public int f234288m;

    /* renamed from: n, reason: collision with root package name */
    public final int f234289n;

    /* renamed from: o, reason: collision with root package name */
    public final int f234290o;

    /* renamed from: p, reason: collision with root package name */
    public final String f234291p;

    /* renamed from: q, reason: collision with root package name */
    public final p9 f234292q;

    /* renamed from: r, reason: collision with root package name */
    public final j9 f234293r;

    /* renamed from: s, reason: collision with root package name */
    public int f234294s;

    /* renamed from: t, reason: collision with root package name */
    public final long f234295t;

    public g(int i16, int i17, String str, int i18, int i19, String str2, p9 p9Var, j9 j9Var) {
        this.f234294s = 5000;
        this.f234295t = 0L;
        this.f234284f = i16;
        this.f234285g = str;
        this.f234286h = i17;
        this.f234290o = i18;
        this.f234289n = i19;
        this.f234292q = p9Var;
        this.f234293r = j9Var;
        this.f234291p = str2;
        Object[] objArr = new Object[7];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = str;
        objArr[2] = Integer.valueOf(i17);
        objArr[3] = Integer.valueOf(i19);
        objArr[4] = Integer.valueOf(i18);
        objArr[5] = Boolean.valueOf(p9Var != null);
        objArr[6] = Boolean.valueOf(j9Var != null);
        m2.j("MicroMsg.ext.NetSceneAppVoiceControl", "[voiceControl] new NetSceneAppVoiceControl, opCode=%s, appId=%s, voiceId=%s, totalLen=%s, controlType=%s, %s, %s", objArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f234282d = u0Var;
        l lVar = new l();
        lVar.f66577d = 985;
        lVar.f66576c = "/cgi-bin/micromsg-bin/appvoicecontrol";
        lVar.f66574a = new k9();
        lVar.f66575b = new l9();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f234283e = oVarA;
        k9 k9Var = (k9) oVarA.f66620a.f66594a;
        k9Var.f402980d = this.f234284f;
        k9Var.f402981e = this.f234285g;
        k9Var.f402982f = this.f234286h;
        k9Var.f402983g = this.f234290o;
        k9Var.f402984h = this.f234292q;
        k9Var.f402985i = this.f234293r;
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 985;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0 && v0Var != null) {
            m2.j("MicroMsg.ext.NetSceneAppVoiceControl", "[voiceControl] onGYNetEnd netId %d , errType %d, errCode %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        } else {
            m2.e("MicroMsg.ext.NetSceneAppVoiceControl", "[voiceControl] onGYNetEnd netId %d , errType %d, errCode %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        }
        u0 u0Var = this.f234282d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        } else {
            m2.e("MicroMsg.ext.NetSceneAppVoiceControl", "[voiceControl] callback null", null);
        }
    }

    public g(int i16, int i17, String str, int i18, p9 p9Var, j9 j9Var, long j16) {
        this.f234294s = 5000;
        this.f234295t = 0L;
        this.f234284f = i16;
        this.f234285g = str;
        this.f234286h = i17;
        this.f234290o = i18;
        this.f234292q = p9Var;
        this.f234293r = j9Var;
        this.f234295t = j16;
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = str;
        objArr[2] = Integer.valueOf(i17);
        objArr[3] = Integer.valueOf(i18);
        objArr[4] = Boolean.valueOf(p9Var != null);
        objArr[5] = Boolean.valueOf(j9Var != null);
        m2.j("MicroMsg.ext.NetSceneAppVoiceControl", "[voiceControl] new NetSceneAppVoiceControl, opCode=%s, appId=%s, voiceId=%s, controlType=%s, %s, %s", objArr);
    }
}

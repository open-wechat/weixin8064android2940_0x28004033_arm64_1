package q24;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import nt0.w1;
import r53.i3;
import r53.q3;
import rg0.j1;
import wq4.bi6;
import wq4.ci6;
import wq4.nh5;

/* loaded from: classes7.dex */
public class g extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f332683d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f332684e;

    /* renamed from: f, reason: collision with root package name */
    public final String f332685f;

    /* renamed from: g, reason: collision with root package name */
    public long f332686g;

    /* renamed from: h, reason: collision with root package name */
    public int f332687h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f332688i = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f332689m = false;

    /* renamed from: n, reason: collision with root package name */
    public int f332690n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final e4 f332691o = new e4(new f(this), true);

    public g(String str) {
        nh5.a.g(null, str != null);
        this.f332685f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) throws IOException {
        boolean zF;
        int i16;
        int i17;
        this.f332683d = u0Var;
        this.f332689m = false;
        String str = this.f332685f;
        if (str == null) {
            m2.e("MicroMsg.NetSceneUploadVoiceRemind", "doScene:  filename null!", null);
            this.f332687h = eo.k.a() + 10000;
            return -1;
        }
        q qVarC = r.c(str);
        if (qVarC != null) {
            int i18 = qVarC.field_status;
            if ((i18 > 1 && i18 <= 3) || i18 == 8) {
                q qVarC2 = r.c(str);
                if (qVarC2 != null && (i17 = qVarC2.field_nettimes) < 80) {
                    qVarC2.field_nettimes = i17 + 1;
                    qVarC2.U = 16384;
                    zF = r.f(qVarC2);
                } else {
                    zF = false;
                }
                if (!zF) {
                    m2.e("MicroMsg.NetSceneUploadVoiceRemind", "checkVoiceNetTimes Failed file:".concat(str), null);
                    r.e(str);
                    this.f332687h = eo.k.a() + 10000;
                    return -1;
                }
                h hVar = new h();
                int i19 = qVarC.field_status;
                if (i19 == 8) {
                    this.f332690n = 1;
                    r.a(qVarC.field_filename);
                    i16 = 1;
                } else {
                    if (i19 == 3) {
                        this.f332689m = true;
                    }
                    i iVarD = r.d(str);
                    if (iVarD == null) {
                        this.f332687h = eo.k.a() + 10000;
                        return -1;
                    }
                    hVar = iVarD.b(qVarC.field_offset, 6000);
                    eo.k.a();
                    if (hVar.f332695d < 0) {
                        m2.e("MicroMsg.NetSceneUploadVoiceRemind", "Err doScene READ file[" + str + "] read ret:" + hVar.f332695d + " readlen:" + hVar.f332693b + " newOff:" + hVar.f332694c + " netOff:" + qVarC.field_offset, null);
                        r.e(str);
                        this.f332687h = eo.k.a() + 10000;
                        return -1;
                    }
                    int i26 = hVar.f332694c;
                    this.f332688i = i26;
                    if (i26 < qVarC.field_offset || i26 >= 469000) {
                        m2.e("MicroMsg.NetSceneUploadVoiceRemind", "Err doScene READ file[" + str + "] newOff:" + this.f332688i + " OldtOff:" + qVarC.field_offset, null);
                        r.e(str);
                        this.f332687h = eo.k.a() + 10000;
                        return -1;
                    }
                    this.f332690n = 0;
                    int i27 = hVar.f332693b;
                    if (i27 == 0 && !this.f332689m) {
                        m2.e("MicroMsg.NetSceneUploadVoiceRemind", "doScene:  file:" + str + " No Data temperature , will be retry", null);
                        r.e(str);
                        this.f332687h = eo.k.a() + 10000;
                        return -1;
                    }
                    if (this.f332689m) {
                        int i28 = qVarC.field_totallen;
                        if (i28 <= 0) {
                            m2.e("MicroMsg.NetSceneUploadVoiceRemind", "Err doScene READ file[" + str + "] read totalLen:" + qVarC.field_totallen, null);
                            r.e(str);
                            this.f332687h = eo.k.a() + 10000;
                            return -1;
                        }
                        if (i28 > i26 && i27 < 6000) {
                            m2.e("MicroMsg.NetSceneUploadVoiceRemind", "Err doScene READ file[" + str + "] readlen:" + hVar.f332693b + " newOff:" + hVar.f332694c + " netOff:" + qVarC.field_offset + " totalLen:" + qVarC.field_totallen, null);
                            r.e(str);
                            this.f332687h = eo.k.a() + 10000;
                            return -1;
                        }
                        if (i28 <= i26) {
                            this.f332690n = 1;
                        }
                    }
                    i16 = 0;
                }
                int i29 = qVarC.field_voicelenght;
                if (i29 == 0) {
                    i29 = ((this.f332688i - 6) / 32) * 20;
                }
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66574a = new bi6();
                lVar.f66575b = new ci6();
                lVar.f66576c = "/cgi-bin/micromsg-bin/uploadvoicerecognize";
                lVar.f66577d = 329;
                lVar.f66578e = 157;
                lVar.f66579f = 1000000157;
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                this.f332684e = oVarA;
                bi6 bi6Var = (bi6) oVarA.f66620a.f66594a;
                bi6Var.f395584d = w1.s();
                bi6Var.f395585e = qVarC.field_user;
                bi6Var.f395586f = qVarC.field_offset;
                bi6Var.f395588h = qVarC.field_clientid;
                bi6Var.f395590m = i29;
                bi6Var.f395592o = this.f332690n;
                bi6Var.f395598u = qVarC.field_msgid;
                bi6Var.f395593p = i16;
                bi6Var.f395596s = (int) (qVarC.field_createtime / 1000);
                bi6Var.f395595r = 1;
                if (((PluginMessengerFoundation) ((q3) n0.c(q3.class))).fa(qVarC.field_user)) {
                    bi6Var.f395600w = ((u1) ((i3) j1.s(i3.class))).fa().X(qVarC.field_user);
                }
                if (i16 != 1) {
                    nh5 nh5Var = new nh5();
                    com.tencent.mm.protobuf.g gVar = new com.tencent.mm.protobuf.g(hVar.f332692a, 0, hVar.f332693b);
                    nh5Var.c(gVar);
                    nh5Var.f405658d = gVar.f181696a.length;
                    nh5Var.f405659e = true;
                    bi6Var.f395591n = nh5Var;
                    bi6Var.f395587g = hVar.f332693b;
                } else {
                    nh5 nh5Var2 = new nh5();
                    nh5Var2.c(com.tencent.mm.protobuf.g.b(new byte[1]));
                    bi6Var.f395591n = nh5Var2;
                    bi6Var.f395587g = 1;
                }
                int i36 = bi6Var.f395591n.f405658d;
                this.f332686g = System.currentTimeMillis();
                return dispatch(sVar, this.f332684e, this);
            }
        }
        m2.e("MicroMsg.NetSceneUploadVoiceRemind", "Get info Failed file:".concat(str), null);
        this.f332687h = eo.k.a() + 10000;
        return -1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 329;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01bb  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r23, int r24, int r25, java.lang.String r26, com.tencent.mm.network.v0 r27, byte[] r28) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q24.g.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 240;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        bi6 bi6Var = (bi6) ((com.tencent.mm.modelbase.o) v0Var).f66620a.f66594a;
        int i16 = bi6Var.f395586f;
        int i17 = bi6Var.f395591n.f405658d;
        return p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 o1Var) {
        r.e(this.f332685f);
    }
}

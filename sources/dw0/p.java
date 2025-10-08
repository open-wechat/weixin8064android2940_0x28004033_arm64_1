package dw0;

import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import hu0.i1;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import nt0.s9;
import nt0.w1;
import org.chromium.net.NetError;
import r53.i3;
import r53.q3;
import rg0.j1;
import wq4.bi6;
import wq4.ci6;
import wq4.nh5;

/* loaded from: classes7.dex */
public class p extends n1 implements com.tencent.mm.network.l0 {
    public final e4 A;
    public final hu0.m0 B;

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f216690d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f216691e;

    /* renamed from: f */
    public final String f216692f;

    /* renamed from: g */
    public long f216693g;

    /* renamed from: h */
    public String f216694h;

    /* renamed from: i */
    public final int f216695i;

    /* renamed from: m */
    public long f216696m;

    /* renamed from: n */
    public int f216697n;

    /* renamed from: o */
    public int f216698o;

    /* renamed from: p */
    public final boolean f216699p;

    /* renamed from: q */
    public boolean f216700q;

    /* renamed from: r */
    public boolean f216701r;

    /* renamed from: s */
    public String f216702s;

    /* renamed from: t */
    public String f216703t;

    /* renamed from: u */
    public boolean f216704u;

    /* renamed from: v */
    public boolean f216705v;

    /* renamed from: w */
    public boolean f216706w;

    /* renamed from: x */
    public int f216707x;

    /* renamed from: y */
    public long f216708y;

    /* renamed from: z */
    public long f216709z;

    public p(String str, boolean z16) {
        this(str, 0);
        this.f216699p = z16;
    }

    public final void K(int i16, String str) {
        if (this.f216704u) {
            u.c(this.f216692f, 3, i16, this.f216709z, this.f216705v, str);
        } else if (this.f216699p) {
            u.c(this.f216692f, 2, i16, this.f216709z, this.f216705v, str);
        } else {
            u.c(this.f216692f, 1, i16, this.f216709z, this.f216705v, str);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        int format;
        int i16;
        int i17;
        wn4.b bVarFa;
        wn4.b bVarFa2;
        com.tencent.mm.modelbase.g1 g1Var;
        this.f216690d = u0Var;
        this.f216706w = false;
        String str = this.f216692f;
        if (str == null) {
            m2.e("MicroMsg.NetSceneUploadVoice", "doScene:  filename null!", null);
            this.f216697n = eo.k.a() + 10000;
            return -1;
        }
        w0 w0VarJ = x0.j(str);
        if (w0VarJ != null) {
            int i18 = w0VarJ.f216741i;
            if ((i18 > 1 && i18 <= 3) || i18 == 8) {
                this.f216693g = w0VarJ.f216745m;
                this.f216694h = w0VarJ.f216735c;
                if (!x0.c(this.f216692f)) {
                    m2.e("MicroMsg.NetSceneUploadVoice", "checkVoiceNetTimes Failed file:" + this.f216692f, null);
                    x0.s(this.f216692f);
                    this.f216697n = eo.k.a() + 10000;
                    return -1;
                }
                this.f216705v = d3.E4(w0VarJ.f216735c);
                t tVar = new t();
                int i19 = w0VarJ.f216741i;
                if (i19 == 8) {
                    this.f216707x = 0;
                    x0.b(w0VarJ.f216734b);
                    format = 0;
                    i16 = 1;
                } else {
                    if (i19 == 3) {
                        this.f216706w = true;
                    }
                    j jVarH = x0.h(null, this.f216692f);
                    if (jVarH == null) {
                        this.f216697n = eo.k.a() + 10000;
                        m2.e("MicroMsg.NetSceneUploadVoice", "doScene: fileOp is null, fileName:%s", this.f216692f);
                        return -1;
                    }
                    format = jVarH.getFormat();
                    t tVarD = jVarH.d(w0VarJ.f216738f, 6000);
                    if (tVarD == null) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 242L, 1L, false);
                        this.f216697n = eo.k.a() + 10000;
                        m2.e("MicroMsg.NetSceneUploadVoice", "doScene: readRes is null, fileName:%s", this.f216692f);
                        return -1;
                    }
                    eo.k.a();
                    if (tVarD.f216722d < 0) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 241L, 1L, false);
                        m2.e("MicroMsg.NetSceneUploadVoice", "Err doScene READ file[" + this.f216692f + "] read ret:" + tVarD.f216722d + " readlen:" + tVarD.f216720b + " newOff:" + tVarD.f216721c + " netOff:" + w0VarJ.f216738f, null);
                        x0.s(this.f216692f);
                        this.f216697n = eo.k.a() + 10000;
                        return -1;
                    }
                    int i26 = tVarD.f216721c;
                    this.f216698o = i26;
                    if (i26 < w0VarJ.f216738f || i26 >= 469000) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 240L, 1L, false);
                        m2.e("MicroMsg.NetSceneUploadVoice", "Err doScene READ file[" + this.f216692f + "] newOff:" + this.f216698o + " OldtOff:" + w0VarJ.f216738f, null);
                        x0.s(this.f216692f);
                        this.f216697n = eo.k.a() + 10000;
                        return -1;
                    }
                    this.f216707x = 0;
                    int i27 = tVarD.f216720b;
                    if (i27 == 0 && !this.f216706w) {
                        m2.e("MicroMsg.NetSceneUploadVoice", "doScene:  file:" + this.f216692f + " No Data temperature , will be retry", null);
                        this.f216697n = eo.k.a() + 10000;
                        return -1;
                    }
                    if (this.f216706w) {
                        int i28 = w0VarJ.f216740h;
                        if (i28 <= 0) {
                            m2.e("MicroMsg.NetSceneUploadVoice", "Err doScene READ file[" + this.f216692f + "] read totalLen:" + w0VarJ.f216740h, null);
                            x0.s(this.f216692f);
                            this.f216697n = eo.k.a() + 10000;
                            return -1;
                        }
                        if (i28 > i26 && i27 < 6000) {
                            m2.e("MicroMsg.NetSceneUploadVoice", "Err doScene READ file[" + this.f216692f + "] readlen:" + tVarD.f216720b + " newOff:" + tVarD.f216721c + " netOff:" + w0VarJ.f216738f + " totalLen:" + w0VarJ.f216740h, null);
                            x0.s(this.f216692f);
                            this.f216697n = eo.k.a() + 10000;
                            return -1;
                        }
                        if (i28 <= i26) {
                            i8 i8VarCh = sn0.g0.ch(w0VarJ.f216735c, w0VarJ.f216745m);
                            Integer num = (Integer) x0.f216761b.get(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).sb(i8VarCh, this.f216692f, false));
                            if (num != null && num.intValue() != 0) {
                                int iIntValue = ((Integer) x0.f216762c.get(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).sb(i8VarCh, this.f216692f, false))).intValue();
                                t tVarD2 = jVarH.d(0, iIntValue);
                                int iF = x0.f(num.intValue() & 255, tVarD2.f216719a, 0, tVarD2.f216720b);
                                if (num.intValue() != iF) {
                                    m2.e("MicroMsg.NetSceneUploadVoice", "Checksum error file. realChecksum:%d, tempChecksum:%d, total:%d, rr.length:%d", Integer.valueOf(iF), num, Integer.valueOf(iIntValue), Integer.valueOf(tVarD2.f216720b));
                                    m2.e("MicroMsg.NetSceneUploadVoice", "Checksum error file[" + this.f216692f + "] readlen:" + tVarD.f216720b + " newOff:" + tVarD.f216721c + " netOff:" + w0VarJ.f216738f + " totalLen:" + w0VarJ.f216740h, null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 173L, 1L, false);
                                    x0.f216761b.put(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).sb(i8VarCh, this.f216692f, false), Integer.valueOf(iF));
                                    Integer num2 = (Integer) x0.f216763d.get(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).sb(i8VarCh, this.f216692f, false));
                                    if (num2 != null && num2.intValue() != 0) {
                                        byte[] bArr = tVarD2.f216719a;
                                        int i29 = tVarD2.f216720b;
                                        synchronized (x0.class) {
                                            if (bArr == null) {
                                                i17 = 0;
                                            } else if (bArr.length == 0) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                                for (int i36 = 0; i36 < i29; i36++) {
                                                    i17 += bArr[0 + i36];
                                                }
                                            }
                                        }
                                        if (num2.intValue() != i17) {
                                            m2.e("MicroMsg.NetSceneUploadVoice", "Checksum error file. cacheSimpleChecksum:%d, realSimpleChecksum:%d", num2, Integer.valueOf(i17));
                                            x0.s(this.f216692f);
                                            this.f216697n = eo.k.a() + 10000;
                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 174L, 1L, false);
                                            return -1;
                                        }
                                    }
                                }
                            }
                            this.f216707x = 1;
                        }
                    }
                    i16 = 0;
                    tVar = tVarD;
                }
                int iC = w0VarJ.f216744l;
                m2.j("MicroMsg.NetSceneUploadVoice", "info.getVoiceLength: %s", Integer.valueOf(iC));
                if (iC == 0) {
                    String str2 = this.f216692f;
                    HashMap map = x0.f216760a;
                    synchronized (map) {
                        iC = (map.get(str2) == null || (g1Var = (com.tencent.mm.modelbase.g1) ((WeakReference) map.get(str2)).get()) == null) ? -1 : (int) g1Var.c();
                    }
                    m2.j("MicroMsg.NetSceneUploadVoice", "getCurrentRecordFileLen: %s", Integer.valueOf(iC));
                    if (iC < 0) {
                        iC = ((this.f216698o - 6) / 32) * 20;
                        m2.j("MicroMsg.NetSceneUploadVoice", "getMinTimeByOffset: %s", Integer.valueOf(iC));
                    }
                }
                if (!this.f216704u && this.f216699p) {
                    prepareDispatcher(sVar);
                    if (!this.f216706w) {
                        this.A.c(500L, 500L);
                        return 0;
                    }
                    this.A.d();
                    if (!this.f216700q) {
                        ql3.f.INSTANCE.idkeyStat(111L, 50L, 1L, false);
                        m2.j("MicroMsg.NetSceneUploadVoice", "start voice cdn upload", null);
                        dm.l lVar = new dm.l();
                        lVar.field_fileType = 15;
                        lVar.field_fullpath = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).vb(v55.p.f378949j, this.f216692f, false);
                        lVar.field_mediaId = "VoiceData" + this.f216692f;
                        lVar.field_totalLen = w6.l(lVar.field_fullpath);
                        if (this.f216705v) {
                            lVar.field_chattype = 1;
                        } else {
                            lVar.field_chattype = 0;
                        }
                        this.f216708y = SystemClock.elapsedRealtime();
                        if (((wv.f) ((xv.x) bv4.n0.c(xv.x.class))).sa(lVar, new WeakReference(this.B)) == null) {
                            return -1;
                        }
                        this.f216700q = true;
                        return 0;
                    }
                    if (!this.f216701r) {
                        return 0;
                    }
                    m2.j("MicroMsg.NetSceneUploadVoice", "start voice cgi", null);
                    this.f216698o = (int) w6.l(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).vb(v55.p.f378949j, this.f216692f, false));
                    this.f216707x = 1;
                    com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
                    lVar2.f66574a = new bi6();
                    lVar2.f66575b = new ci6();
                    lVar2.f66576c = "/cgi-bin/micromsg-bin/uploadvoice";
                    lVar2.f66577d = 127;
                    lVar2.f66578e = 19;
                    lVar2.f66579f = 1000000019;
                    com.tencent.mm.modelbase.o oVarA = lVar2.a();
                    this.f216691e = oVarA;
                    bi6 bi6Var = (bi6) oVarA.f66620a.f66594a;
                    bi6Var.f395584d = w1.s();
                    bi6Var.f395585e = w0VarJ.f216735c;
                    bi6Var.f395586f = w0VarJ.f216738f;
                    bi6Var.f395588h = w0VarJ.f216736d;
                    bi6Var.f395590m = iC;
                    bi6Var.f395592o = this.f216707x;
                    bi6Var.f395598u = w0VarJ.f216737e;
                    bi6Var.f395593p = i16;
                    bi6Var.f395597t = this.f216695i;
                    bi6Var.f395594q = s9.f(null);
                    if (((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).fa(w0VarJ.f216735c)) {
                        bi6Var.f395600w = ((u1) ((i3) j1.s(i3.class))).fa().X(w0VarJ.f216735c);
                    }
                    bi6Var.f395594q = ((ti1.d1) on.a.f321068a).b(w0VarJ.f216735c, (int) w0VarJ.f216745m);
                    bi6Var.f395595r = format;
                    bi6Var.f395601x = this.f216702s;
                    bi6Var.f395602y = this.f216703t;
                    bi6Var.f395586f = 0;
                    bi6Var.f395587g = this.f216698o;
                    m73.b bVarX0 = ((j73.e) ((o50.e) bv4.n0.c(o50.e.class))).ga().x0(w0VarJ.f216756x, w0VarJ.f216745m);
                    if (bVarX0 != null && (bVarFa2 = ((j73.e) ((o50.e) bv4.n0.c(o50.e.class))).fa(bVarX0, true)) != null) {
                        bi6Var.f395603z = bVarFa2.toXml();
                    }
                    return dispatch(sVar, this.f216691e, this);
                }
                com.tencent.mm.modelbase.l lVar3 = new com.tencent.mm.modelbase.l();
                lVar3.f66574a = new bi6();
                lVar3.f66575b = new ci6();
                lVar3.f66576c = "/cgi-bin/micromsg-bin/uploadvoice";
                lVar3.f66577d = 127;
                lVar3.f66578e = 19;
                lVar3.f66579f = 1000000019;
                com.tencent.mm.modelbase.o oVarA2 = lVar3.a();
                this.f216691e = oVarA2;
                bi6 bi6Var2 = (bi6) oVarA2.f66620a.f66594a;
                bi6Var2.f395584d = w1.s();
                bi6Var2.f395585e = w0VarJ.f216735c;
                bi6Var2.f395586f = w0VarJ.f216738f;
                bi6Var2.f395588h = w0VarJ.f216736d;
                bi6Var2.f395590m = iC;
                bi6Var2.f395592o = this.f216707x;
                bi6Var2.f395598u = w0VarJ.f216737e;
                bi6Var2.f395593p = i16;
                bi6Var2.f395597t = this.f216695i;
                bi6Var2.f395594q = s9.f(null);
                if (((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).fa(w0VarJ.f216735c)) {
                    bi6Var2.f395600w = ((u1) ((i3) j1.s(i3.class))).fa().X(w0VarJ.f216735c);
                }
                bi6Var2.f395594q = ((ti1.d1) on.a.f321068a).b(w0VarJ.f216735c, (int) w0VarJ.f216745m);
                bi6Var2.f395595r = format;
                if (i16 != 1) {
                    nh5 nh5Var = new nh5();
                    com.tencent.mm.protobuf.g gVar = new com.tencent.mm.protobuf.g(tVar.f216719a, 0, tVar.f216720b);
                    nh5Var.c(gVar);
                    nh5Var.f405658d = gVar.f181696a.length;
                    nh5Var.f405659e = true;
                    bi6Var2.f395591n = nh5Var;
                    bi6Var2.f395587g = tVar.f216720b;
                } else {
                    nh5 nh5Var2 = new nh5();
                    nh5Var2.c(com.tencent.mm.protobuf.g.b(new byte[1]));
                    bi6Var2.f395591n = nh5Var2;
                    bi6Var2.f395587g = 1;
                }
                m73.b bVarX02 = ((j73.e) ((o50.e) bv4.n0.c(o50.e.class))).ga().x0(w0VarJ.f216756x, w0VarJ.f216745m);
                if (bVarX02 != null && (bVarFa = ((j73.e) ((o50.e) bv4.n0.c(o50.e.class))).fa(bVarX02, true)) != null) {
                    bi6Var2.f395603z = bVarFa.toXml();
                }
                int i37 = bi6Var2.f395591n.f405658d;
                m2.j("MicroMsg.NetSceneUploadVoice", "doScene MsgId:" + w0VarJ.f216737e + " voiceFormat:" + format + " file:" + this.f216692f + " readBytes:" + tVar.f216720b + " neTTTOff:" + w0VarJ.f216738f + " neWWWOff:" + this.f216698o + " endFlag:" + this.f216707x + " cancelFlag:" + i16 + " status:" + w0VarJ.f216741i + " voiceLen:" + iC + " ExtCommonInfoXml:" + bi6Var2.f395603z, null);
                this.f216696m = System.currentTimeMillis();
                this.f216708y = SystemClock.elapsedRealtime();
                return dispatch(sVar, this.f216691e, this);
            }
        }
        m2.e("MicroMsg.NetSceneUploadVoice", "Get info Failed file:" + this.f216692f, null);
        this.f216697n = eo.k.a() + 10000;
        return -1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getDispatchInterceptRet(com.tencent.mm.network.s sVar, com.tencent.mm.network.v0 v0Var, com.tencent.mm.network.l0 l0Var) {
        return dv0.d1.a(new g73.a(this.f216693g, this.f216694h), this) ? NetError.ERR_SSL_BAD_RECORD_MAC_ALERT : super.getDispatchInterceptRet(sVar, v0Var, l0Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 127;
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02f9  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r35, int r36, int r37, java.lang.String r38, com.tencent.mm.network.v0 r39, byte[] r40) {
        /*
            Method dump skipped, instructions count: 1132
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dw0.p.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 60;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean securityLimitCountReach() {
        boolean zSecurityLimitCountReach = super.securityLimitCountReach();
        if (zSecurityLimitCountReach) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 239L, 1L, false);
        }
        return zSecurityLimitCountReach;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        bi6 bi6Var = (bi6) ((com.tencent.mm.modelbase.o) v0Var).f66620a.f66594a;
        if (!this.f216699p) {
            long j16 = bi6Var.f395598u;
            int i16 = bi6Var.f395586f;
            nh5 nh5Var = bi6Var.f395591n;
            int i17 = nh5Var.f405658d;
            int i18 = bi6Var.f395592o;
            if ((j16 == 0 && i16 != 0) || ((nh5Var == null || i17 == 0) && i18 != 1 && bi6Var.f395593p != 1)) {
                return p1.EFailed;
            }
        }
        return p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 o1Var) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 238L, 1L, false);
        x0.s(this.f216692f);
    }

    public p(String str, int i16) {
        this.f216697n = 0;
        this.f216698o = 0;
        this.f216699p = false;
        this.f216700q = false;
        this.f216701r = false;
        this.f216702s = "";
        this.f216703t = "";
        this.f216704u = false;
        this.f216705v = false;
        this.f216706w = false;
        this.f216707x = 0;
        this.f216708y = 0L;
        this.f216709z = 0L;
        this.A = new e4(new q(this), true);
        this.B = new hu0.m0() { // from class: dw0.p$$a
            @Override // hu0.m0
            public final void a(hu0.j1 j1Var) {
                p pVar = this.f216710a;
                pVar.getClass();
                i1 i1Var = j1Var.f264993a;
                Integer numValueOf = Integer.valueOf(j1Var.f264995c);
                String str2 = pVar.f216692f;
                m2.j("MicroMsg.NetSceneUploadVoice", "CdnPLCJavaHelperListener fileName:%s %s %s", str2, i1Var, numValueOf);
                i1 i1Var2 = j1Var.f264993a;
                int iOrdinal = i1Var2.ordinal();
                if (iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        ql3.f.INSTANCE.idkeyStat(111L, 51L, 1L, false);
                        dm.g gVar = j1Var.f264998f;
                        if (gVar != null) {
                            String str3 = gVar.field_aesKey;
                            pVar.f216702s = str3;
                            String str4 = gVar.field_fileId;
                            pVar.f216703t = str4;
                            long j16 = gVar.field_fileLength;
                            pVar.f216701r = true;
                            m2.j("MicroMsg.NetSceneUploadVoice", "onUploadVoiceSuccess cdnAesKey:%s cdnVoiceUrl:%s cdnFileLength:%s", str3, str4, Long.valueOf(j16));
                            j1.e().j(new s(pVar));
                            return;
                        }
                        return;
                    }
                    if (iOrdinal == 5) {
                        dm.f fVar = j1Var.f264997e;
                        if (fVar != null) {
                            m2.j("MicroMsg.NetSceneUploadVoice", "onUploadVoiceProgress fileName:%s %s/%s", str2, Long.valueOf(fVar.field_finishedLength), Long.valueOf(j1Var.f264997e.field_toltalLength));
                            return;
                        }
                        return;
                    }
                    if (iOrdinal != 12 && iOrdinal != 14 && iOrdinal != 16) {
                        return;
                    }
                }
                m2.e("MicroMsg.NetSceneUploadVoice", "cdn upload failed, fallback to cgi %s", i1Var2.name());
                pVar.f216704u = true;
                String str5 = pVar.f216692f;
                int iOrdinal2 = i1Var2.ordinal();
                int i17 = iOrdinal2 != 3 ? iOrdinal2 != 12 ? iOrdinal2 != 14 ? iOrdinal2 != 16 ? 330 : 334 : 332 : 331 : 333;
                long j17 = pVar.f216708y;
                boolean z16 = x8.f182599a;
                u.c(str5, 2, i17, SystemClock.elapsedRealtime() - j17, pVar.f216705v, null);
                j1.e().j(new r(pVar));
            }
        };
        nh5.a.g(null, str != null);
        this.f216692f = str;
        this.f216695i = i16;
    }
}

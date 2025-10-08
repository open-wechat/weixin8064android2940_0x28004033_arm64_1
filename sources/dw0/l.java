package dw0;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.TPOptionalID;
import hu0.i1;
import hu0.j1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import nt0.f8;
import wq4.ac0;
import wq4.nh5;
import wq4.un6;
import wq4.zb0;

/* loaded from: classes7.dex */
public class l extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: s */
    public static f8 f216659s;

    /* renamed from: t */
    public static f8 f216660t;

    /* renamed from: u */
    public static final List f216661u = new ArrayList();

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f216662d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f216663e;

    /* renamed from: f */
    public final String f216664f;

    /* renamed from: g */
    public final String f216665g;

    /* renamed from: h */
    public final String f216666h;

    /* renamed from: i */
    public int f216667i = 0;

    /* renamed from: m */
    public boolean f216668m = false;

    /* renamed from: n */
    public boolean f216669n = false;

    /* renamed from: o */
    public long f216670o = 0;

    /* renamed from: p */
    public long f216671p = 0;

    /* renamed from: q */
    public final e4 f216672q = new e4(new o(this), false);

    /* renamed from: r */
    public final hu0.m0 f216673r = new hu0.m0() { // from class: dw0.l$$a
        @Override // hu0.m0
        public final void a(j1 j1Var) {
            w0 w0VarJ;
            int iA;
            l lVar = this.f216674a;
            lVar.getClass();
            dm.l lVar2 = j1Var.f264996d;
            String str = lVar.f216664f;
            String str2 = (lVar2 == null || TextUtils.isEmpty(lVar2.field_fullpath)) ? str : lVar2.field_fullpath;
            Integer numValueOf = Integer.valueOf(j1Var.f264995c);
            i1 i1Var = j1Var.f264993a;
            m2.j("MicroMsg.NetSceneDownloadVoice", "CdnPLCJavaHelperListener fullPath: %s, fileName:%s %s %s", str2, str, i1Var, numValueOf);
            int iOrdinal = i1Var.ordinal();
            String str3 = lVar.f216666h;
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    ql3.f.INSTANCE.idkeyStat(111L, 57L, 1L, false);
                    if (j1Var.f264998f != null) {
                        boolean zE4 = d3.E4(str3);
                        j jVarI = x0.i(v55.p.a(x0.k(str), v55.w.f378993u), lVar.f216665g, str, true);
                        if (jVarI != null) {
                            iA = jVarI.a(str2);
                        } else {
                            m2.e("MicroMsg.NetSceneDownloadVoice", "cdn download, fileOperator is null", null);
                            w6.h(str2);
                            iA = -1;
                        }
                        int iU = x0.u(str, (int) j1Var.f264998f.field_fileLength, null);
                        m2.j("MicroMsg.NetSceneDownloadVoice", "cdn voice download success %s ret:%s", Long.valueOf(j1Var.f264998f.field_fileLength), Integer.valueOf(iU));
                        if (iA < 0 || iU == 0) {
                            m2.e("MicroMsg.NetSceneDownloadVoice", "cdn voice Write Failed File:" + str + " ret:" + iU + "newSize: " + iA, null);
                            lVar.f216668m = true;
                            lVar.doScene(lVar.dispatcher(), lVar.f216662d);
                            u.a(lVar.f216664f, 2, 220, SystemClock.elapsedRealtime() - lVar.f216670o, zE4, null);
                            return;
                        }
                        if (iU >= 0) {
                            if (iU != 1) {
                                m2.e("MicroMsg.NetSceneDownloadVoice", "cdn voice download unreachable code", null);
                                return;
                            }
                            u.a(lVar.f216664f, 2, 100, SystemClock.elapsedRealtime() - lVar.f216670o, zE4, null);
                            lVar.K();
                            lVar.f216662d.onSceneEnd(0, 0, "", lVar);
                            return;
                        }
                        u.a(lVar.f216664f, 2, 225, SystemClock.elapsedRealtime() - lVar.f216670o, zE4, iU + "");
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 229L, 1L, false);
                        lVar.f216662d.onSceneEnd(0, 0, "", lVar);
                        return;
                    }
                    return;
                }
                if (iOrdinal == 2) {
                    dm.f fVar = j1Var.f264997e;
                    if (fVar != null) {
                        long j16 = fVar.field_finishedLength;
                        if (j16 != fVar.field_toltalLength) {
                            m2.j("MicroMsg.NetSceneDownloadVoice", "cdn voice download progress filename:%s %s/%s ret:%s", str, Long.valueOf(j1Var.f264997e.field_finishedLength), Long.valueOf(j1Var.f264997e.field_toltalLength), Integer.valueOf(x0.u(str, (int) j16, null)));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 10) {
                    return;
                }
            }
            m2.e("MicroMsg.NetSceneDownloadVoice", "cdn download error, fallback to cgi download %s", i1Var.name());
            boolean zE42 = d3.E4(str3);
            String str4 = lVar.f216664f;
            int iOrdinal2 = i1Var.ordinal();
            int i16 = iOrdinal2 != 0 ? iOrdinal2 != 10 ? iOrdinal2 != 6 ? iOrdinal2 != 7 ? x61.a1.CTRL_INDEX : x61.b0.CTRL_INDEX : x61.z0.CTRL_INDEX : 234 : 233;
            long j17 = lVar.f216670o;
            boolean z16 = x8.f182599a;
            u.a(str4, 2, i16, SystemClock.elapsedRealtime() - j17, zE42, null);
            lVar.f216668m = true;
            HashMap map = x0.f216760a;
            m2.j("MicroMsg.VoiceLogic", "clearDownloadStatus: %s", str);
            if (str != null && (w0VarJ = x0.j(str)) != null) {
                w0VarJ.f216739g = 0;
                w0VarJ.f216741i = 5;
                w0VarJ.f216733a = 80;
                if (!x0.w(w0VarJ)) {
                    m2.s("MicroMsg.VoiceLogic", "clearDownloadStatus: update storage error %s", str);
                }
            }
            w6.h(str2);
            lVar.doScene(lVar.dispatcher(), lVar.f216662d);
        }
    };

    public l(w0 w0Var) {
        nh5.a.g(null, w0Var != null);
        String str = w0Var.f216734b;
        this.f216664f = str;
        nh5.a.g(null, str != null);
        String str2 = w0Var.f216748p;
        this.f216665g = str2;
        String str3 = w0Var.f216735c;
        this.f216666h = str3;
        m2.j("MicroMsg.NetSceneDownloadVoice", "NetSceneDownloadVoice[%s]:  file[%s] voiceFormat[%s] user[%s]", toString(), str, str2, str3);
    }

    public final void K() {
        i8 i8VarK = x0.k(this.f216664f);
        if (i8VarK != null) {
            f8 f8Var = f216659s;
            if (f8Var != null) {
                f8Var.a(i8VarK);
            }
            ((rd5.t0) rd5.t0.f344539d).B(new m(this, i8VarK));
            Iterator it = ((ArrayList) f216661u).iterator();
            while (it.hasNext()) {
                x3.h(new n(this, (k) it.next(), i8VarK));
            }
        }
    }

    public final void L(int i16, String str) {
        boolean zE4 = d3.E4(this.f216666h);
        if (this.f216668m) {
            u.a(this.f216664f, 3, i16, this.f216671p, zE4, str);
        } else {
            u.a(this.f216664f, 1, i16, this.f216671p, zE4, str);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        un6 un6Var;
        this.f216662d = u0Var;
        prepareDispatcher(sVar);
        String str = this.f216664f;
        if (str == null) {
            m2.e("MicroMsg.NetSceneDownloadVoice", "doScene:  filename null!", null);
            this.f216667i = eo.k.a() + 10000;
            return -1;
        }
        w0 w0VarJ = x0.j(str);
        if (w0VarJ != null) {
            int i16 = w0VarJ.f216741i;
            if (i16 == 5 || i16 == 6) {
                m2.j("MicroMsg.NetSceneDownloadVoice", "doScene file:" + str + " netTimes:" + w0VarJ.f216747o, null);
                if (!x0.c(str)) {
                    m2.e("MicroMsg.NetSceneDownloadVoice", "checkVoiceNetTimes Failed file:".concat(str), null);
                    x0.s(str);
                    this.f216667i = eo.k.a() + 10000;
                    return -1;
                }
                int i17 = w0VarJ.f216738f;
                int i18 = w0VarJ.f216739g;
                int i19 = i17 - i18;
                if (i19 <= 0) {
                    if (w0VarJ.f216741i != 5) {
                        x0.u(str, i18, null);
                        this.f216667i = eo.k.a() + 10000;
                        return -1;
                    }
                    m2.e("MicroMsg.NetSceneDownloadVoice", "doScene file:" + str + " Net:" + w0VarJ.f216738f + " Local:" + w0VarJ.f216739g, null);
                    this.f216667i = eo.k.a() + 10000;
                    return -1;
                }
                if (w0VarJ.f216740h == i17) {
                    this.f216669n = true;
                }
                this.f216670o = SystemClock.elapsedRealtime();
                boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("VoiceCdnDownloadSwitch", 0) == 1;
                m2.j("MicroMsg.NetSceneDownloadVoice", "canUseCdnDownload %s, forceDisableCdn %s", Boolean.valueOf(z16), Boolean.valueOf(this.f216668m));
                if (!this.f216668m && z16 && (un6Var = w0VarJ.f216755w) != null && !x8.K0(un6Var.f411806d) && !x8.K0(w0VarJ.f216755w.f411807e)) {
                    ql3.f.INSTANCE.idkeyStat(111L, 56L, 1L, false);
                    dm.l lVar = new dm.l();
                    lVar.field_mediaId = "VoiceData".concat(str);
                    lVar.field_fullpath = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).vb(v55.p.f378949j, str, true).concat("_cdn");
                    lVar.field_fileType = 15;
                    un6 un6Var2 = w0VarJ.f216755w;
                    lVar.field_aesKey = un6Var2.f411807e;
                    lVar.field_fileId = un6Var2.f411806d;
                    if (d3.E4(w0VarJ.f216735c)) {
                        lVar.field_chattype = 1;
                    } else {
                        lVar.field_chattype = 0;
                    }
                    m2.j("MicroMsg.NetSceneDownloadVoice", "startCdnVoiceDownload %s %s %s %s", lVar.field_mediaId, lVar.field_fullpath, lVar.field_aesKey, lVar.field_fileId);
                    return ((wv.f) ((xv.x) bv4.n0.c(xv.x.class))).ma(lVar, new WeakReference(this.f216673r)) == null ? -1 : 0;
                }
                com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
                lVar2.f66574a = new zb0();
                lVar2.f66575b = new ac0();
                lVar2.f66576c = "/cgi-bin/micromsg-bin/downloadvoice";
                lVar2.f66577d = 128;
                lVar2.f66578e = 20;
                lVar2.f66579f = 1000000020;
                com.tencent.mm.modelbase.o oVarA = lVar2.a();
                this.f216663e = oVarA;
                zb0 zb0Var = (zb0) oVarA.f66620a.f66594a;
                zb0Var.f415915g = w0VarJ.f216736d;
                zb0Var.f415916h = w0VarJ.f216737e;
                zb0Var.f415914f = i19;
                zb0Var.f415913e = w0VarJ.f216739g;
                String str2 = this.f216666h;
                if (d3.E4(str2)) {
                    zb0Var.f415917i = str2;
                    zb0Var.f415918m = w0VarJ.f216752t;
                }
                m2.j("MicroMsg.NetSceneDownloadVoice", "[%s]doScene req.ClientMsgId:%s req.MsgId:%d req.NewMsgId:%d, req.Length:%d req.Offset:%d req.ChatRoomName:%s req.MasterBufId %d", toString(), zb0Var.f415915g, Integer.valueOf(zb0Var.f415912d), Long.valueOf(zb0Var.f415916h), Integer.valueOf(zb0Var.f415914f), Integer.valueOf(zb0Var.f415913e), zb0Var.f415917i, Long.valueOf(zb0Var.f415918m));
                return dispatch(sVar, this.f216663e, this);
            }
        }
        m2.e("MicroMsg.NetSceneDownloadVoice", "Get info Failed file:".concat(str), null);
        this.f216667i = eo.k.a() + 10000;
        return -1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 128;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        StringBuilder sb6 = new StringBuilder("onGYNetEnd[");
        sb6.append(toString());
        sb6.append("] file:");
        String str2 = this.f216664f;
        sb6.append(str2);
        sb6.append(" + id:");
        sb6.append(i16);
        sb6.append(" errtype:");
        sb6.append(i17);
        sb6.append(" errCode:");
        sb6.append(i18);
        m2.j("MicroMsg.NetSceneDownloadVoice", sb6.toString(), null);
        long j16 = this.f216671p;
        long j17 = this.f216670o;
        boolean z16 = x8.f182599a;
        this.f216671p = j16 + (SystemClock.elapsedRealtime() - j17);
        ac0 ac0Var = (ac0) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (ac0Var.f394625n == 1) {
            x0.a(null, str2);
            L(240, null);
            return;
        }
        if (i18 == -22) {
            x0.s(str2);
            this.f216662d.onSceneEnd(i17, i18, str, this);
            L(222, null);
            return;
        }
        if (i17 == 4 && i18 != 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 231L, 1L, false);
            x0.s(str2);
            this.f216662d.onSceneEnd(i17, i18, str, this);
            L(223, i18 + "");
            return;
        }
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 230L, 1L, false);
            m2.e("MicroMsg.NetSceneDownloadVoice", "onGYNetEnd  errType:" + i17 + " errCode:" + i18 + " resp:" + v0Var.getRespObj().getRetCode(), null);
            this.f216662d.onSceneEnd(i17, i18, str, this);
            L(224, String.format("type:%d;code:%d", Integer.valueOf(i17), Integer.valueOf(i18)));
            return;
        }
        nh5 nh5Var = ac0Var.f394623i;
        int i19 = nh5Var.f405658d;
        com.tencent.mm.protobuf.g gVar = nh5Var.f405660f;
        if (gVar == null) {
            m2.e("MicroMsg.NetSceneDownloadVoice", "onGYNetEnd get recv Buffer null", null);
            x0.s(str2);
            this.f216662d.onSceneEnd(i17, i18, str, this);
            L(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, null);
            return;
        }
        byte[] bArrG = gVar.g();
        if (bArrG.length == 0) {
            m2.e("MicroMsg.NetSceneDownloadVoice", "onGYNetEnd Recv Buf ZERO length ", null);
            x0.s(str2);
            this.f216662d.onSceneEnd(i17, i18, str, this);
            L(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, null);
            return;
        }
        v55.p pVarA = v55.p.a(x0.k(str2), v55.w.f378993u);
        String str3 = this.f216665g;
        int iC = x0.i(pVarA, str3, str2, true).c(bArrG, bArrG.length, ac0Var.f394619e);
        if (iC < 0) {
            m2.e("MicroMsg.NetSceneDownloadVoice", "onGYNetEnd Write Failed File:" + str2 + " ret:" + iC, null);
            x0.s(str2);
            this.f216662d.onSceneEnd(i17, i18, str, this);
            L(220, null);
            return;
        }
        m2.j("MicroMsg.NetSceneDownloadVoice", "OnRecvEnd : file:" + str2 + " filesize:" + iC + " voiceFormat:" + str3, null);
        int iU = x0.u(str2, iC, null);
        StringBuilder sb7 = new StringBuilder("OnRecvEnd[");
        sb7.append(toString());
        sb7.append("] : file:%s ret:%s");
        m2.j("MicroMsg.NetSceneDownloadVoice", sb7.toString(), str2, Integer.valueOf(iU));
        if (iU >= 0) {
            if (iU != 1) {
                long j18 = this.f216669n ? 0L : 1000L;
                this.f216672q.c(j18, j18);
                return;
            } else {
                L(100, null);
                K();
                this.f216662d.onSceneEnd(i17, i18, str, this);
                return;
            }
        }
        L(225, iU + "");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 229L, 1L, false);
        m2.e("MicroMsg.NetSceneDownloadVoice", "onGYNetEnd file:" + str2 + "updateAfterRecv Ret:" + iU, null);
        this.f216662d.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 100;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean securityLimitCountReach() {
        boolean zSecurityLimitCountReach = super.securityLimitCountReach();
        if (zSecurityLimitCountReach) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 232L, 1L, false);
        }
        return zSecurityLimitCountReach;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        String str;
        zb0 zb0Var = (zb0) ((com.tencent.mm.modelbase.o) v0Var).f66620a.f66594a;
        if (zb0Var.f415916h != 0 && (str = zb0Var.f415915g) != null && str.length() != 0 && zb0Var.f415914f > 0 && zb0Var.f415913e >= 0) {
            return p1.EOk;
        }
        x0.s(this.f216664f);
        return p1.EFailed;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 o1Var) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 233L, 1L, false);
        x0.s(this.f216664f);
    }
}

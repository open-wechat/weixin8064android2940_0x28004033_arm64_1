package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import dl.dq;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import wq4.mg6;
import wq4.ng6;

/* loaded from: classes7.dex */
public class p4 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {
    public dm.g A;
    public final IListener B;

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f178778d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f178779e;

    /* renamed from: h */
    public String f178782h;

    /* renamed from: i */
    public final long f178783i;

    /* renamed from: m */
    public final String f178784m;

    /* renamed from: p */
    public final String f178787p;

    /* renamed from: f */
    public d f178780f = null;

    /* renamed from: g */
    public rn0.q f178781g = null;

    /* renamed from: n */
    public boolean f178785n = true;

    /* renamed from: o */
    public boolean f178786o = true;

    /* renamed from: q */
    public ap4.e f178788q = null;

    /* renamed from: r */
    public boolean f178789r = false;

    /* renamed from: s */
    public long f178790s = 0;

    /* renamed from: t */
    public String f178791t = "";

    /* renamed from: u */
    public boolean f178792u = false;

    /* renamed from: v */
    public boolean f178793v = false;

    /* renamed from: w */
    public final ap4.f f178794w = new e4(this);

    /* renamed from: x */
    public final dm.j f178795x = new o4(this);

    /* renamed from: y */
    public boolean f178796y = false;

    /* renamed from: z */
    public int f178797z = 0;

    public p4(long j16, String str, String str2) {
        this.f178783i = -1L;
        this.f178784m = null;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.B = new IListener<RecogQBarOfImageFileResultEvent>(b0Var) { // from class: com.tencent.mm.pluginsdk.model.app.NetSceneUploadAppAttach$6
            {
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws UnsupportedEncodingException {
                String strEncode;
                rn0.q qVarU;
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
                String str3 = "";
                String str4 = recogQBarOfImageFileResultEvent.f52010g.f212846a;
                p4 p4Var = this.f178578d;
                if (str4.equals(p4Var.f178780f.field_fileFullPath)) {
                    i6 i6Var = i6.f181266a;
                    String strD = i6Var.d(recogQBarOfImageFileResultEvent);
                    int iB = i6Var.b(recogQBarOfImageFileResultEvent);
                    try {
                        strEncode = URLEncoder.encode(strD, rv.f32703b);
                    } catch (UnsupportedEncodingException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneUploadAppAttach", e16, "", new Object[0]);
                        strEncode = "";
                    }
                    if (p4Var.f178797z == 1) {
                        d dVar = p4Var.f178780f;
                        i8 i8VarCh = sn0.g0.ch(dVar.field_msgInfoTalker, dVar.field_msgInfoId);
                        tv0.x xVar = new tv0.x();
                        xVar.a("20toUser", p4Var.f178782h + ",");
                        xVar.a("21source", "4,");
                        xVar.a("22qrUrl", strEncode + ",");
                        StringBuilder sb6 = new StringBuilder();
                        dm.g gVar = p4Var.A;
                        sb6.append(gVar == null ? "" : gVar.field_filemd5);
                        sb6.append(",");
                        xVar.a("23md5", sb6.toString());
                        StringBuilder sb7 = new StringBuilder();
                        dm.g gVar2 = p4Var.A;
                        sb7.append(gVar2 == null ? "" : gVar2.field_fileId);
                        sb7.append(",");
                        xVar.a("24cdnFileId", sb7.toString());
                        StringBuilder sb8 = new StringBuilder();
                        dm.g gVar3 = p4Var.A;
                        sb8.append(gVar3 == null ? "" : gVar3.field_aesKey);
                        sb8.append(",");
                        xVar.a("25cdnAesKey", sb8.toString());
                        if (i8VarCh.n2() && (qVarU = rn0.q.u(i8VarCh.j())) != null) {
                            str3 = qVarU.f347415d;
                        }
                        xVar.a("26appip", str3 + ",");
                        xVar.a("27toUsersCount", ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(p4Var.f178782h) + ",");
                        xVar.a("28codeType", iB + ",");
                        xVar.a("29msgid", Long.valueOf(i8VarCh.P0()));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "report qrCodeImgChatting(13628): " + xVar.c(), null);
                        j50.x xVar2 = (j50.x) bv4.n0.c(j50.x.class);
                        String string = xVar.toString();
                        ((i50.u) xVar2).getClass();
                        com.tencent.mm.modelstat.l0.g(13628, string);
                    }
                    p4Var.B.dead();
                }
                return false;
            }
        };
        this.f178783i = j16;
        this.f178784m = str;
        this.f178787p = str2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mg6();
        lVar.f66575b = new ng6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadappattach";
        lVar.f66577d = 220;
        lVar.f66578e = 105;
        lVar.f66579f = 1000000105;
        this.f178778d = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summerbig new NetSceneUploadAppAttach rowid[%d], emoticonmd5[%s], stack[%s]", Long.valueOf(j16), str, new com.tencent.mm.sdk.platformtools.c4());
    }

    public static void K(p4 p4Var, String str) {
        p4Var.getClass();
        ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ca(p4Var.f178780f.field_fileFullPath, 6, str, null);
        String str2 = p4Var.f178780f.field_fileFullPath;
    }

    public final int L(boolean z16) {
        StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = ");
        sb6.append(z16);
        sb6.append(", stack = ");
        boolean z17 = x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
        return 101;
    }

    public final void M(dm.g gVar) {
        if (this.f178780f.field_type != 2) {
            return;
        }
        this.f178797z = 1;
        if (this.f178796y) {
            return;
        }
        this.A = gVar;
        this.f178796y = true;
        RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
        this.B.alive();
        String str = this.f178780f.field_fileFullPath;
        dq dqVar = recogQBarOfImageFileEvent.f52008g;
        dqVar.f212628b = str;
        dqVar.f212627a = System.currentTimeMillis();
        recogQBarOfImageFileEvent.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:282:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03e0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x05a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x06d5  */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r42, com.tencent.mm.modelbase.u0 r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2132
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.p4.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 220;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        int i19;
        if (i17 == 3 && i18 == -1 && !x8.K0(this.f178791t)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadAppAttach", "cdntra using cdn trans,  wait cdn service callback! clientid:%s", this.f178791t);
            return;
        }
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "onGYNetEnd : errType = " + i17 + ", errCode = " + i18, null);
            eo.k.a();
            this.f178779e.onSceneEnd(i17, i18, str, this);
            return;
        }
        ng6 ng6Var = (ng6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        String str2 = ng6Var.f405642d;
        if (str2 != null && this.f178784m == null && (!str2.equals(this.f178780f.field_appId) || !ng6Var.f405644f.equals(this.f178780f.field_clientAppDataId))) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "argument is not consistent", null);
            eo.k.a();
            this.f178779e.onSceneEnd(3, -1, "", this);
            return;
        }
        int i26 = ng6Var.f405646h;
        if (i26 >= 0) {
            long j16 = i26;
            d dVar = this.f178780f;
            long j17 = dVar.field_totalLen;
            if (j16 == j17 && (i19 = ng6Var.f405647i) >= 0 && i19 <= j17) {
                dVar.field_offset = i19;
                dVar.field_mediaSvrId = t0.b(ng6Var.f405643e) ? ng6Var.f405643e : "";
                d dVar2 = this.f178780f;
                if (dVar2.field_status == 105) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadAppAttach", "onGYNetEnd STATUS PAUSE [" + this.f178780f.field_mediaSvrId + "," + this.f178780f.field_offset + "] ", null);
                    this.f178779e.onSceneEnd(i17, -1, "", this);
                    return;
                }
                if (dVar2.field_offset == dVar2.field_totalLen) {
                    if (x8.K0(dVar2.field_mediaSvrId)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "finish upload but mediaid == null!", null);
                        eo.k.a();
                        this.f178779e.onSceneEnd(3, -1, "", this);
                        t0.N(this.f178780f.systemRowid, ms.a.d(-4));
                        return;
                    }
                    this.f178780f.field_status = 199L;
                }
                boolean zUpdate = l5.aa().update(this.f178780f, new String[0]);
                if (!zUpdate) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "onGYNetEnd update info ret:" + zUpdate, null);
                    eo.k.a();
                    M(null);
                    this.f178779e.onSceneEnd(3, -1, "", this);
                    return;
                }
                if (this.f178780f.field_status == 199) {
                    this.f178779e.onSceneEnd(0, 0, "", this);
                    return;
                } else {
                    if (doScene(dispatcher(), this.f178779e) < 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "onGYNetEnd : doScene fail", null);
                        this.f178779e.onSceneEnd(3, -1, "", this);
                        return;
                    }
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "dataLen, startPos or totalLen is incorrect", null);
        eo.k.a();
        this.f178779e.onSceneEnd(3, -1, "", this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 3200;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }
}

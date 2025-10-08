package aw0;

import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.pluginsdk.model.q3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.Map;
import nt0.s9;
import org.chromium.net.NetError;
import wq4.on5;

/* loaded from: classes7.dex */
public class p1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f9883d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f9884e;

    /* renamed from: f */
    public final String f9885f;

    /* renamed from: g */
    public final int f9886g;

    /* renamed from: h */
    public String f9887h;

    /* renamed from: i */
    public dm.g f9888i;

    /* renamed from: m */
    public final com.tencent.mm.modelimage.d0 f9889m;

    /* renamed from: n */
    public String f9890n;

    /* renamed from: o */
    public t2 f9891o;

    /* renamed from: p */
    public int f9892p;

    /* renamed from: q */
    public final boolean f9893q;

    /* renamed from: r */
    public String f9894r;

    /* renamed from: s */
    public t2 f9895s;

    /* renamed from: t */
    public dm.g f9896t;

    /* renamed from: u */
    public final dm.j f9897u = new r1(this);

    public p1(String str, int i16, dm.g gVar, com.tencent.mm.modelimage.d0 d0Var, boolean z16) {
        this.f9885f = null;
        this.f9886g = 0;
        this.f9888i = null;
        this.f9889m = null;
        nh5.a.g(null, str != null);
        nh5.a.g(null, d0Var != null);
        this.f9885f = str;
        this.f9888i = gVar;
        this.f9889m = d0Var;
        this.f9886g = i16;
        this.f9893q = z16;
    }

    public static void K(p1 p1Var) {
        if (p1Var.f9895s == null) {
            return;
        }
        t2 t2Var = p1Var.f9891o;
        String strB = hu0.x1.b("upvideo", t2Var.f9973j, t2Var.h(), p1Var.f9891o.S);
        if (x8.K0(strB)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideoOrigin", "%s cdntra genClientId failed not use cdn file:%s", p1Var.N(), p1Var.f9891o.d());
            return;
        }
        String strDa = ((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(sn0.g0.ch(p1Var.f9891o.h(), p1Var.f9891o.f9977n), false);
        p1Var.f9890n = strB;
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_NetSceneUploadVideo_1";
        lVar.f214949f = p1Var.f9897u;
        lVar.field_mediaId = strB;
        lVar.field_fullpath = strDa;
        lVar.field_appType = 11;
        lVar.field_fileType = 4;
        lVar.field_talker = p1Var.f9891o.h();
        lVar.N = "HDVideo:1";
        lVar.field_enable_hitcheck = !com.tencent.mm.storage.d3.F3(p1Var.f9891o.h()) && p1Var.f9893q;
        if (com.tencent.mm.storage.d3.F3(p1Var.f9891o.h())) {
            lVar.field_sendmsg_viacdn = false;
        } else if (q3.b(strDa)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(106L, 30L, 1L, false);
        }
        lVar.field_largesvideo = 1;
        int iL = (int) w6.l(lVar.field_thumbpath);
        p1Var.f9892p = iL;
        if (iL >= 5242880) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideoOrigin", "%s cdntra thumb[%s][%d] Too Big Not Use CDN TRANS", p1Var.N(), lVar.field_thumbpath, Integer.valueOf(p1Var.f9892p));
            return;
        }
        Map mapC = da.c(p1Var.f9891o.g(), "msg", null);
        if (mapC != null) {
            lVar.field_fileId = (String) mapC.get(".msg.videomsg.$cdnrawvideourl");
            lVar.field_aesKey = (String) mapC.get(".msg.videomsg.$cdnrawvideoaeskey");
            if (x8.K0(lVar.field_fileId) || x8.K0(lVar.field_aesKey)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOrigin", "%s cdntra parse video recv xml failed", p1Var.N());
                try {
                    String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("UseVideoHash");
                    if (strD == null) {
                        strD = "";
                    }
                    String[] strArrSplit = strD.split(",");
                    rg0.j1.i();
                    int iB = rj.m.b(rg0.j1.b().h(), 100);
                    boolean z16 = strArrSplit != null && strArrSplit.length >= 1 && x8.O(strArrSplit[0], 0) >= iB;
                    boolean z17 = strArrSplit != null && strArrSplit.length >= 2 && x8.O(strArrSplit[1], 0) >= iB;
                    if (strArrSplit != null && strArrSplit.length >= 3) {
                        x8.O(strArrSplit[2], 0);
                    }
                    if (vs4.c.a()) {
                        z17 = true;
                        z16 = true;
                    }
                    String[] strArrH = z16 ? m2.ya().h(strDa, x8.O(strArrSplit[2], 0)) : null;
                    if (z17 && strArrH != null && strArrH.length == 2) {
                        lVar.field_fileId = strArrH[0];
                        lVar.field_aesKey = strArrH[1];
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOrigin", "Check use videohash :%s", c4.c(e16));
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOrigin", "%s cdntra parse video recv xml failed", p1Var.N());
            try {
                String strD2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("UseVideoHash");
                if (strD2 == null) {
                    strD2 = "";
                }
                String[] strArrSplit2 = strD2.split(",");
                rg0.j1.i();
                int iB2 = rj.m.b(rg0.j1.b().h(), 100);
                boolean z18 = strArrSplit2 != null && strArrSplit2.length >= 1 && x8.O(strArrSplit2[0], 0) >= iB2;
                boolean z19 = strArrSplit2 != null && strArrSplit2.length >= 2 && x8.O(strArrSplit2[1], 0) >= iB2;
                if (strArrSplit2 != null && strArrSplit2.length >= 3) {
                    x8.O(strArrSplit2[2], 0);
                }
                if (vs4.c.a()) {
                    z19 = true;
                    z18 = true;
                }
                String[] strArrH2 = z18 ? m2.ya().h(strDa, x8.O(strArrSplit2[2], 0)) : null;
                if (z19 && strArrH2 != null && strArrH2.length == 2) {
                    lVar.field_fileId = strArrH2[0];
                    lVar.field_aesKey = strArrH2[1];
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOrigin", "Check use videohash :%s", c4.c(e17));
            }
        }
        if (x8.K0(lVar.field_aesKey)) {
            lVar.field_aesKey = "";
            lVar.field_fileId = "";
            lVar.field_aesKey = ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).aa();
            lVar.field_enable_hitcheck = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOrigin", "%s summersafecdn check hit cache VideoHash origin video :%s %s %s %b %d", p1Var.N(), lVar.field_mediaId, lVar.field_fileId, lVar.field_aesKey, Boolean.valueOf(p1Var.f9893q), Integer.valueOf(lVar.field_largesvideo));
        if (((ISightJNIService) bv4.n0.c(ISightJNIService.class)).isH265VideoVFS(strDa)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOrigin", "origin video upload h265, set file format to x265", null);
            lVar.field_fileFormat = 2;
        } else {
            lVar.field_fileFormat = 1;
        }
        if (!((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 226L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOrigin", "%s cdntra addSendTask failed.", p1Var.N());
            p1Var.f9890n = "";
        } else {
            fs4.d0 d0Var = fs4.d0.f233201a;
            String str = p1Var.f9885f;
            if (str == null) {
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).b(new fs4.u(str), "MicroMsg.VideoSendReporter");
        }
    }

    public final void L(t2 t2Var, dm.g gVar, dm.g gVar2) throws Throwable {
        lx.b bVarMa;
        t2 t2VarG;
        t2Var.f9974k = x8.i1();
        t2Var.p(199);
        t2Var.U = 2098436;
        b3.R(t2Var);
        String str = t2Var.S;
        if (b3.s() && gVar2 != null && !x8.K0(str) && (t2VarG = b3.g(str)) != null) {
            t2VarG.f9974k = x8.i1();
            t2VarG.p(199);
            t2VarG.U = z41.y.CTRL_INDEX;
            b3.R(t2VarG);
        }
        i8 i8VarCh = sn0.g0.ch(this.f9891o.h(), this.f9891o.f9977n);
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_c2c_video_retransmit_use_link_enable, v55.y.RepairerConfig_Media_C2CVideoReTransmitUseLink_Int, 0) == 1;
        this.f9883d.onSceneEnd(0, 0, "", this);
        if (!b3.t() || this.f9887h == null) {
            this.f9889m.a(0, 0);
        }
        dm.g gVar3 = this.f9896t;
        if (gVar3 != null) {
            M(gVar3);
        } else {
            M(gVar);
        }
        if (z16) {
            String str2 = this.f9885f;
            if (i8VarCh != null && gVar != null) {
                String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8VarCh, v55.w.f378991s, str2, false);
                String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8VarCh, str2, false);
                if (w6.k(strCb)) {
                    if (x8.K0(t2Var.f())) {
                        String strQ = w6.q(strLb);
                        bVarMa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strCb, i8VarCh.getType(), gVar.field_filemd5, null);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOrigin", "check video thumb dup, fileName = " + str2 + " result = " + ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strLb, i8VarCh.getType(), strQ, null).f301238a, null);
                    } else {
                        bVarMa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ma(this.f9891o.f(), strCb, strLb, i8VarCh.getType(), this.f9891o.f9976m, w6.q(this.f9891o.f()));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOrigin", "check video dup, fileName = " + str2 + " result = " + bVarMa.f301238a, null);
                }
            }
            if (gVar2 == null || x8.K0(str) || i8VarCh == null) {
                return;
            }
            String strDa = ((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(i8VarCh, false);
            if (w6.k(strDa)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOrigin", "check video dup origin, fileName = " + str2 + " result = " + ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strDa, i8VarCh.getType(), gVar2.field_filemd5, null).f301238a, null);
            }
        }
    }

    public final void M(dm.g gVar) {
        i8 i8VarCh = sn0.g0.ch(this.f9891o.h(), this.f9891o.f9977n);
        g2.aa().ma(gVar, ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8VarCh, v55.w.f378991s, this.f9885f, false), !x8.K0(this.f9891o.M) ? this.f9891o.M : s9.u(i8VarCh.G), i8VarCh.P0());
    }

    public final String N() {
        return this.f9885f + "_" + hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:363:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x036c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x054c A[Catch: Exception -> 0x0571, TryCatch #8 {Exception -> 0x0571, blocks: (B:412:0x04dd, B:415:0x04f4, B:417:0x050d, B:419:0x0511, B:424:0x051f, B:426:0x0525, B:432:0x0536, B:434:0x053a, B:435:0x0541, B:439:0x054c, B:443:0x0562, B:445:0x0566), top: B:502:0x04dd }] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x02f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:492:0x02f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:496:0x068f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:498:0x02cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:500:0x068a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:508:0x02d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:514:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O(int r38, int r39, java.lang.String r40, wq4.on5 r41, com.tencent.mm.modelbase.n1 r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1683
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.p1.O(int, int, java.lang.String, wq4.on5, com.tencent.mm.modelbase.n1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00fb  */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r21, com.tencent.mm.modelbase.u0 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.p1.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getDispatchInterceptRet(com.tencent.mm.network.s sVar, com.tencent.mm.network.v0 v0Var, com.tencent.mm.network.l0 l0Var) {
        t2 t2Var = this.f9891o;
        return dv0.d1.a(new g73.a(t2Var.f9977n, t2Var.f9981r), this) ? NetError.ERR_SSL_BAD_RECORD_MAC_ALERT : super.getDispatchInterceptRet(sVar, v0Var, l0Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6828;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOrigin", "%s cdntra onGYNetEnd errtype[%d %d]", N(), Integer.valueOf(i17), Integer.valueOf(i18));
        on5 on5Var = (on5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        String str2 = this.f9885f;
        t2 t2VarG = b3.g(str2);
        this.f9891o = t2VarG;
        com.tencent.mm.modelimage.d0 d0Var = this.f9889m;
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOrigin", "ERR: onGYNetEnd Get INFO FAILED :" + str2, null);
            fs4.d0.f233201a.k(null, this.f9885f, 5, 0L, 0L, 0L, 0L, this.f9894r != null, -1);
            this.f9883d.onSceneEnd(i17, i18, str, this);
            d0Var.a(3, -1);
            return;
        }
        if (i17 == 4 && i18 == 102) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOrigin", "summersafecdn ERR: MM_ERR_GET_AESKEY_FAILED errtype:" + i17 + " errCode:" + i18 + "  file:" + str2 + " user:" + this.f9891o.h(), null);
            fs4.d0.f233201a.k(null, this.f9885f, 4, 0L, 0L, 0L, 0L, this.f9894r != null, i18);
            this.f9883d.onSceneEnd(i17, i18, str, this);
            d0Var.a(i17, i18);
            return;
        }
        if (i17 == 4 && i18 == -22) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOrigin", "ERR: onGYNetEnd BLACK  errtype:" + i17 + " errCode:" + i18 + "  file:" + str2 + " user:" + this.f9891o.h(), null);
            fs4.d0.f233201a.k(null, this.f9885f, 4, 0L, 0L, 0L, 0L, this.f9894r != null, i18);
            b3.E(str2);
            this.f9883d.onSceneEnd(i17, i18, str, this);
            d0Var.a(i17, i18);
            return;
        }
        if (i17 == 4 && i18 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOrigin", "ERR: onGYNetEnd SERVER FAILED errtype:" + i17 + " errCode:" + i18 + "  file:" + str2 + " user:" + this.f9891o.h(), null);
            b3.H(str2);
            fs4.d0.f233201a.k(null, this.f9885f, 4, 0L, 0L, 0L, 0L, this.f9894r != null, i18);
            this.f9883d.onSceneEnd(i17, i18, str, this);
            d0Var.a(i17, i18);
            return;
        }
        if (i17 == 0 && i18 == 0) {
            O(i17, i18, str, on5Var, this);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOrigin", "ERR: onGYNetEnd FAILED (WILL RETRY) errtype:" + i17 + " errCode:" + i18 + "  file:" + str2 + " user:" + this.f9891o.h(), null);
        b3.H(str2);
        fs4.d0.f233201a.k(null, this.f9885f, 4, 0L, 0L, 0L, 0L, this.f9894r != null, i18);
        this.f9883d.onSceneEnd(i17, i18, str, this);
        d0Var.a(i17, i18);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(com.tencent.mm.modelbase.o1 o1Var) {
        b3.H(this.f9885f);
    }
}

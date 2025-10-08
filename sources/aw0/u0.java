package aw0;

import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.pluginsdk.model.q3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.Map;
import nt0.s9;
import org.chromium.net.NetError;
import wq4.e74;
import wq4.u26;
import wq4.wh6;

/* loaded from: classes7.dex */
public class u0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f9990d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f9991e;

    /* renamed from: f */
    public final String f9992f;

    /* renamed from: h */
    public final int f9994h;

    /* renamed from: n */
    public t2 f9997n;

    /* renamed from: p */
    public final eo.j f9999p;

    /* renamed from: t */
    public final int f10003t;

    /* renamed from: g */
    public String f9993g = "";

    /* renamed from: i */
    public int f9995i = 0;

    /* renamed from: m */
    public boolean f9996m = false;

    /* renamed from: o */
    public boolean f9998o = false;

    /* renamed from: q */
    public boolean f10000q = true;

    /* renamed from: r */
    public String f10001r = "";

    /* renamed from: s */
    public long f10002s = 0;

    /* renamed from: u */
    public boolean f10004u = false;

    /* renamed from: v */
    public boolean f10005v = false;

    /* renamed from: w */
    public int f10006w = 0;

    /* renamed from: x */
    public final ap4.f f10007x = new a1(this);

    /* renamed from: y */
    public final dm.j f10008y = new f1(this);

    /* renamed from: z */
    public final ap4.f f10009z = new j1(this);
    public final dm.j A = new m1(this);
    public final e4 B = new e4(new n1(this), true);

    public u0(String str) {
        this.f9999p = null;
        this.f10003t = 4;
        nh5.a.g(null, str != null);
        this.f9992f = str;
        t2 t2VarG = b3.g(str);
        this.f9997n = t2VarG;
        if (t2VarG != null) {
            this.f9994h = 2500;
        } else {
            this.f9994h = 0;
        }
        this.f9999p = new eo.j();
        t2 t2Var = this.f9997n;
        if (t2Var != null && 3 == t2Var.f9987x) {
            this.f10003t = 6;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s NetSceneUploadVideo:  videoType:[%d]", Q(), Integer.valueOf(this.f10003t));
    }

    public static void K(final u0 u0Var, final dm.g gVar) throws Throwable {
        final t2 t2Var = u0Var.f9997n;
        if (t2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideo", "onlyDoUpload, video info is null !", null);
            return;
        }
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideo", "onlyDoUpload, cdn result is null !", null);
            return;
        }
        final ao4.d dVar = new ao4.d();
        dVar.fromXml(t2Var.g());
        ao4.c cVarM = dVar.m();
        if (x8.K0(cVarM.getString(cVarM.f8312d + 0)) && !gVar.b()) {
            ao4.c cVarM2 = dVar.m();
            cVarM2.set(cVarM2.f8312d + 0, gVar.field_aesKey);
            ao4.c cVarM3 = dVar.m();
            cVarM3.set(cVarM3.f8312d + 2, gVar.field_aesKey);
            ao4.c cVarM4 = dVar.m();
            cVarM4.set(cVarM4.f8312d + 1, gVar.field_fileId);
            ao4.c cVarM5 = dVar.m();
            cVarM5.set(cVarM5.f8312d + 3, gVar.field_fileId);
            t2Var.f9986w = dVar.toXml();
            t2Var.U = 2097152;
            b3.R(t2Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "do check before md5 check, aeskey = " + gVar.field_aesKey, null);
        }
        if (!gVar.b() || !x8.K0(gVar.field_aesKey)) {
            u0Var.O(t2Var, gVar);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "onlyDoUpload, upload by cdn hit md5, do md5 check", null);
        ((nh3.b) ((pw.f) bv4.n0.c(pw.f.class))).aa(gVar.field_fileId, gVar.field_filemd5, gVar.field_mp4identifymd5, gVar.field_filecrc, new pw.e() { // from class: aw0.u0$$a
            @Override // pw.e
            public final void a(String str, int i16, int i17) throws Throwable {
                u0 u0Var2 = this.f10010a;
                u0Var2.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "on Md5 check, aeskey = %s, errType = %d, errCode = %d", str, Integer.valueOf(i16), Integer.valueOf(i17));
                if (i16 != 0 || i17 != 0) {
                    u0Var2.f9990d.onSceneEnd(4, 102, "", u0Var2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "on Md5 chech failed, do reUpload", null);
                    return;
                }
                ao4.d dVar2 = dVar;
                ao4.c cVarM6 = dVar2.m();
                cVarM6.set(cVarM6.f8312d + 0, str);
                ao4.c cVarM7 = dVar2.m();
                cVarM7.set(cVarM7.f8312d + 2, str);
                String xml = dVar2.toXml();
                t2 t2Var2 = t2Var;
                t2Var2.f9986w = xml;
                t2Var2.U = 2097152;
                b3.R(t2Var2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "on Md5 check, recv xml = %s", t2Var2.g());
                u0Var2.O(t2Var2, gVar);
            }
        });
    }

    public final int L() {
        int i16;
        int i17 = 0;
        String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, this.f9997n.d(), false);
        if (!ez0.c.a(strCb)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideo", "%s check preload length but it not mp4.", Q());
            return 0;
        }
        ez0.b bVar = new ez0.b();
        long jA = bVar.a(strCb);
        long j16 = bVar.f224633a;
        if (jA < 131072 && jA > 0 && (i16 = this.f9997n.f9976m) > 5) {
            long j17 = bVar.f224634b;
            if (j17 > 0 && j16 > 0 && (i17 = ((int) j16) + ((int) ((j17 * 5) / i16))) <= 131072) {
                i17 += 131072;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s check preload length[%d] moovPos[%d %d] duration[%d] filelen[%d]", Q(), Integer.valueOf(i17), Long.valueOf(jA), Long.valueOf(j16), Integer.valueOf(this.f9997n.f9976m), Long.valueOf(bVar.f224634b));
        return i17;
    }

    public final boolean M() throws Throwable {
        String str;
        boolean z16;
        boolean z17;
        int i16;
        String strH = this.f9997n.h();
        if (nt0.b2.S(strH)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideo", "%s cdntra not use cdn user:%s", Q(), strH);
            return false;
        }
        if (!ap4.c.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "isAllow2UseCdnWithXLab = false", null);
            return false;
        }
        if (!((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).sa(2) && this.f9997n.f9984u != 1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideo", "%s cdntra not use cdn flag:%b getCdnInfo:%d", Q(), Boolean.valueOf(((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).sa(2)), Integer.valueOf(this.f9997n.f9984u));
            return false;
        }
        boolean zT = b3.t();
        String str2 = this.f9992f;
        if (!zT) {
            z16 = false;
            str = "";
        } else if (com.tencent.mm.storage.d3.B4(this.f9997n.h()) || com.tencent.mm.storage.d3.A4(this.f9997n.h())) {
            t2 t2Var = this.f9997n;
            String strB = hu0.x1.b("upimgthumb", t2Var.f9973j, t2Var.h(), this.f9997n.d());
            this.f10001r = strB;
            if (x8.K0(strB)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideo", "%s cdntra genClientId failed not use cdn file:%s", Q(), this.f9997n.d());
            } else {
                String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, str2, false);
                dm.l lVar = new dm.l();
                lVar.f214947d = "task_NetSceneUploadVideo_2";
                lVar.f214949f = this.f10008y;
                lVar.field_mediaId = this.f10001r;
                lVar.field_fullpath = strLb;
                lVar.field_thumbpath = N(strLb);
                lVar.field_fileType = 3;
                lVar.field_enable_hitcheck = false;
                lVar.field_talker = this.f9997n.h();
                lVar.field_chattype = com.tencent.mm.storage.d3.A4(this.f9997n.h()) ? 1 : 0;
                lVar.field_priority = 2;
                lVar.field_needStorage = false;
                lVar.field_isStreamMedia = false;
                lVar.field_trysafecdn = true;
                int iL = (int) w6.l(lVar.field_thumbpath);
                if (iL >= 5242880) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideo", "%s cdntra thumb[%s][%d] Too Big Not Use CDN TRANS", Q(), lVar.field_thumbpath, Integer.valueOf(iL));
                } else {
                    Map mapC = da.c(this.f9997n.g(), "msg", null);
                    if (mapC != null) {
                        lVar.field_fileId = (String) mapC.get(".msg.videomsg.$cdnvideourl");
                        lVar.field_aesKey = (String) mapC.get(".msg.videomsg.$aeskey");
                    }
                    if (x8.K0(lVar.field_aesKey) || x8.K0(lVar.field_aesKey)) {
                        str = "";
                        lVar.field_aesKey = str;
                        lVar.field_fileId = str;
                    } else {
                        str = "";
                    }
                    z16 = ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar);
                }
            }
            str = "";
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "is not c2c scene, do not go thumbFirst process", null);
            z16 = false;
            str = "";
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "go place holder video process", null);
            return true;
        }
        if (b3.s()) {
            String strN = N(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, str2, false));
            long jL = w6.l(strN);
            if (jL >= 5242880) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideo", "%s cdntra thumb[%s][%d] Too Big Not Use CDN TRANS", Q(), strN, Long.valueOf(jL));
            } else if (com.tencent.mm.storage.d3.B4(this.f9997n.h()) || com.tencent.mm.storage.d3.A4(this.f9997n.h())) {
                com.tencent.mm.modelimage.n2 n2VarJ = com.tencent.mm.modelimage.n2.j();
                n2VarJ.f66998o = str2;
                n2VarJ.f66999p = 0;
                n2VarJ.f67004u = this.f10000q;
                n2VarJ.f67001r = new c1(this);
                n2VarJ.f216438i = 20;
                n2VarJ.a().a();
                z17 = true;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "is not c2c scene, do not go origin video process", null);
            }
            z17 = false;
        } else {
            z17 = false;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "go origin video process", null);
            return true;
        }
        t2 t2Var2 = this.f9997n;
        String strB2 = hu0.x1.b("upvideo", t2Var2.f9973j, strH, t2Var2.d());
        this.f10001r = strB2;
        if (x8.K0(strB2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideo", "%s cdntra genClientId failed not use cdn file:%s", Q(), this.f9997n.d());
            return false;
        }
        String strLb2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, str2, false);
        p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
        v55.w wVar = v55.w.f378991s;
        String strCb = ((y40.b) t0Var).cb(null, wVar, str2, false);
        dm.l lVar2 = new dm.l();
        lVar2.f214947d = "task_NetSceneUploadVideo_1";
        lVar2.f214949f = this.A;
        lVar2.field_mediaId = this.f10001r;
        lVar2.field_fullpath = strCb;
        lVar2.field_thumbpath = N(strLb2);
        lVar2.field_fileType = 4;
        if (com.tencent.mm.storage.d3.F3(this.f9997n.h())) {
            lVar2.field_sendmsg_viacdn = false;
            if (com.tencent.mm.storage.d3.D3(this.f9997n.h())) {
                lVar2.field_appType = 6;
            }
        } else if (q3.b(strCb)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(106L, 30L, 1L, false);
        }
        lVar2.field_enable_hitcheck = !com.tencent.mm.storage.d3.F3(this.f9997n.h()) && this.f10000q;
        lVar2.field_largesvideo = mu0.r.Ka().ma(strCb) ? 1 : 0;
        t2 t2Var3 = this.f9997n;
        if (t2Var3 != null) {
            i16 = 3;
            if (3 == t2Var3.f9987x) {
                lVar2.field_smallVideoFlag = 1;
            }
        } else {
            i16 = 3;
        }
        Object[] objArr = new Object[i16];
        objArr[0] = Q();
        objArr[1] = Boolean.valueOf(this.f9997n.H == null);
        objArr[2] = str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s upload video MMSightExtInfo is null? %b %s", objArr);
        e74 e74Var = this.f9997n.H;
        if (e74Var != null && e74Var.f397992e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s local capture video, mark use large video", Q());
            lVar2.field_largesvideo = mu0.r.Ka().fa(mu0.r.Ka().Ia());
        }
        g2.aa().fa("", ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, wVar, str2, false), this.f9997n.h(), "", "", 2, 2);
        Object[] objArr2 = new Object[3];
        objArr2[0] = Q();
        objArr2[1] = this.f9997n.d();
        u26 u26Var = this.f9997n.E;
        objArr2[2] = u26Var == null ? "null" : u26Var.f411255m;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s checkAD file:%s adinfo:%s", objArr2);
        u26 u26Var2 = this.f9997n.E;
        if (u26Var2 != null && !x8.K0(u26Var2.f411255m)) {
            lVar2.field_advideoflag = 1;
        }
        lVar2.field_talker = strH;
        lVar2.field_chattype = com.tencent.mm.storage.d3.E4(strH) ? 1 : 0;
        lVar2.field_priority = 2;
        lVar2.field_needStorage = false;
        lVar2.field_isStreamMedia = false;
        lVar2.field_trysafecdn = true;
        w6.l(lVar2.field_fullpath);
        int iL2 = (int) w6.l(lVar2.field_thumbpath);
        this.f10006w = iL2;
        if (iL2 >= 5242880) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideo", "%s cdntra thumb[%s][%d] Too Big Not Use CDN TRANS", Q(), lVar2.field_thumbpath, Integer.valueOf(this.f10006w));
            return false;
        }
        Map mapC2 = da.c(this.f9997n.g(), "msg", null);
        if (mapC2 != null) {
            lVar2.field_fileId = (String) mapC2.get(".msg.videomsg.$cdnvideourl");
            lVar2.field_aesKey = (String) mapC2.get(".msg.videomsg.$aeskey");
            this.f10005v = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s cdntra parse video recv xml failed", Q());
            try {
                String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("UseVideoHash");
                if (strD == null) {
                    strD = str;
                }
                String[] strArrSplit = strD.split(",");
                rg0.j1.i();
                int iB = rj.m.b(rg0.j1.b().h(), 100);
                boolean z18 = strArrSplit != null && strArrSplit.length >= 1 && x8.O(strArrSplit[0], 0) >= iB;
                boolean z19 = strArrSplit != null && strArrSplit.length >= 2 && x8.O(strArrSplit[1], 0) >= iB;
                boolean z26 = strArrSplit != null && strArrSplit.length >= 3 && x8.O(strArrSplit[2], 0) >= iB;
                if (vs4.c.a()) {
                    z26 = true;
                    z18 = true;
                    z19 = true;
                }
                String[] strArrH = z18 ? m2.ya().h(strCb, x8.O(strArrSplit[2], 0)) : null;
                if (z19 && strArrH != null && strArrH.length == 2) {
                    lVar2.field_fileId = strArrH[0];
                    lVar2.field_aesKey = strArrH[1];
                    this.f10004u = true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s CheckUseVideoHash debug:%s str:%s [%s,%s,%s] hasHash:%s [%s,%s]", Q(), Boolean.valueOf(vs4.c.a()), strD, Boolean.valueOf(z18), Boolean.valueOf(z19), Boolean.valueOf(z26), Boolean.valueOf(this.f10004u), lVar2.field_fileId, lVar2.field_aesKey);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideo", "Check use videohash :%s", c4.c(e16));
            }
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr3 = new Object[2];
        objArr3[0] = Integer.valueOf((this.f10004u ? 1 : this.f10005v ? 2 : 0) + 700);
        objArr3[1] = Integer.valueOf(this.f9997n.f9969f);
        g0Var.c(12696, objArr3);
        if (x8.K0(lVar2.field_aesKey)) {
            lVar2.field_aesKey = str;
            lVar2.field_fileId = str;
            lVar2.field_aesKey = ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).aa();
            lVar2.field_enable_hitcheck = false;
        }
        if (((ISightJNIService) bv4.n0.c(ISightJNIService.class)).isH265VideoVFS(strCb)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "upload h265, set file format to x265", null);
            lVar2.field_fileFormat = 2;
        } else {
            lVar2.field_fileFormat = 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s summersafecdn check hit cache VideoHash :%s %s %s %b %d", Q(), lVar2.field_mediaId, lVar2.field_fileId, lVar2.field_aesKey, Boolean.valueOf(this.f10000q), Integer.valueOf(lVar2.field_largesvideo));
        if (!((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar2)) {
            g0Var.idkeyStat(111L, 226L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideo", "%s cdntra addSendTask failed.", Q());
            this.f10001r = str;
            return false;
        }
        fs4.d0.f233201a.h(str2);
        t2 t2Var4 = this.f9997n;
        if (t2Var4.f9984u == 1) {
            return true;
        }
        t2Var4.f9984u = 1;
        t2Var4.p(104);
        t2 t2Var5 = this.f9997n;
        t2Var5.f9963b = this.f10001r;
        t2Var5.U = 524544;
        b3.R(t2Var5);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0146 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String N(java.lang.String r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.u0.N(java.lang.String):java.lang.String");
    }

    public final void O(t2 t2Var, dm.g gVar) throws Throwable {
        lx.b bVarMa;
        t2Var.f9974k = x8.i1();
        t2Var.p(199);
        t2Var.U = 2098436;
        b3.R(t2Var);
        i8 i8VarCh = sn0.g0.ch(this.f9997n.h(), this.f9997n.f9977n);
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_c2c_video_retransmit_use_link_enable, v55.y.RepairerConfig_Media_C2CVideoReTransmitUseLink_Int, 0) == 1;
        this.f9990d.onSceneEnd(0, 0, "", this);
        P(gVar);
        if (!z16 || i8VarCh == null || gVar == null) {
            return;
        }
        p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
        v55.w wVar = v55.w.f378991s;
        String str = this.f9992f;
        String strCb = ((y40.b) t0Var).cb(i8VarCh, wVar, str, false);
        String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8VarCh, str, false);
        if (w6.k(strCb)) {
            if (x8.K0(t2Var.f())) {
                String strQ = w6.q(strLb);
                bVarMa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strCb, i8VarCh.getType(), gVar.field_filemd5, null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "check video thumb dup, fileName = " + str + " result = " + ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strLb, i8VarCh.getType(), strQ, null).f301238a, null);
            } else {
                bVarMa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ma(this.f9997n.f(), strCb, strLb, i8VarCh.getType(), this.f9997n.f9976m, w6.q(this.f9997n.f()));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "check video dup, fileName = " + str + " result = " + bVarMa.f301238a, null);
        }
    }

    public final void P(dm.g gVar) {
        i8 i8VarCh = sn0.g0.ch(this.f9997n.h(), this.f9997n.f9977n);
        g2.aa().ma(gVar, ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8VarCh, v55.w.f378991s, this.f9992f, false), !x8.K0(this.f9997n.M) ? this.f9997n.M : s9.u(i8VarCh.G), i8VarCh.P0());
    }

    public final String Q() {
        return this.f9992f + "_" + hashCode();
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s stop %s", Q(), this.f10001r);
        if (!x8.K0(this.f10001r)) {
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ma(this.f10001r);
        }
        this.f9996m = true;
        super.cancel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x00bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x01eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x01ec  */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.InputStream] */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r25, com.tencent.mm.modelbase.u0 r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1633
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.u0.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getDispatchInterceptRet(com.tencent.mm.network.s sVar, com.tencent.mm.network.v0 v0Var, com.tencent.mm.network.l0 l0Var) {
        t2 t2Var = this.f9997n;
        return dv0.d1.a(new g73.a(t2Var.f9977n, t2Var.f9981r), this) ? NetError.ERR_SSL_BAD_RECORD_MAC_ALERT : super.getDispatchInterceptRet(sVar, v0Var, l0Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public long getReturnTimeout() {
        return 1800000L;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.pay.u1.CTRL_INDEX;
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0314  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r25, int r26, int r27, java.lang.String r28, com.tencent.mm.network.v0 r29, byte[] r30) {
        /*
            Method dump skipped, instructions count: 1163
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.u0.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return this.f9994h;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean securityLimitCountReach() {
        boolean zSecurityLimitCountReach = super.securityLimitCountReach();
        if (zSecurityLimitCountReach) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 210L, 1L, false);
        }
        return zSecurityLimitCountReach;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        int i16;
        int i17;
        int i18;
        int i19;
        wh6 wh6Var = (wh6) ((com.tencent.mm.modelbase.o) v0Var).f66620a.f66594a;
        if (!x8.K0(wh6Var.f413393d) && wh6Var.f413408r > 0 && !x8.K0(wh6Var.f413394e) && !x8.K0(wh6Var.f413395f) && wh6Var.f413406q > 0 && (i16 = wh6Var.f413397h) <= (i17 = wh6Var.f413396g) && i16 >= 0 && (i18 = wh6Var.f413401n) <= (i19 = wh6Var.f413400m) && i18 >= 0 && ((i18 != i19 || i16 != i17) && i17 > 0 && i19 > 0 && (wh6Var.f413402o.f405658d > 0 || wh6Var.f413398i.f405658d > 0))) {
            return com.tencent.mm.modelbase.p1.EOk;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideo", "ERR: Security Check Failed file:" + this.f9992f + " user:" + wh6Var.f413395f, null);
        return com.tencent.mm.modelbase.p1.EFailed;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(com.tencent.mm.modelbase.o1 o1Var) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 221L, 1L, false);
        b3.H(this.f9992f);
    }
}

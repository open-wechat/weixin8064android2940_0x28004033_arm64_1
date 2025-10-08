package cx3;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.statistics.o0;
import com.tencent.mm.plugin.sns.storage.g2;
import com.tencent.mm.plugin.sns.storage.h2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import iw1.c0;
import iw1.e0;
import java.util.LinkedList;
import pw3.x0;
import wq4.bv5;
import wq4.cy5;
import wq4.dy5;
import wq4.nh5;
import wq4.t84;
import wq4.wc6;
import xv.z;
import yy0.o1;

/* loaded from: classes4.dex */
public final class e extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final g2 f206699d;

    /* renamed from: e, reason: collision with root package name */
    public final t84 f206700e;

    /* renamed from: f, reason: collision with root package name */
    public final m f206701f;

    /* renamed from: g, reason: collision with root package name */
    public final int f206702g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f206703h;

    /* renamed from: i, reason: collision with root package name */
    public final o f206704i;

    /* renamed from: m, reason: collision with root package name */
    public final int f206705m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f206706n;

    /* renamed from: o, reason: collision with root package name */
    public cy5 f206707o;

    /* renamed from: p, reason: collision with root package name */
    public int f206708p;

    /* renamed from: q, reason: collision with root package name */
    public int f206709q;

    /* renamed from: r, reason: collision with root package name */
    public String f206710r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f206711s;

    /* renamed from: t, reason: collision with root package name */
    public long f206712t;

    /* renamed from: u, reason: collision with root package name */
    public String f206713u;

    /* renamed from: v, reason: collision with root package name */
    public int f206714v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f206715w;

    /* renamed from: x, reason: collision with root package name */
    public u0 f206716x;

    /* renamed from: y, reason: collision with root package name */
    public final dm.j f206717y;

    public e(g2 snsMedia, t84 uploadInfo, m uploadCallback, int i16, int i17, boolean z16, String livePhotoUUId, o workHelper) throws Throwable {
        boolean z17;
        kotlin.jvm.internal.o.g(snsMedia, "snsMedia");
        kotlin.jvm.internal.o.g(uploadInfo, "uploadInfo");
        kotlin.jvm.internal.o.g(uploadCallback, "uploadCallback");
        kotlin.jvm.internal.o.g(livePhotoUUId, "livePhotoUUId");
        kotlin.jvm.internal.o.g(workHelper, "workHelper");
        this.f206699d = snsMedia;
        this.f206700e = uploadInfo;
        this.f206701f = uploadCallback;
        this.f206702g = i17;
        this.f206703h = z16;
        this.f206704i = workHelper;
        this.f206705m = 8192;
        this.f206710r = "";
        this.f206713u = "";
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        this.f206712t = System.currentTimeMillis();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new cy5();
        lVar.f66575b = new dy5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsupload";
        lVar.f66577d = 207;
        lVar.f66578e = 95;
        lVar.f66579f = 1000000095;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206706n = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SnsUploadRequest");
        this.f206707o = (cy5) fVar;
        m2.j("MicroMsg.SnsLivePhotoImgUpload", "start sns upload netScene localId " + i17 + "  offset " + snsMedia.d() + " path " + snsMedia.e() + " totalLen " + snsMedia.f(), null);
        o0.c(i17);
        if (!z16) {
            cy5 cy5Var = this.f206707o;
            if (cy5Var == null) {
                kotlin.jvm.internal.o.o("req");
                throw null;
            }
            cy5Var.f396886t = 1;
            m2.j("MicroMsg.SnsLivePhotoImgUpload", "this is single upload", null);
        }
        String strZ = x0.Z(snsMedia.e());
        this.f206710r = f6.d(l4.ga(), snsMedia.e()) + strZ;
        m2.j("MicroMsg.SnsLivePhotoImgUpload", "path: " + this.f206710r + " temPicName: " + strZ + " tmpPath: " + snsMedia.e(), null);
        this.f206709q = (int) w6.l(this.f206710r);
        this.f206711s = x0.m0(this.f206710r);
        m2.j("MicroMsg.SnsLivePhotoImgUpload", "totaLen " + this.f206709q + " isLongPic: " + this.f206711s + " livePhotoUUId: " + livePhotoUUId + " uploadInfoLivePhotoUUId: " + uploadInfo.E, null);
        String strG = uploadInfo.f410562p;
        boolean z18 = false;
        if (x8.K0(strG)) {
            byte[] bytes = ("" + SystemClock.elapsedRealtime()).getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            strG = rj.k.g(bytes);
            uploadInfo.f410562p = strG;
            z17 = true;
        } else {
            z17 = false;
        }
        if (x8.K0(uploadInfo.E)) {
            uploadInfo.E = livePhotoUUId;
            z17 = true;
        }
        if (z17) {
            try {
                snsMedia.m(uploadInfo.toByteArray());
                l4.mc().X3(snsMedia.c(), snsMedia);
            } catch (Exception e16) {
                m2.n("MicroMsg.SnsLivePhotoImgUpload", e16, "", new Object[0]);
            }
        }
        cy5 cy5Var2 = this.f206707o;
        if (cy5Var2 == null) {
            kotlin.jvm.internal.o.o("req");
            throw null;
        }
        cy5Var2.f396876g = this.f206709q;
        cy5Var2.f396874e = snsMedia.d();
        cy5 cy5Var3 = this.f206707o;
        if (cy5Var3 == null) {
            kotlin.jvm.internal.o.o("req");
            throw null;
        }
        cy5Var3.f396878i = strG;
        kotlin.jvm.internal.o.d(strG);
        this.f206713u = strG;
        m2.j("MicroMsg.SnsLivePhotoImgUpload", "filter style " + uploadInfo.f410553d, null);
        cy5 cy5Var4 = this.f206707o;
        if (cy5Var4 == null) {
            kotlin.jvm.internal.o.o("req");
            throw null;
        }
        cy5Var4.f396879m = uploadInfo.f410553d;
        m2.j("MicroMsg.SnsLivePhotoImgUpload", "syncWeibo " + uploadInfo.f410554e, null);
        cy5 cy5Var5 = this.f206707o;
        if (cy5Var5 == null) {
            kotlin.jvm.internal.o.o("req");
            throw null;
        }
        cy5Var5.f396881o = uploadInfo.f410561o + "";
        cy5 cy5Var6 = this.f206707o;
        if (cy5Var6 == null) {
            kotlin.jvm.internal.o.o("req");
            throw null;
        }
        cy5Var6.f396880n = uploadInfo.f410554e;
        m2.j("MicroMsg.SnsLivePhotoImgUpload", "request upload type " + snsMedia.g() + " md5: " + uploadInfo.f410569w + " appid " + uploadInfo.f410570x + " contenttype " + uploadInfo.f410571y, null);
        cy5 cy5Var7 = this.f206707o;
        if (cy5Var7 == null) {
            kotlin.jvm.internal.o.o("req");
            throw null;
        }
        cy5Var7.f396873d = snsMedia.g();
        wc6 wc6Var = new wc6();
        wc6Var.f413292d = uploadInfo.f410563q;
        wc6Var.f413293e = uploadInfo.f410564r;
        cy5 cy5Var8 = this.f206707o;
        if (cy5Var8 == null) {
            kotlin.jvm.internal.o.o("req");
            throw null;
        }
        cy5Var8.f396884r = wc6Var;
        if (!x8.K0(uploadInfo.f410569w)) {
            cy5 cy5Var9 = this.f206707o;
            if (cy5Var9 == null) {
                kotlin.jvm.internal.o.o("req");
                throw null;
            }
            cy5Var9.f396887u = uploadInfo.f410569w;
        }
        if (!x8.K0(uploadInfo.f410570x)) {
            cy5 cy5Var10 = this.f206707o;
            if (cy5Var10 == null) {
                kotlin.jvm.internal.o.o("req");
                throw null;
            }
            cy5Var10.f396885s = uploadInfo.f410570x;
        }
        cy5 cy5Var11 = this.f206707o;
        if (cy5Var11 == null) {
            kotlin.jvm.internal.o.o("req");
            throw null;
        }
        cy5Var11.f396888v = uploadInfo.f410571y;
        if (o1.f440454d) {
            cy5Var11.f396873d = 0;
        }
        this.f206714v = 20201;
        SnsMethodCalculate.markStartTimeMs("isUserCdn", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        if (!((wv.l) ((z) n0.c(z.class))).sa(32)) {
            m2.s("MicroMsg.SnsLivePhotoImgUpload", "cdn tra not use cdn", null);
            SnsMethodCalculate.markEndTimeMs("isUserCdn", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        } else if (o1.B == 2) {
            SnsMethodCalculate.markEndTimeMs("isUserCdn", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        } else {
            String ClientId = cy5Var11.f396878i;
            kotlin.jvm.internal.o.f(ClientId, "ClientId");
            this.f206713u = ClientId;
            if (x8.K0(ClientId)) {
                m2.s("MicroMsg.SnsLivePhotoImgUpload", "cdntra genClientId failed not use cdn", null);
                SnsMethodCalculate.markEndTimeMs("isUserCdn", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            } else {
                SnsMethodCalculate.markEndTimeMs("isUserCdn", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
                z18 = true;
            }
        }
        if (z18) {
            this.f206715w = true;
            SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        } else if (S()) {
            SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        } else {
            P();
            SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        }
        this.f206717y = new a(this);
    }

    public static final /* synthetic */ int K(e eVar) {
        SnsMethodCalculate.markStartTimeMs("access$getLocalId$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        int i16 = eVar.f206702g;
        SnsMethodCalculate.markEndTimeMs("access$getLocalId$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        return i16;
    }

    public static final /* synthetic */ String L(e eVar) {
        SnsMethodCalculate.markStartTimeMs("access$getPath$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        String str = eVar.f206710r;
        SnsMethodCalculate.markEndTimeMs("access$getPath$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        return str;
    }

    public static final /* synthetic */ g2 M(e eVar) {
        SnsMethodCalculate.markStartTimeMs("access$getSnsMedia$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        g2 g2Var = eVar.f206699d;
        SnsMethodCalculate.markEndTimeMs("access$getSnsMedia$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        return g2Var;
    }

    public static final /* synthetic */ t84 N(e eVar) {
        SnsMethodCalculate.markStartTimeMs("access$getUploadInfo$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        t84 t84Var = eVar.f206700e;
        SnsMethodCalculate.markEndTimeMs("access$getUploadInfo$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        return t84Var;
    }

    public static final /* synthetic */ String O(e eVar) {
        SnsMethodCalculate.markStartTimeMs("access$getUseCdnTransClientId$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        String str = eVar.f206713u;
        SnsMethodCalculate.markEndTimeMs("access$getUseCdnTransClientId$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        return str;
    }

    public final void P() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        this.f206704i.a("ImageOnError", new b(this));
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
    }

    public final void Q(int i16) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        this.f206704i.a("ImageOnErrorServer", new c(i16, this));
        SnsMethodCalculate.markEndTimeMs("onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
    }

    public final void R(String str, int i16, String str2, int i17, String str3, String str4) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onPostScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        this.f206704i.a("ImageOnPostScene", new d(str, str3, i16, str2, str4, this, i17));
        SnsMethodCalculate.markEndTimeMs("onPostScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
    }

    public final boolean S() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onPreDoScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        g2 g2Var = this.f206699d;
        int iF = g2Var.f() - g2Var.d();
        int i16 = this.f206705m;
        if (iF > i16) {
            iF = i16;
        }
        m2.j("MicroMsg.SnsLivePhotoImgUpload", "onPreDoScene >> dataLen: " + iF + " offset: " + g2Var.d(), null);
        int iD = g2Var.d();
        this.f206708p = iD;
        byte[] bArrO = w6.O(this.f206710r, iD, iF);
        if (bArrO != null) {
            if (!(bArrO.length == 0)) {
                nh5 nh5Var = new nh5();
                nh5Var.d(bArrO);
                cy5 cy5Var = this.f206707o;
                if (cy5Var == null) {
                    kotlin.jvm.internal.o.o("req");
                    throw null;
                }
                cy5Var.f396877h = nh5Var;
                if (cy5Var == null) {
                    kotlin.jvm.internal.o.o("req");
                    throw null;
                }
                cy5Var.f396874e = this.f206708p;
                SnsMethodCalculate.markEndTimeMs("onPreDoScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPreDoScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        return false;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        this.f206716x = u0Var;
        if (!this.f206715w) {
            int iDispatch = dispatch(sVar, this.f206706n, this);
            SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            return iDispatch;
        }
        cy5 cy5Var = this.f206707o;
        if (cy5Var == null) {
            kotlin.jvm.internal.o.o("req");
            throw null;
        }
        SnsMethodCalculate.markStartTimeMs("checkUseCdn", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        String ClientId = cy5Var.f396878i;
        kotlin.jvm.internal.o.f(ClientId, "ClientId");
        this.f206713u = ClientId;
        if (x8.K0(ClientId)) {
            m2.s("MicroMsg.SnsLivePhotoImgUpload", "cdntra genClientId failed not use cdn", null);
            SnsMethodCalculate.markEndTimeMs("checkUseCdn", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        } else {
            dm.l lVar = new dm.l();
            lVar.f214947d = "task_NetSceneSnsUpload_1";
            lVar.f214949f = this.f206717y;
            lVar.field_mediaId = this.f206713u;
            lVar.field_fullpath = this.f206710r;
            lVar.field_thumbpath = "";
            lVar.field_fileType = this.f206714v;
            lVar.field_talker = "";
            lVar.field_priority = 2;
            lVar.field_needStorage = true;
            lVar.field_isStreamMedia = false;
            boolean zW2 = h2.W2();
            boolean z16 = this.f206703h;
            if (zW2) {
                lVar.field_appType = z16 ? 114 : 113;
            } else {
                if (h2.i3()) {
                    lVar.field_appType = z16 ? 108 : 107;
                } else if (h2.J2()) {
                    lVar.field_appType = z16 ? 108 : 107;
                } else if (((wv.l) ((z) n0.c(z.class))).sa(64)) {
                    lVar.field_appType = z16 ? 104 : 103;
                } else {
                    lVar.field_appType = z16 ? 101 : 100;
                }
            }
            lVar.field_bzScene = 1;
            lVar.N = "live_photo_uuid:" + this.f206700e.E + "\r\nis_single_media:" + (z16 ? "0" : "1");
            StringBuilder sb6 = new StringBuilder("customHeader: ");
            sb6.append(lVar.N);
            m2.j("MicroMsg.SnsLivePhotoImgUpload", sb6.toString(), null);
            if (((wv.l) ((z) n0.c(z.class))).fa(lVar)) {
                SnsMethodCalculate.markEndTimeMs("checkUseCdn", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            } else {
                m2.e("MicroMsg.SnsLivePhotoImgUpload", "cdntra addSendTask failed. clientid:%s", this.f206713u);
                this.f206713u = "";
                SnsMethodCalculate.markEndTimeMs("checkUseCdn", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            }
        }
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        return 207;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        m2.j("MicroMsg.SnsLivePhotoImgUpload", "onGYNetEnd >> netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        kotlin.jvm.internal.o.e(v0Var, "null cannot be cast to non-null type com.tencent.mm.modelbase.CommReqResp");
        com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SnsUploadResponse");
        dy5 dy5Var = (dy5) fVar;
        int i19 = this.f206702g;
        if (i17 == 4) {
            Q(i18);
            o0.a(i19, i17, i18);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            return;
        }
        if (i17 != 0 || i18 != 0) {
            P();
            o0.a(i19, i17, i18);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            return;
        }
        int i26 = dy5Var.f397763d;
        if (i26 >= 0) {
            g2 g2Var = this.f206699d;
            if (i26 <= g2Var.f() || g2Var.f() <= 0) {
                if (dy5Var.f397763d < g2Var.d()) {
                    P();
                    SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
                    return;
                }
                m2.j("MicroMsg.SnsLivePhotoImgUpload", " bufferUrl: " + dy5Var.f397766g.f395942d + " bufferUrlType: " + dy5Var.f397766g.f395943e + "  id:" + dy5Var.f397769m + " thumb Count: " + dy5Var.f397767h + "  type " + dy5Var.f397770n + " startPos : " + dy5Var.f397763d, null);
                g2Var.j(dy5Var.f397763d);
                if (g2Var.i()) {
                    m2.j("MicroMsg.SnsLivePhotoImgUpload", "upload sns done pass: " + (System.currentTimeMillis() - this.f206712t), null);
                    LinkedList linkedList = dy5Var.f397768i;
                    if (linkedList.size() == 0 || linkedList.size() <= 0) {
                        String Url = dy5Var.f397766g.f395942d;
                        kotlin.jvm.internal.o.f(Url, "Url");
                        int i27 = dy5Var.f397766g.f395943e;
                        String str2 = dy5Var.f397769m + "";
                        cy5 cy5Var = this.f206707o;
                        if (cy5Var == null) {
                            kotlin.jvm.internal.o.o("req");
                            throw null;
                        }
                        R(Url, i27, "", 0, str2, cy5Var.f396887u);
                    } else {
                        String Url2 = dy5Var.f397766g.f395942d;
                        kotlin.jvm.internal.o.f(Url2, "Url");
                        int i28 = dy5Var.f397766g.f395943e;
                        String Url3 = ((bv5) linkedList.get(0)).f395942d;
                        kotlin.jvm.internal.o.f(Url3, "Url");
                        int i29 = ((bv5) linkedList.get(0)).f395943e;
                        String str3 = dy5Var.f397769m + "";
                        cy5 cy5Var2 = this.f206707o;
                        if (cy5Var2 == null) {
                            kotlin.jvm.internal.o.o("req");
                            throw null;
                        }
                        R(Url2, i28, Url3, i29, str3, cy5Var2.f396887u);
                    }
                    o0.a(i19, i17, i18);
                } else if (S() && doScene(dispatcher(), this.f206716x) < 0) {
                    o0.a(i19, 3, -1);
                }
                SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
                return;
            }
        }
        P();
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        SnsMethodCalculate.markStartTimeMs("securityLimitCount", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_image_http_upload_limit, 2500);
        SnsMethodCalculate.markEndTimeMs("securityLimitCount", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        return iSa;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("securityVerificationChecked", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        p1 p1Var = p1.EOk;
        SnsMethodCalculate.markEndTimeMs("securityVerificationChecked", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        return p1Var;
    }
}

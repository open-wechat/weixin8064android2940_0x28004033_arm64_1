package com.tencent.mm.modelimage;

import android.text.TextUtils;
import com.tencent.mm.modelmulti.BizScreenshotMsgInfo;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.modelscan.ScanCodeInfo;
import com.tencent.mm.network.v2;
import com.tencent.mm.plugin.appbrand.screenshot.AppBrandScreenshotInfo;
import com.tencent.mm.plugin.appbrand.service.o4;
import com.tencent.mm.plugin.appbrand.utils.j4;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import nt0.s9;
import nt0.u6;
import org.chromium.net.NetError;
import r53.i3;
import r53.q3;
import wq4.kh6;
import wq4.lh6;
import wq4.oh5;

/* loaded from: classes7.dex */
public class r1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, dv0.q1 {
    public int A;
    public q1 B;
    public final String C;
    public final String D;
    public final boolean E;
    public final int F;
    public final String G;
    public final int H;
    public final float I;

    /* renamed from: J */
    public final float f67048J;
    public String K;
    public final int L;
    public final String M;
    public boolean N;
    public final u6 P;
    public String Q;
    public final long R;
    public final ap4.f S;
    public final dm.j T;
    public boolean U;
    public WxaInfo V;
    public boolean W;
    public String X;
    public ScanCodeInfo Y;
    public SourceImgInfo Z;

    /* renamed from: d */
    public final String f67049d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.v0 f67050e;

    /* renamed from: f */
    public com.tencent.mm.modelbase.u0 f67051f;

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f67052g;

    /* renamed from: h */
    public final long f67053h;

    /* renamed from: i */
    public final long f67054i;

    /* renamed from: m */
    public final long f67055m;

    /* renamed from: n */
    public final String f67056n;

    /* renamed from: o */
    public String f67057o;

    /* renamed from: p */
    public String f67058p;

    /* renamed from: p0 */
    public BizScreenshotMsgInfo f67059p0;

    /* renamed from: q */
    public boolean f67060q;

    /* renamed from: r */
    public e0 f67061r;

    /* renamed from: s */
    public e0 f67062s;

    /* renamed from: t */
    public e0 f67063t;

    /* renamed from: u */
    public int f67064u;

    /* renamed from: v */
    public final int f67065v;

    /* renamed from: w */
    public final i8 f67066w;

    /* renamed from: x */
    public final com.tencent.mm.modelstat.t f67067x;

    /* renamed from: y */
    public String f67068y;

    /* renamed from: z */
    public long f67069z;

    public r1(int i16, String str, String str2, String str3, int i17, com.tencent.mm.modelbase.v0 v0Var, int i18, String str4, String str5) {
        this(i16, str, str2, str3, i17, v0Var, i18, str4, str5, false, -1);
    }

    public static void K(r1 r1Var, v55.w wVar, String str) {
        i8 i8Var;
        r1Var.getClass();
        String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(r1Var.f67066w, wVar, str, "", "");
        if (x8.K0(strBa) || (i8Var = r1Var.f67066w) == null) {
            return;
        }
        lx.b bVarIa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strBa, i8Var.getType(), null, null);
        com.tencent.mm.sdk.platformtools.m2.j(r1Var.f67049d, "imageCheckDup %s ret:%s hitCache:%s copyResult:%s replaceResult:%s", strBa, Integer.valueOf(bVarIa.f301238a), Boolean.valueOf(bVarIa.f301239b), Boolean.valueOf(bVarIa.f301240c), Long.valueOf(bVarIa.f301241d));
    }

    public static void L(r1 r1Var, e0 e0Var) {
        r1Var.getClass();
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_c2c_upload_delete_hevc, 1);
        Object[] objArr = {Integer.valueOf(iSa)};
        String str = r1Var.f67049d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "cleanHevc: config %s", objArr);
        if (iSa == 0) {
            return;
        }
        String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(r1Var.f67066w, v55.t.f378974a.d(e0Var.l()), e0Var.f66880e, "", "");
        String strBa2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(r1Var.f67066w, v55.w.f378983h, e0Var.f66881f, "", "");
        String strFa = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).fa(strBa);
        String strFa2 = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).fa(strBa2);
        if (w6.k(strBa) && w6.k(strFa)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "cleanHevc: delete big %s", w6.i(strFa, false));
            w6.h(strFa);
        }
        if (w6.k(strBa2) && w6.k(strFa2)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "cleanHevc: delete mid %s", w6.i(strFa2, false));
            w6.h(strFa2);
        }
    }

    public static String M(r1 r1Var, e0 e0Var) {
        r1Var.getClass();
        return String.format("ImgInfo localId [%s,%s,%s,%s]", Long.valueOf(e0Var.f66876a), Integer.valueOf(e0Var.f66878c), Integer.valueOf(e0Var.f66879d), Long.valueOf(e0Var.f66877b));
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean N(com.tencent.mm.modelimage.e0 r30, com.tencent.mm.modelimage.e0 r31, int r32) {
        /*
            Method dump skipped, instructions count: 961
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.r1.N(com.tencent.mm.modelimage.e0, com.tencent.mm.modelimage.e0, int):boolean");
    }

    public void O(int i16) {
        long j16 = this.f67055m;
        i8 i8Var = this.f67066w;
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f67049d, "createHDThumb but msg is null msgLocalId[%d], compressType[%d]", Long.valueOf(j16), Integer.valueOf(i16));
        } else if (!this.E) {
            c2.ya().e0(i8Var, i8Var.I0(), is4.a.g(a3.f181960a), true);
        } else {
            if (((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Ra(i8Var, null)) {
                return;
            }
            ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Ta(i8Var, c2.ya().x0(i8Var, this.F, i16, -1) ? 1 : 0);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(j16, i8Var, true);
        }
    }

    public final int P(int i16) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.e(this.f67049d, "do Scene error code : " + i16 + " hashcode : " + hashCode(), null);
        q1 q1Var = this.B;
        if (q1Var != null) {
            q1Var.a();
        }
        r0.c(this.f67053h, g73.b.b(i16));
        return -1;
    }

    public final e0 Q() {
        if (this.f67061r == null) {
            this.f67061r = c2.ya().i2(Long.valueOf(this.f67054i));
        }
        return this.f67061r;
    }

    public i8 R() {
        i8 i8Var = this.f67066w;
        if (i8Var == null) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e(this.f67049d, "msg is null. %s", new c4());
        }
        return i8Var;
    }

    public final e0 S() {
        if (this.f67063t == null) {
            this.f67063t = c2.ya().i2(Long.valueOf(this.f67053h));
        }
        return this.f67063t;
    }

    public final String T(e0 e0Var) {
        if (e0Var.f66886k != 1) {
            return ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(this.f67066w, v55.t.f378974a.d(e0Var.l()), e0Var.f66880e, "", "");
        }
        p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
        i8 i8Var = this.f67066w;
        v55.t tVar = v55.t.f378974a;
        return ((y40.b) t0Var).Ba(i8Var, e0Var.l() ? v55.w.f378987o : v55.w.f378986n, e0Var.f66885j, "", "");
    }

    public final e0 U() {
        if (this.f67062s == null) {
            this.f67062s = c2.ya().c2((int) Q().f66876a);
        }
        return this.f67062s;
    }

    public final boolean V(e0 e0Var, int i16, long j16, int i17, dm.g gVar, String str) throws Throwable {
        long j17;
        long j18;
        long j19;
        long j26;
        long j27;
        int i18;
        if (10007 != yy0.o1.f440467q || (i18 = yy0.o1.f440468r) == 0) {
            j17 = j16;
        } else {
            yy0.o1.f440468r = 0;
            j17 = i18;
        }
        long j28 = e0Var.f66876a;
        int i19 = e0Var.f66879d;
        if (this.f67050e != null) {
            x3.h(new p1(this, j28, i19, i16));
        }
        e0Var.z(i16);
        e0Var.x(j17);
        boolean zE = f0.e(e0Var);
        Long lValueOf = Long.valueOf(j17);
        Integer numValueOf = Integer.valueOf(yy0.o1.f440468r);
        long j29 = this.f67053h;
        Long lValueOf2 = Long.valueOf(j29);
        long j36 = this.f67054i;
        long j37 = j17;
        Object[] objArr = {lValueOf, numValueOf, lValueOf2, Long.valueOf(j36), Long.valueOf(e0Var.f66891p), Boolean.valueOf(zE)};
        String str2 = this.f67049d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "dkmsgid  set svrmsgid %d -> %d  oriImgLocalId %s imgLocalId %s, msg %s isUploadCompleted %s", objArr);
        if (j37 != 0 || com.tencent.mm.sdk.platformtools.m2.k()) {
            Object[] objArr2 = new Object[1];
            StringBuilder sb6 = new StringBuilder("img:");
            sb6.append(e0Var.f66876a);
            sb6.append(",offset:");
            sb6.append(e0Var.f66878c);
            sb6.append(",total:");
            sb6.append(e0Var.f66879d);
            sb6.append(",msgSvrId:");
            j18 = j37;
            sb6.append(e0Var.f66877b);
            sb6.append(",hdid:");
            j19 = j29;
            sb6.append(e0Var.f66894s);
            if (e0Var.j()) {
                j26 = j36;
                e0 e0VarI2 = c2.ya().i2(Long.valueOf(e0Var.f66894s));
                sb6.append("\nimghd:");
                sb6.append(e0VarI2.f66876a);
                sb6.append(",offset:");
                sb6.append(e0VarI2.f66878c);
                sb6.append(",total:");
                sb6.append(e0VarI2.f66879d);
                sb6.append(",msgSvrId:");
                sb6.append(e0VarI2.f66877b);
                sb6.append(",hdid:");
                sb6.append(e0VarI2.f66894s);
            } else {
                j26 = j36;
            }
            objArr2[0] = sb6.toString();
            com.tencent.mm.sdk.platformtools.m2.j(str2, "printImgInfo: %s", objArr2);
        } else {
            j19 = j29;
            j26 = j36;
            j18 = j37;
        }
        if (!zE) {
            j27 = j18;
        } else if (j19 != j26) {
            e0 e0VarI22 = c2.ya().i2(Long.valueOf(j19));
            j27 = j18;
            e0VarI22.x(j27);
            e0VarI22.D(e0Var.f66879d);
            e0VarI22.z(e0Var.f66879d);
            c2.ya().a7(Long.valueOf(j19), e0VarI22);
        } else {
            j27 = j18;
            e0 e0VarI23 = c2.ya().i2(Long.valueOf(e0Var.f66876a));
            e0VarI23.x(j27);
            e0VarI23.D(e0Var.f66879d);
            e0VarI23.z(e0Var.f66879d);
            c2.ya().a7(Long.valueOf(e0VarI23.f66876a), e0VarI23);
        }
        if (!f0.e(e0Var) || gVar == null || gVar.field_retCode != 0) {
            return true;
        }
        i8 i8Var = this.f67066w;
        i8Var.C1(2);
        i8Var.v1(j27);
        i8Var.r3(str);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().sb(this.f67055m, i8Var);
        ((com.tencent.mm.insane_statistic.a) ((j50.u) bv4.n0.c(j50.u.class))).aa(i8Var);
        com.tencent.mm.modelstat.t tVar = this.f67067x;
        if (tVar != null) {
            tVar.b(false, 0L);
        }
        String strU = this.Q;
        if (x8.K0(strU)) {
            strU = s9.u(str);
        }
        d30.i0 i0Var = (d30.i0) bv4.n0.c(d30.i0.class);
        long j38 = this.f67054i;
        i8 i8Var2 = this.f67066w;
        com.tencent.mm.modelbase.o oVar = this.f67052g;
        int i26 = this.L;
        boolean z16 = this.U;
        ((com.tencent.mm.insane_statistic.k) i0Var).getClass();
        com.tencent.mm.insane_statistic.l.a(new com.tencent.mm.insane_statistic.l(j38, i8Var2, oVar, z16, i26, strU), gVar);
        q1 q1Var = this.B;
        if (q1Var != null) {
            q1Var.a();
        }
        this.f67051f.onSceneEnd(0, 0, "", this);
        r0.a(j19);
        return false;
    }

    public final void W(String screenshotPath, long j16) {
        Object[] objArr = {screenshotPath, Long.valueOf(j16)};
        String str = this.f67049d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "updateAppBrandScreenshotInfoOnSave, imgPath: %s, imgLocalId: %d", objArr);
        if (TextUtils.isEmpty(screenshotPath)) {
            return;
        }
        ((com.tencent.mm.plugin.appbrand.screenshot.j) ((o4) bv4.n0.c(o4.class))).getClass();
        com.tencent.mm.plugin.appbrand.screenshot.p pVar = com.tencent.mm.plugin.appbrand.screenshot.q.f83405e;
        if (screenshotPath != null && wk5.n0.y(screenshotPath, "Screenshots", false)) {
            String strT = T(c2.ya().i2(Long.valueOf(j16)));
            if (strT == null) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "updateAppBrandScreenshotInfoOnSave, savedImgPath is null", null);
                return;
            }
            kotlin.jvm.internal.o.g(screenshotPath, "screenshotPath");
            com.tencent.mm.plugin.appbrand.screenshot.q qVarA = pVar.a();
            if (qVarA == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandScreenshotInfoStorage", "updateOnScreenshotSave, storage is null", null);
                return;
            }
            ht4.i0 db6 = qVarA.f83407d;
            kotlin.jvm.internal.o.g(db6, "db");
            j4 j4Var = new j4(db6, db6.b(Thread.currentThread().getId()), null);
            try {
                AppBrandScreenshotInfo appBrandScreenshotInfoX0 = qVarA.x0(screenshotPath);
                if (appBrandScreenshotInfoX0 == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandScreenshotInfoStorage", "updateOnScreenshotSave, query for " + screenshotPath + " fail", null);
                } else {
                    appBrandScreenshotInfoX0.field_savedImgPath = strT;
                    boolean zUpdate = qVarA.update(appBrandScreenshotInfoX0, new String[0]);
                    StringBuilder sb6 = new StringBuilder("updateOnScreenshotSave, update for ");
                    sb6.append(screenshotPath);
                    sb6.append(" to ");
                    sb6.append(strT);
                    sb6.append(' ');
                    sb6.append(zUpdate ? oa.b.SUCCESS : "fail");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandScreenshotInfoStorage", sb6.toString(), null);
                }
                bi5.a.a(j4Var, null);
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    bi5.a.a(j4Var, th6);
                    throw th7;
                }
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() throws Throwable {
        super.cancel();
        P(-10);
    }

    /* JADX WARN: Removed duplicated region for block: B:380:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0678  */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r38, com.tencent.mm.modelbase.u0 r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2029
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.r1.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getDispatchInterceptRet(com.tencent.mm.network.s sVar, com.tencent.mm.network.v0 v0Var, com.tencent.mm.network.l0 l0Var) {
        return dv0.d1.a(new g73.a(this.f67055m, this.f67056n), this) ? NetError.ERR_SSL_BAD_RECORD_MAC_ALERT : super.getDispatchInterceptRet(sVar, v0Var, l0Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 110;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws Throwable {
        String str2 = "cdntra onGYNetEnd errtype:" + i17 + " errcode:" + i18 + " useCdnTransClientId:" + this.f67068y;
        String str3 = this.f67049d;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).aa();
        lh6 lh6Var = (lh6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (lh6Var != null && (i17 == 4 || (i17 == 0 && i18 == 0))) {
            ((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).ga(lh6Var.f404076s);
        }
        if (i17 == 3 && i18 == -1 && !x8.K0(this.f67068y)) {
            com.tencent.mm.sdk.platformtools.m2.s(str3, "cdntra using cdn trans,  wait cdn service callback! clientid:%s", this.f67068y);
            return;
        }
        long j16 = this.f67053h;
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e(str3, "onGYNetEnd failed errtype:" + i17 + " errcode:" + i18, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 198L, 1L, false);
            r0.c(j16, g73.b.c(i17, i18, str));
            r0.a(j16);
            this.f67051f.onSceneEnd(i17, i18, str, this);
            q1 q1Var = this.B;
            if (q1Var != null) {
                q1Var.a();
                return;
            }
            return;
        }
        int i19 = lh6Var.f404070m;
        this.f67064u = i19;
        if (i19 > 16384) {
            this.f67064u = 16384;
        }
        e0 e0VarQ = Q();
        int i26 = e0VarQ.f66879d;
        int i27 = e0VarQ.f66878c;
        int i28 = lh6Var.f404069i;
        if (i28 < 0 || (i28 > i26 && i26 > 0)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 197L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.e(str3, "onGYNetEnd invalid server return value : startPos = " + lh6Var.f404069i + " img totalLen = " + e0VarQ.f66879d, null);
            r0.c(j16, g73.b.c(i17, i18, str));
            r0.a(j16);
            this.f67051f.onSceneEnd(4, -2, "", this);
            q1 q1Var2 = this.B;
            if (q1Var2 != null) {
                q1Var2.a();
                return;
            }
            return;
        }
        if (i28 >= i27 && (!f0.e(e0VarQ) || this.f67064u > 0)) {
            String str4 = lh6Var.f404075r;
            i8 i8Var = this.f67066w;
            s9.O(i8Var, str4, false);
            if (!V(e0VarQ, lh6Var.f404069i, lh6Var.f404072o, lh6Var.f404071n, null, i8Var.G) || doScene(dispatcher(), this.f67051f) >= 0) {
                return;
            }
            r0.a(j16);
            this.f67051f.onSceneEnd(3, -1, "", this);
            q1 q1Var3 = this.B;
            if (q1Var3 != null) {
                q1Var3.a();
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(str3, "onGYNetEnd invalid data startPos = " + lh6Var.f404069i + " totalLen = " + e0VarQ.f66879d + " off:" + e0VarQ.f66878c, null);
        r0.c(j16, g73.b.c(i17, i18, str));
        r0.a(j16);
        this.f67051f.onSceneEnd(4, -1, "", this);
        q1 q1Var4 = this.B;
        if (q1Var4 != null) {
            q1Var4.a();
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return this.f67065v == 0 ? 100 : 1350;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    public r1(int i16, String str, String str2, String str3, int i17, com.tencent.mm.modelbase.v0 v0Var, int i18, String str4, String str5, boolean z16, int i19) {
        this(i16, str, str2, str3, i17, v0Var, i18, str4, str5, z16, i19, true, 0, -1000.0f, -1000.0f, "", new u6(), null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(41:132|134|(1:136)(1:137)|138|(40:253|140|255|141|(1:143)|150|(1:159)(3:154|(1:156)(1:157)|158)|160|(2:165|(1:167))(1:164)|168|261|169|170|259|171|180|257|181|187|(6:189|(1:191)|192|(1:194)(1:195)|(1:197)(1:198)|199)|200|(2:202|(2:206|207))|208|(1:210)(1:211)|212|(1:214)(1:215)|216|(2:218|(1:222))|223|(1:225)(1:226)|227|(1:231)|232|(1:234)|235|(3:237|(1:240)|241)|242|(1:244)|245|(2:247|248)(1:263))(1:(1:148))|149|150|(2:152|159)(0)|160|(3:162|165|(0))(0)|168|261|169|170|259|171|180|257|181|187|(0)|200|(0)|208|(0)(0)|212|(0)(0)|216|(0)|223|(0)(0)|227|(2:229|231)|232|(0)|235|(0)|242|(0)|245|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x01f9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x01fb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x01fc, code lost:
    
        r49 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x01fe, code lost:
    
        ql3.f.INSTANCE.idkeyStat(111, 182, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0215, code lost:
    
        if (r0.toString().contains(r27) != false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0217, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e(r39.f67049d, "fallback to insert", null);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Hb();
        r27 = r27;
        r39.f67055m = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ma(r39.f67066w, true);
        r39.f67056n = r39.f67066w.V0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0282, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0283, code lost:
    
        ql3.f.INSTANCE.idkeyStat(111, 182, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x029a, code lost:
    
        if (r0.toString().contains(r27) != false) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x029c, code lost:
    
        com.tencent.mm.modelimage.c2.ya().c7();
        com.tencent.mm.sdk.platformtools.m2.e(r39.f67049d, "fallback to insert", null);
        r39.f67053h = com.tencent.mm.modelimage.c2.ya().G4(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0558, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0559, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:263:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public r1(int r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, int r44, com.tencent.mm.modelbase.v0 r45, int r46, java.lang.String r47, java.lang.String r48, boolean r49, int r50, boolean r51, int r52, float r53, float r54, java.lang.String r55, nt0.u6 r56, java.lang.String r57) {
        /*
            Method dump skipped, instructions count: 1370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.r1.<init>(int, java.lang.String, java.lang.String, java.lang.String, int, com.tencent.mm.modelbase.v0, int, java.lang.String, java.lang.String, boolean, int, boolean, int, float, float, java.lang.String, nt0.u6, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public r1(long r35, int r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, int r41, com.tencent.mm.modelbase.v0 r42, int r43, java.lang.String r44, java.lang.String r45, boolean r46, int r47, boolean r48) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.r1.<init>(long, int, java.lang.String, java.lang.String, java.lang.String, int, com.tencent.mm.modelbase.v0, int, java.lang.String, java.lang.String, boolean, int, boolean):void");
    }

    public r1(long j16, int i16) throws Throwable {
        this.f67049d = "MicroMsg.NetSceneUploadMsgImg";
        this.f67057o = "";
        this.f67058p = "";
        this.f67060q = true;
        this.f67064u = 16384;
        this.f67065v = 0;
        this.f67066w = null;
        this.f67067x = null;
        this.f67068y = "";
        this.f67069z = 0L;
        this.A = 0;
        this.B = new q1(this, null);
        this.N = false;
        this.R = 0L;
        this.S = new j1(this);
        this.T = new n1(this);
        this.U = false;
        this.V = null;
        this.W = false;
        this.X = "";
        this.Y = null;
        this.Z = null;
        this.f67059p0 = null;
        Long lValueOf = Long.valueOf(j16);
        Integer numValueOf = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadMsgImg", "dkupimg init id:%d cmptype:%d  [%s]", lValueOf, numValueOf, new c4());
        this.f67053h = j16;
        this.f67054i = j16;
        this.f67065v = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new kh6();
        lVar.f66575b = new lh6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadmsgimg";
        lVar.f66577d = 110;
        lVar.f66578e = 9;
        lVar.f66579f = 1000000009;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67052g = oVarA;
        this.f67050e = null;
        if (!r0.d(j16)) {
            this.f67053h = -1L;
            return;
        }
        e0 e0VarI2 = c2.ya().i2(Long.valueOf(j16));
        this.f67055m = e0VarI2.f66891p;
        this.f67056n = e0VarI2.f66889n;
        if (i16 == 1) {
            long j17 = e0VarI2.f66894s;
            this.f67054i = j17;
            e0VarI2 = c2.ya().i2(Long.valueOf(j17));
        }
        e0 e0VarC2 = c2.ya().c2(e0VarI2.f66876a);
        if (e0VarC2 != null) {
            this.f67055m = e0VarC2.f66891p;
            this.f67056n = e0VarC2.f66889n;
        }
        i8 i8VarCh = sn0.g0.ch(e0VarI2.f66889n, this.f67055m);
        this.f67066w = i8VarCh;
        if (i8VarCh != null) {
            long msgId = i8VarCh.getMsgId();
            long j18 = this.f67055m;
            if (msgId != j18) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadMsgImg", "init get msg by id failed:%d", Long.valueOf(j18));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 206L, 1L, false);
                this.f67066w = null;
                return;
            }
        }
        if (i8VarCh != null) {
            kh6 kh6Var = (kh6) oVarA.f66620a.f66594a;
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = nt0.w1.s();
            oh5Var.f406578e = true;
            kh6Var.f403134e = oh5Var;
            oh5 oh5Var2 = new oh5();
            oh5Var2.f406577d = i8VarCh.V0();
            oh5Var2.f406578e = true;
            kh6Var.f403135f = oh5Var2;
            kh6Var.f403137h = e0VarI2.f66878c;
            kh6Var.f403136g = e0VarI2.f66879d;
            kh6Var.f403141n = i8VarCh.getType();
            kh6Var.f403143p = i16;
            kh6Var.f403146q = v2.a(a3.f181960a) ? 1 : 2;
            kh6Var.f403148r = e0VarI2.f66895t;
            kh6Var.H = e0VarI2.f66884i;
            on4.a aVarPa = ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Pa(i8VarCh);
            kh6Var.B = aVarPa.r();
            kh6Var.C = aVarPa.u();
            kh6Var.W = e0VarI2.f66887l;
            a aVarC = a.c(i8VarCh.j());
            if (aVarC != null && !x8.K0(aVarC.f66809a)) {
                this.L = e0VarI2.f66895t;
                kh6Var.f403132J = aVarC.f66809a;
                kh6Var.M = aVarC.f66810b;
                kh6Var.K = aVarC.f66811c;
                kh6Var.L = aVarC.f66812d;
                kh6Var.R = aVarC.f66814f;
                kh6Var.S = aVarC.f66813e;
                this.C = i8VarCh.j();
            }
            if (((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).fa(i8VarCh.V0())) {
                kh6Var.N = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().X(i8VarCh.V0());
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadMsgImg", "LINE425 thumb.width:%d,thumb.height:%d", Integer.valueOf(kh6Var.B), Integer.valueOf(kh6Var.C));
            if (e0VarI2.f66878c == 0) {
                this.f67067x = new com.tencent.mm.modelstat.t(110, true, e0VarI2.f66879d);
            }
        }
    }

    public r1(long j16, int i16, com.tencent.mm.modelbase.v0 v0Var) {
        this.f67049d = "MicroMsg.NetSceneUploadMsgImg";
        this.f67057o = "";
        this.f67058p = "";
        this.f67060q = true;
        this.f67064u = 16384;
        this.f67065v = 0;
        this.f67066w = null;
        this.f67067x = null;
        this.f67068y = "";
        this.f67069z = 0L;
        this.A = 0;
        this.B = new q1(this, null);
        this.N = false;
        this.R = 0L;
        this.S = new j1(this);
        this.T = new n1(this);
        this.U = false;
        this.V = null;
        this.W = false;
        this.X = "";
        this.Y = null;
        this.Z = null;
        this.f67059p0 = null;
        Long lValueOf = Long.valueOf(j16);
        Integer numValueOf = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadMsgImg", "dkupimg init id:%d cmptype:%d pro:%s  [%s]", lValueOf, numValueOf, v0Var, new c4());
        this.f67053h = j16;
        this.f67054i = j16;
        this.f67065v = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new kh6();
        lVar.f66575b = new lh6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadmsgimg";
        lVar.f66577d = 110;
        lVar.f66578e = 9;
        lVar.f66579f = 1000000009;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67052g = oVarA;
        this.f67050e = v0Var;
        if (!r0.d(j16)) {
            this.f67053h = -1L;
            return;
        }
        e0 e0VarI2 = c2.ya().i2(Long.valueOf(j16));
        long j17 = e0VarI2.f66891p;
        this.f67055m = j17;
        this.f67056n = e0VarI2.f66889n;
        e0VarI2.B(0);
        e0VarI2.x(0L);
        e0VarI2.z(0);
        c2.ya().a7(Long.valueOf(j16), e0VarI2);
        if (i16 == 1) {
            long j18 = e0VarI2.f66894s;
            this.f67054i = j18;
            e0VarI2 = c2.ya().i2(Long.valueOf(j18));
        }
        i8 i8VarCh = sn0.g0.ch(e0VarI2.f66889n, j17);
        this.f67066w = i8VarCh;
        if (i8VarCh != null) {
            i8VarCh.C1(1);
            String str = e0VarI2.f66882g;
            if (!sn0.g0.U0.f()) {
                if (str != null && str.startsWith("THUMBNAIL_DIRPATH://")) {
                    i8VarCh.m1(str);
                } else {
                    i8VarCh.m1("THUMBNAIL://" + e0VarI2.f66876a);
                }
            }
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().sb(j17, i8VarCh);
            kh6 kh6Var = (kh6) oVarA.f66620a.f66594a;
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = nt0.w1.s();
            oh5Var.f406578e = true;
            kh6Var.f403134e = oh5Var;
            oh5 oh5Var2 = new oh5();
            oh5Var2.f406577d = i8VarCh.V0();
            oh5Var2.f406578e = true;
            kh6Var.f403135f = oh5Var2;
            kh6Var.f403137h = e0VarI2.f66878c;
            kh6Var.f403136g = e0VarI2.f66879d;
            kh6Var.f403141n = i8VarCh.getType();
            kh6Var.f403143p = i16;
            kh6Var.f403146q = v2.a(a3.f181960a) ? 1 : 2;
            kh6Var.f403148r = e0VarI2.f66895t;
            kh6Var.H = e0VarI2.f66884i;
            on4.a aVarPa = ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Pa(i8VarCh);
            kh6Var.B = aVarPa.r();
            kh6Var.C = aVarPa.u();
            kh6Var.W = e0VarI2.f66887l;
            if (((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).fa(i8VarCh.V0())) {
                kh6Var.N = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().X(i8VarCh.V0());
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadMsgImg", "LINE492 thumb.width:%d,thumb.height:%d", Integer.valueOf(kh6Var.B), Integer.valueOf(kh6Var.C));
            if (e0VarI2.f66878c == 0) {
                this.f67067x = new com.tencent.mm.modelstat.t(110, true, e0VarI2.f66879d);
            }
        }
    }
}

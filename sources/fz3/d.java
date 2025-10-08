package fz3;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.config.RCSnsFlexibleVideo;
import com.tencent.mm.plugin.sns.config.RCSnsImagePublishUseMultiPicWidget;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.nk;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.w1;
import oh5.g;
import oh5.h;
import rg0.j1;
import v55.c1;
import wq4.kx5;
import wq4.nh5;
import wq4.q84;
import xw3.n;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a */
    public static final d f234378a;

    /* renamed from: b */
    public static String f234379b;

    /* renamed from: c */
    public static boolean f234380c;

    /* renamed from: d */
    public static final boolean f234381d;

    /* renamed from: e */
    public static final boolean f234382e;

    /* renamed from: f */
    public static final boolean f234383f;

    /* renamed from: g */
    public static boolean f234384g;

    /* renamed from: h */
    public static boolean f234385h;

    /* renamed from: i */
    public static boolean f234386i;

    /* renamed from: j */
    public static final g f234387j;

    /* renamed from: k */
    public static final g f234388k;

    /* renamed from: l */
    public static Integer f234389l;

    /* renamed from: m */
    public static Boolean f234390m;

    /* renamed from: n */
    public static kx5 f234391n;

    static {
        d dVar = new d();
        f234378a = dVar;
        f234379b = w1.s();
        f234380c = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_redownload_fix, false);
        f234381d = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_biz_tail, true);
        f234382e = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_use_avatar_crop, false);
        f234383f = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_comment_is_support_ime_emoji, true);
        f234387j = h.a(b.f234376d);
        f234388k = h.a(c.f234377d);
        try {
            dVar.w();
            dVar.e();
        } catch (Exception e16) {
            m2.n("MicroMsg.Improve.SnsConfig", e16, "init sns config error:", new Object[0]);
        }
        f234389l = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d(fz3.d r4, boolean r5, int r6, java.lang.Object r7) {
        /*
            java.lang.String r7 = "enableHDRPlay$default"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r0)
            r1 = 1
            r6 = r6 & r1
            if (r6 == 0) goto Lc
            r5 = r1
        Lc:
            r4.getClass()
            java.lang.String r6 = "enableHDRPlay"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r0)
            if (r5 == 0) goto L31
            java.lang.String r5 = "getCheckHlgSupport"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r0)
            oh5.g r2 = fz3.d.f234387j
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r0)
            if (r2 == 0) goto L31
            boolean r5 = fz3.d.f234386i
            goto L33
        L31:
            boolean r5 = fz3.d.f234385h
        L33:
            java.lang.String r2 = "getSupportHdr"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r0)
            oh5.g r3 = fz3.d.f234388k
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r0)
            if (r3 == 0) goto L54
            if (r5 == 0) goto L54
            boolean r4 = r4.b()
            if (r4 == 0) goto L54
            goto L55
        L54:
            r1 = 0
        L55:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r0)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: fz3.d.d(fz3.d, boolean, int, java.lang.Object):boolean");
    }

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("enableBizCardStyle", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_biz_card_style, true);
        SnsMethodCalculate.markEndTimeMs("enableBizCardStyle", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return zNa;
    }

    public final boolean b() {
        SnsMethodCalculate.markStartTimeMs("enableFlexibleVideo", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        SnsMethodCalculate.markStartTimeMs("enableFlexibleVideoViewConfig", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        RCSnsFlexibleVideo rCSnsFlexibleVideo = new RCSnsFlexibleVideo();
        int iG = c1.f378898a.g(rCSnsFlexibleVideo);
        boolean z16 = false;
        int iTa = iG != 2 ? iG != 3 ? ((oy1.e) ((e0) n0.c(e0.class))).Ta(rCSnsFlexibleVideo) : 0 : 1;
        Integer num = f234389l;
        if (num == null || iTa != num.intValue()) {
            f234389l = Integer.valueOf(iTa);
            m2.j("MicroMsg.Improve.SnsConfig", "checkConfigEnableFlexibleVideoView:" + iTa, null);
        }
        SnsMethodCalculate.markEndTimeMs("enableFlexibleVideoViewConfig", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        if (iTa == 1) {
            z16 = f234384g;
        } else if (iTa == 2 ? !(!f234384g || !f234386i) : !(iTa != 3 || !f234384g || !f234386i || !f234385h)) {
            z16 = true;
        }
        if (!o.b(f234390m, Boolean.valueOf(z16))) {
            f234390m = Boolean.valueOf(z16);
            m2.j("MicroMsg.Improve.SnsConfig", "enableFlexibleVideo:" + z16, null);
        }
        SnsMethodCalculate.markEndTimeMs("enableFlexibleVideo", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return z16;
    }

    public final boolean c(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("enableFlexibleWithHdrCheck", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        o.g(timeLineObject, "timeLineObject");
        List listA = dx3.f.a(timeLineObject);
        boolean z16 = false;
        if (b() && d(this, false, 1, null) && (!listA.isEmpty())) {
            n nVar = n.f428006a;
            q84 media = (q84) ph5.n0.V(listA);
            SnsMethodCalculate.markStartTimeMs("isHDRMedia", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
            o.g(media, "media");
            boolean z17 = nVar.b(media) >= 4;
            SnsMethodCalculate.markEndTimeMs("isHDRMedia", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
            if (z17) {
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("enableFlexibleWithHdrCheck", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return z16;
    }

    public final boolean e() {
        SnsMethodCalculate.markStartTimeMs("enableOpenGLExtSupport", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        boolean z16 = false;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (o.b(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            m2.e("MicroMsg.Improve.SnsConfig", "eglGetDisplay EGL_NO_DISPLAY", null);
            SnsMethodCalculate.markEndTimeMs("enableOpenGLExtSupport", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            return false;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            m2.e("MicroMsg.Improve.SnsConfig", "eglInitialize failed", null);
            SnsMethodCalculate.markEndTimeMs("enableOpenGLExtSupport", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            return false;
        }
        String strEglQueryString = EGL14.eglQueryString(eGLDisplayEglGetDisplay, 12373);
        o.d(strEglQueryString);
        f234385h = wk5.n0.y(strEglQueryString, "EGL_EXT_gl_colorspace_bt2020_pq", false);
        f234386i = wk5.n0.y(strEglQueryString, "EGL_EXT_gl_colorspace_bt2020_hlg", false);
        m2.j("MicroMsg.Improve.SnsConfig", "supportPQExt:" + f234385h + " supportHlgExt:" + f234386i, null);
        int[] iArr2 = new int[1];
        if (!EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12344}, 0, null, 0, 0, iArr2, 0)) {
            m2.e("MicroMsg.Improve.SnsConfig", "eglChooseConfig error", null);
            SnsMethodCalculate.markEndTimeMs("enableOpenGLExtSupport", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            return false;
        }
        m2.j("MicroMsg.Improve.SnsConfig", "eglChooseConfig result:" + iArr2[0], null);
        if (!EGL14.eglTerminate(eGLDisplayEglGetDisplay)) {
            m2.e("MicroMsg.Improve.SnsConfig", "eglTerminate error", null);
        }
        f234384g = iArr2[0] > 0;
        m2.j("MicroMsg.Improve.SnsConfig", "supportColor10Bit:" + f234384g, null);
        if (f234385h && f234386i && f234384g) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("enableOpenGLExtSupport", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return z16;
    }

    public final boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableSnsImageUrlExpAppend", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        boolean z16 = false;
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_image_url_exp_append, false);
        kx5 kx5VarL = l();
        int i16 = kx5VarL != null ? kx5VarL.f403570u : 0;
        if (zNa && i16 == 0) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("enableSnsImageUrlExpAppend", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return z16;
    }

    public final boolean g() {
        SnsMethodCalculate.markStartTimeMs("enableSnsMultiSpecUpload", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        boolean z16 = false;
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_image_publish_definition_enable, false);
        kx5 kx5VarL = l();
        int i16 = kx5VarL != null ? kx5VarL.f403570u : 0;
        m2.j("MicroMsg.Improve.SnsConfig", "enableSnsMultiSpecUpload:" + zNa, null);
        if (zNa && i16 == 0) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("enableSnsMultiSpecUpload", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return z16;
    }

    public final boolean h() {
        SnsMethodCalculate.markStartTimeMs("getEnableReDownload", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        boolean z16 = f234380c;
        SnsMethodCalculate.markEndTimeMs("getEnableReDownload", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return z16;
    }

    public final boolean i() {
        SnsMethodCalculate.markStartTimeMs("getEnableSnsAvatarCrop", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        SnsMethodCalculate.markEndTimeMs("getEnableSnsAvatarCrop", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return f234382e;
    }

    public final int j(Context context) {
        SnsMethodCalculate.markStartTimeMs("getRVOffsetAbs", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        o.g(context, "context");
        int iAbs = Math.abs(is4.a.f(context, R.dimen.aax));
        SnsMethodCalculate.markStartTimeMs("getActionBottomPoistion", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        int iH = is4.a.h(context, R.dimen.ay) + nk.h(context);
        SnsMethodCalculate.markEndTimeMs("getActionBottomPoistion", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        int i16 = iH + iAbs;
        SnsMethodCalculate.markEndTimeMs("getRVOffsetAbs", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return i16;
    }

    public final String k() {
        SnsMethodCalculate.markStartTimeMs("getSelfUserName", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        String str = f234379b;
        SnsMethodCalculate.markEndTimeMs("getSelfUserName", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return str;
    }

    public final kx5 l() {
        SnsMethodCalculate.markStartTimeMs("getServerConfig", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        if (f234391n == null) {
            byte[] bArrJ = r4.E("sns_config", j1.b().h(), 1).j("SnsServerConfig");
            if (bArrJ == null) {
                SnsMethodCalculate.markEndTimeMs("getServerConfig", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
                return null;
            }
            kx5 kx5Var = new kx5();
            kx5Var.parseFrom(bArrJ);
            f234391n = kx5Var;
        }
        kx5 kx5Var2 = f234391n;
        SnsMethodCalculate.markEndTimeMs("getServerConfig", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return kx5Var2;
    }

    public final int m() {
        SnsMethodCalculate.markStartTimeMs("getSnsCommentFoldThreshold", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_comment_fold_line_threshold_t4_1, 5);
        m2.j("MicroMsg.Improve.SnsConfig", "getSnsCommentFoldThreshold xConfig >> " + iSa, null);
        SnsMethodCalculate.markEndTimeMs("getSnsCommentFoldThreshold", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return iSa;
    }

    public final int n() {
        SnsMethodCalculate.markStartTimeMs("getSnsImageLoadImageType", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        kx5 kx5VarL = l();
        if ((kx5VarL != null ? kx5VarL.f403570u : 0) == 1) {
            m2.j("MicroMsg.Improve.SnsConfig", "getSnsImageLoadImageType hardcode big by server", null);
            SnsMethodCalculate.markEndTimeMs("getSnsImageLoadImageType", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            return 0;
        }
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_image_load_type, 0);
        m2.j("MicroMsg.Improve.SnsConfig", "getSnsImageLoadImageType:" + iSa, null);
        SnsMethodCalculate.markEndTimeMs("getSnsImageLoadImageType", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return iSa;
    }

    public final nh5 o() {
        SnsMethodCalculate.markStartTimeMs("getWsBuffer", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        byte[] bArrJ = r4.E("sns_config", j1.b().h(), 1).j("KVWsBufferKey");
        nh5 nh5Var = new nh5();
        if (bArrJ != null) {
            if (true ^ (bArrJ.length == 0)) {
                try {
                    nh5Var.b(bArrJ);
                } catch (Exception e16) {
                    m2.n("MicroMsg.Improve.SnsConfig", e16, "getWsBuffer parse error", new Object[0]);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("getWsBuffer", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return nh5Var;
    }

    public final int p() {
        SnsMethodCalculate.markStartTimeMs("getWsVersion", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        if (r4.E("sns_config", j1.b().h(), 1).n("KVWsVersionKey", 2) == 3) {
            SnsMethodCalculate.markEndTimeMs("getWsVersion", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            return 3;
        }
        SnsMethodCalculate.markEndTimeMs("getWsVersion", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return 2;
    }

    public final boolean q(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("is5minVideoOpen", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        if (j1.u().d().r(y2.USERINFO_SNS_PUBLISH_VIDEO_DURATION_INT_SYNC, 0) == 1) {
            m2.j("MicroMsg.Improve.SnsConfig", "is5minVideoOpen true with local config", null);
            SnsMethodCalculate.markEndTimeMs("is5minVideoOpen", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            return true;
        }
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("is5minVideoOpen", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            return false;
        }
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_5min_video_enable, false);
        m2.j("MicroMsg.Improve.SnsConfig", "is5minVideoOpen:" + zNa, null);
        SnsMethodCalculate.markEndTimeMs("is5minVideoOpen", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return zNa;
    }

    public final boolean r() {
        SnsMethodCalculate.markStartTimeMs("isEnableExpandableVideoSeekBar", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        boolean z16 = false;
        int iR = j1.u().d().r(y2.USERINFO_SNS_VIDEO_PLAYER_OPT_INT_SYNC, 0);
        if (iR == 1) {
            z16 = true;
        } else if (iR != 2) {
            boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_use_expandable_video_seek_bar, false);
            SnsMethodCalculate.markEndTimeMs("isEnableExpandableVideoSeekBar", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            return zNa;
        }
        SnsMethodCalculate.markEndTimeMs("isEnableExpandableVideoSeekBar", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return z16;
    }

    public final boolean s() {
        SnsMethodCalculate.markStartTimeMs("isSnsPostPicWithAigcData", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_pic_post_with_aigc_data, true);
        SnsMethodCalculate.markEndTimeMs("isSnsPostPicWithAigcData", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return zNa;
    }

    public final boolean t() {
        SnsMethodCalculate.markStartTimeMs("isSnsPublishUseMultiPicWidget", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        boolean z16 = true;
        if (!e.f234392a.a() && qy1.d.g().c(new RCSnsImagePublishUseMultiPicWidget()) != 1) {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("isSnsPublishUseMultiPicWidget", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return z16;
    }

    public final boolean u() {
        SnsMethodCalculate.markStartTimeMs("isSnsTimelineShareToBizBtnEnable", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_timeline_share_to_biz_btn_enable, false);
        SnsMethodCalculate.markEndTimeMs("isSnsTimelineShareToBizBtnEnable", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return zNa;
    }

    public final boolean v() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("isWsVersion3Open", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        int iR = j1.u().d().r(y2.USERINFO_SNS_WS_VERSION_INT_SYNC, -1);
        if (iR > 0) {
            z16 = iR == 3;
            SnsMethodCalculate.markEndTimeMs("isWsVersion3Open", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            return z16;
        }
        p();
        z16 = p() == 3;
        SnsMethodCalculate.markEndTimeMs("isWsVersion3Open", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        return z16;
    }

    public final void w() {
        SnsMethodCalculate.markStartTimeMs("refresh", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        f234379b = w1.s();
        f234380c = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_redownload_fix, false);
        m2.j("MicroMsg.Improve.SnsConfig", "enableSnsImageUrlExpAppend:" + f(), null);
        SnsMethodCalculate.markEndTimeMs("refresh", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
    }

    public final void x(nh5 nh5Var) {
        SnsMethodCalculate.markStartTimeMs("setWsBuffer", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        if (nh5Var == null || nh5Var.f405658d <= 0) {
            m2.e("MicroMsg.Improve.SnsConfig", "setWsBuffer null buffer", null);
            SnsMethodCalculate.markEndTimeMs("setWsBuffer", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            return;
        }
        m2.j("MicroMsg.Improve.SnsConfig", "setWsBuffer length:" + nh5Var.f405658d, null);
        r4.E("sns_config", j1.b().h(), 1).D("KVWsBufferKey", nh5Var.toByteArray());
        SnsMethodCalculate.markEndTimeMs("setWsBuffer", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
    }

    public final void y(kx5 kx5Var) {
        SnsMethodCalculate.markStartTimeMs("updateServerConfig", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        if (kx5Var == null) {
            SnsMethodCalculate.markEndTimeMs("updateServerConfig", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            return;
        }
        f234391n = kx5Var;
        m2.j("MicroMsg.Improve.SnsConfig", "updateServerConfig:" + kx5Var.toJSON() + " value:" + r4.E("sns_config", j1.b().h(), 1).D("SnsServerConfig", kx5Var.toByteArray()), null);
        SnsMethodCalculate.markEndTimeMs("updateServerConfig", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
    }
}

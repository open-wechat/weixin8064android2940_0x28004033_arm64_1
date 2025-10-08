package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.drawable.AnimationDrawable;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.OvershootInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.events.WxPayLuckMoneyNewYearDownloadPAGResultEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.mm.view.MMPAGView;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public abstract class r4 {

    /* renamed from: a */
    public static final String f136857a = vj0.b.e() + "luckymoneynewyear/";

    public static boolean a() {
        String strE = e();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "checkPAGAnimResource: %s", strE);
        if (!w6.k(strE)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "targetPath is not exist", null);
            return false;
        }
        r6[] r6VarArrE = new r6(strE).E();
        if (r6VarArrE == null || r6VarArrE.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "targetPath empty: %s", strE);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "targetPath has size : %s", Integer.valueOf(r6VarArrE.length));
        return true;
    }

    public static void b(String str, String str2) {
        int iStartSNSDownload;
        String str3 = t3.f136910d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "downnloadPAGAnimResource fileId\uff1a%s aesKey:%s", str, str2);
        if (x8.K0(str)) {
            iStartSNSDownload = -1;
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 26);
            CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
            String str4 = f136857a + "pagResource.zip";
            c2CDownloadRequest.url = str;
            c2CDownloadRequest.fileKey = str;
            c2CDownloadRequest.bizid = 3;
            c2CDownloadRequest.apptype = 266;
            c2CDownloadRequest.fileType = 20303;
            c2CDownloadRequest.setSavePath(str4);
            long jCurrentTimeMillis = System.currentTimeMillis();
            c2CDownloadRequest.taskStartTime = jCurrentTimeMillis;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "pag resource download beginTime: %s", Long.valueOf(jCurrentTimeMillis));
            iStartSNSDownload = CdnLogic.startSNSDownload(c2CDownloadRequest, null, new s3(jCurrentTimeMillis, str, str4, str2), 0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "downloadRet:%s", Integer.valueOf(iStartSNSDownload));
        WxPayLuckMoneyNewYearDownloadPAGResultEvent wxPayLuckMoneyNewYearDownloadPAGResultEvent = new WxPayLuckMoneyNewYearDownloadPAGResultEvent();
        wxPayLuckMoneyNewYearDownloadPAGResultEvent.f52342g.f212368a = iStartSNSDownload == 0;
        wxPayLuckMoneyNewYearDownloadPAGResultEvent.e();
        if (iStartSNSDownload == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 27);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 28);
        }
    }

    public static boolean c(String str, String str2, hu0.m0 m0Var) {
        dm.l lVar = new dm.l();
        lVar.field_mediaId = "VoiceData" + str2;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f136857a + "voice/");
        sb6.append(str2);
        String string = sb6.toString();
        lVar.field_fullpath = string;
        lVar.field_fileType = 15;
        lVar.field_aesKey = str2;
        lVar.field_fileId = str;
        lVar.field_chattype = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "downloadVoiceFile %s %s %s", lVar.field_mediaId, string, str2);
        return ((wv.f) ((xv.x) bv4.n0.c(xv.x.class))).ma(lVar, new WeakReference(m0Var)) != null;
    }

    public static String d(String str, String str2) {
        String str3 = f136857a + "pagResource/" + str + str2 + ".pag";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "getPAGAnimResource :%s", str3);
        if (w6.k(str3)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "getPAGAnimResource succ", null);
            return str3;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "getPAGAnimResource fail", null);
        return "";
    }

    public static String e() {
        return f136857a + "pagResource";
    }

    public static String f() {
        String str = nt0.w1.s() + "_" + System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f136857a + "voice/");
        sb6.append(str);
        sb6.append(".amr");
        return sb6.toString();
    }

    public static void g(View view, Animation.AnimationListener animationListener) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 0.96f, 0.0f, 0.96f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        scaleAnimation.setInterpolator(new OvershootInterpolator(1.0f));
        scaleAnimation.setFillAfter(true);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.96f, 1.0f, 0.96f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration(100L);
        scaleAnimation2.setFillAfter(true);
        scaleAnimation.setAnimationListener(new q4(view, scaleAnimation2));
        if (animationListener != null) {
            scaleAnimation2.setAnimationListener(animationListener);
        }
        if (view != null) {
            view.startAnimation(scaleAnimation);
        }
    }

    public static String h(String str, String str2) {
        r6 r6Var = new r6(z7.a(str));
        String strQ = r6Var.n().q();
        if (!strQ.endsWith("/")) {
            strQ = strQ.concat("/");
        }
        if (!w6.Q(strQ, r6Var.n().getName(), str2)) {
            return "";
        }
        return strQ + str2;
    }

    public static boolean i(String str, String str2) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "saveFiletoLocal", null);
        if (w6.k(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "fileExists exist, first delete file \uff1a%s", str2);
            w6.g(str2, true);
        }
        z7 z7VarA = z7.a(e());
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            z2VarO.f199952a.t(z2VarO.f199953b);
        }
        int iR = w6.R(str, e());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "unzip ret: %s", Integer.valueOf(iR));
        p();
        w6.h(str);
        WxPayLuckMoneyNewYearDownloadPAGResultEvent wxPayLuckMoneyNewYearDownloadPAGResultEvent = new WxPayLuckMoneyNewYearDownloadPAGResultEvent();
        wxPayLuckMoneyNewYearDownloadPAGResultEvent.f52342g.f212369b = iR == 0;
        wxPayLuckMoneyNewYearDownloadPAGResultEvent.e();
        return iR == 0;
    }

    public static void j(View view, int i16) {
        if (i16 == 4) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setAnimationListener(new m4(view));
            view.startAnimation(alphaAnimation);
            return;
        }
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation2.setDuration(300L);
        alphaAnimation2.setAnimationListener(new n4(view));
        view.startAnimation(alphaAnimation2);
    }

    public static void k(View view, int i16) {
        l(view, i16, 250);
    }

    public static void l(View view, int i16, int i17) {
        if (i16 == 0) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(i17);
            alphaAnimation.setAnimationListener(new o4(view, i16));
            view.startAnimation(alphaAnimation);
            return;
        }
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(i17);
        alphaAnimation2.setAnimationListener(new p4(view, i16));
        view.startAnimation(alphaAnimation2);
    }

    public static void m(String str, String str2, MMPAGView mMPAGView, MMPAGView mMPAGView2, s65.v1 v1Var, s65.v1 v1Var2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "startPAGAnim \uff1a%s ", str);
        boolean z16 = true;
        if (str.equals("loop")) {
            mMPAGView.i(v1Var);
            mMPAGView.a(v1Var2);
            mMPAGView.setRepeatCount(0);
        } else {
            mMPAGView.i(v1Var2);
            mMPAGView.a(v1Var);
            mMPAGView.setRepeatCount(1);
            if (mMPAGView2 != null) {
                o(mMPAGView2, v1Var, v1Var2);
                mMPAGView.postDelayed(new j4(mMPAGView, str2), 200L);
                z16 = false;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(500L);
                mMPAGView.startAnimation(alphaAnimation);
                alphaAnimation.setAnimationListener(new k4());
            }
        }
        if (z16) {
            mMPAGView.setPath(str2);
            mMPAGView.n();
            mMPAGView.d();
            mMPAGView.g();
            mMPAGView.setVisibility(0);
        }
    }

    public static void n(ImageView imageView) {
        AnimationDrawable animationDrawable;
        if (imageView == null || !(imageView.getDrawable() instanceof AnimationDrawable) || (animationDrawable = (AnimationDrawable) imageView.getDrawable()) == null) {
            return;
        }
        animationDrawable.stop();
        animationDrawable.selectDrawable(0);
    }

    public static void o(MMPAGView mMPAGView, s65.v1 v1Var, s65.v1 v1Var2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "stopPAGAnim", null);
        mMPAGView.i(v1Var);
        mMPAGView.i(v1Var2);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(500L);
        mMPAGView.startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new l4(mMPAGView));
    }

    public static void p() throws Throwable {
        String str = e() + "/WXfzysc.ttf.zip";
        if (!w6.k(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearLogic", "%s not exist", str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "%s exist, need to unzip", str);
        int iR = w6.R(str, e());
        if (iR == 0) {
            w6.g(str, false);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "unzip font ret: %s", Integer.valueOf(iR));
    }
}

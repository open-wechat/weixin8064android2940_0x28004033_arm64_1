package com.tencent.mm.plugin.sns.ad.landingpage.component.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.widget.advideo.AdLandingVideoPlayerToolBar;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.o0;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.o2;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import com.tencent.mm.pluginsdk.ui.g1;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.i1;
import com.tencent.mm.pluginsdk.ui.j1;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.ITPPlayer;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import jv3.a;
import jv3.b;
import ks3.c;
import mx3.t0;
import nt0.g;
import nt0.i;
import oq3.e;
import w71.m;

/* loaded from: classes4.dex */
public class AdLandingGeneralVideoWrapper extends RelativeLayout implements g1, i1, h1, j1, e, View.OnTouchListener, View.OnClickListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, g {
    public static final /* synthetic */ int S = 0;
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public boolean I;

    /* renamed from: J */
    public q0 f153273J;
    public long K;
    public int L;
    public int M;
    public long N;
    public int P;
    public Bitmap Q;
    public final Context R;

    /* renamed from: d */
    public AdLandingGeneralVideoView f153274d;

    /* renamed from: e */
    public AdLandingVideoPlayerToolBar f153275e;

    /* renamed from: f */
    public ViewGroup f153276f;

    /* renamed from: g */
    public int f153277g;

    /* renamed from: h */
    public String f153278h;

    /* renamed from: i */
    public GestureDetector f153279i;

    /* renamed from: m */
    public i f153280m;

    /* renamed from: n */
    public c f153281n;

    /* renamed from: o */
    public boolean f153282o;

    /* renamed from: p */
    public boolean f153283p;

    /* renamed from: q */
    public RelativeLayout.LayoutParams f153284q;

    /* renamed from: r */
    public int f153285r;

    /* renamed from: s */
    public int f153286s;

    /* renamed from: t */
    public RelativeLayout.LayoutParams f153287t;

    /* renamed from: u */
    public int f153288u;

    /* renamed from: v */
    public float f153289v;

    /* renamed from: w */
    public float f153290w;

    /* renamed from: x */
    public final float f153291x;

    /* renamed from: y */
    public float f153292y;

    /* renamed from: z */
    public float f153293z;

    public AdLandingGeneralVideoWrapper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean t() {
        SnsMethodCalculate.markStartTimeMs("isShowThumb", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        try {
            int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_general_comp_exit_native_page_show_thumb, 1);
            m2.j("MicroMsg.Sns.AdLandingGeneralVideoWrapper", "isShowThumb is " + iSa, null);
            boolean z16 = iSa == 1;
            SnsMethodCalculate.markEndTimeMs("isShowThumb", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return z16;
        } catch (Throwable th6) {
            m2.e("MicroMsg.Sns.AdLandingGeneralVideoWrapper", "isShowThumb, exp is " + th6, null);
            SnsMethodCalculate.markEndTimeMs("isShowThumb", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return false;
        }
    }

    public void A() {
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        m2.j("MicroMsg.Sns.AdLandingGeneralVideoWrapper", "start play, downloadFailed = " + this.f153282o, null);
        if (this.f153282o) {
            m2.e("MicroMsg.Sns.AdLandingGeneralVideoWrapper", "last download fail, try again", null);
            this.f153274d.i(false, this.f153278h, 0);
            y(0, true);
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return;
        }
        if (s()) {
            m2.j("MicroMsg.Sns.AdLandingGeneralVideoWrapper", "startPlay but player is playing", null);
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return;
        }
        int currPosSec = getCurrPosSec();
        if (currPosSec == getVideoDurationSec()) {
            y(0, true);
        } else {
            y(currPosSec, true);
        }
        SnsMethodCalculate.markStartTimeMs("setStartPlayReportParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        this.K = System.currentTimeMillis();
        this.M++;
        SnsMethodCalculate.markEndTimeMs("setStartPlayReportParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoEnded", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onVideoEnded", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        SnsMethodCalculate.markStartTimeMs("onVideoWaiting", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        this.N = System.currentTimeMillis();
        m2.j("MicroMsg.Sns.AdLandingGeneralVideoWrapper", "mediaId = " + str2 + ", start loading", null);
        SnsMethodCalculate.markEndTimeMs("onVideoWaiting", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        this.f153282o = true;
        if (u()) {
            g0.INSTANCE.y(1579, 23);
        } else {
            g0.INSTANCE.y(1579, 10);
        }
        m2.e("MicroMsg.Sns.AdLandingGeneralVideoWrapper", "player callback error, %s, %s, %s, %d, %d", str, str2, str3, Integer.valueOf(i16), Integer.valueOf(i17));
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // nt0.g
    public void M5() {
        SnsMethodCalculate.markStartTimeMs("lossTransient", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("lossTransient", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // nt0.g
    public void P0() {
        SnsMethodCalculate.markStartTimeMs("lossTransientCanDuck", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("lossTransientCanDuck", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // nt0.g
    public void W3() {
        SnsMethodCalculate.markStartTimeMs("gain", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("gain", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // oq3.e
    public void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("onSeekTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        c cVar = this.f153281n;
        if (cVar != null) {
            cVar.a(i16);
        }
        SnsMethodCalculate.markEndTimeMs("onSeekTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // oq3.e
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onSeekPre", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        c cVar = this.f153281n;
        if (cVar != null) {
            cVar.b();
        }
        SnsMethodCalculate.markEndTimeMs("onSeekPre", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.j1
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onLoopCompletion", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        c cVar = this.f153281n;
        if (cVar != null) {
            cVar.c();
        }
        SnsMethodCalculate.markEndTimeMs("onLoopCompletion", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // nt0.g
    public void c3() {
        SnsMethodCalculate.markStartTimeMs("loss", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("loss", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // oq3.e
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onSeeking", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onSeeking", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("abandonAudioFocus", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        i iVar = this.f153280m;
        if (iVar == null) {
            SnsMethodCalculate.markEndTimeMs("abandonAudioFocus", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return false;
        }
        boolean zB = iVar.b(false);
        SnsMethodCalculate.markEndTimeMs("abandonAudioFocus", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return zB;
    }

    public void f(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("adjustVideoViewLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView == null) {
            SnsMethodCalculate.markEndTimeMs("adjustVideoViewLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return;
        }
        if (z16) {
            RelativeLayout.LayoutParams layoutParams = this.f153287t;
            if (layoutParams != null) {
                adLandingGeneralVideoView.setLayoutParams(layoutParams);
            }
        } else {
            RelativeLayout.LayoutParams layoutParams2 = this.f153284q;
            if (layoutParams2 != null) {
                adLandingGeneralVideoView.setLayoutParams(layoutParams2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("adjustVideoViewLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public final void g(float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29, float f36, float f37) {
        SnsMethodCalculate.markStartTimeMs("animationLogic", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AnimatorSet animatorSet = new AnimatorSet();
        LinkedList linkedList = new LinkedList();
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        adLandingGeneralVideoView.getClass();
        SnsMethodCalculate.markStartTimeMs("createAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        LinkedList linkedList2 = new LinkedList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(adLandingGeneralVideoView, "rotation", f16, f17);
        SnsMethodCalculate.markStartTimeMs("scaleAnimator", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(adLandingGeneralVideoView, "scaleX", f18, f19);
        SnsMethodCalculate.markEndTimeMs("scaleAnimator", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        SnsMethodCalculate.markStartTimeMs("scaleAnimator", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(adLandingGeneralVideoView, "scaleY", f18, f19);
        SnsMethodCalculate.markEndTimeMs("scaleAnimator", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        linkedList2.add(objectAnimatorOfFloat);
        linkedList2.add(objectAnimatorOfFloat2);
        linkedList2.add(objectAnimatorOfFloat3);
        SnsMethodCalculate.markEndTimeMs("createAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView");
        linkedList.addAll(linkedList2);
        this.f153275e.setPivotX(this.B);
        this.f153275e.setPivotY(this.C);
        AdLandingVideoPlayerToolBar adLandingVideoPlayerToolBar = this.f153275e;
        adLandingVideoPlayerToolBar.getClass();
        SnsMethodCalculate.markStartTimeMs("createAnimation", "com.tencent.mm.plugin.sns.ad.widget.advideo.AdLandingVideoPlayerToolBar");
        LinkedList linkedList3 = new LinkedList();
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(adLandingVideoPlayerToolBar, "rotation", f16, f17);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(adLandingVideoPlayerToolBar, "translationX", f26, f27);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(adLandingVideoPlayerToolBar, "translationY", f28, f29);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f36, f37);
        valueAnimatorOfFloat.addUpdateListener(new a(adLandingVideoPlayerToolBar));
        valueAnimatorOfFloat.addListener(new b(adLandingVideoPlayerToolBar));
        linkedList3.add(objectAnimatorOfFloat4);
        linkedList3.add(objectAnimatorOfFloat5);
        linkedList3.add(objectAnimatorOfFloat6);
        linkedList3.add(valueAnimatorOfFloat);
        SnsMethodCalculate.markEndTimeMs("createAnimation", "com.tencent.mm.plugin.sns.ad.widget.advideo.AdLandingVideoPlayerToolBar");
        linkedList.addAll(linkedList3);
        q0 q0Var = this.f153273J;
        if (q0Var != null && q0Var.o() != null) {
            View viewO = this.f153273J.o();
            viewO.setPivotX(this.D);
            viewO.setPivotY(this.E);
            q0 q0Var2 = this.f153273J;
            q0Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("createAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            LinkedList linkedList4 = new LinkedList();
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(q0Var2.f155683u, "rotation", f16, f17);
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(q0Var2.f155683u, "translationX", f26, f27);
            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(q0Var2.f155683u, "translationY", f28, f29);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f36, f37);
            valueAnimatorOfFloat2.addUpdateListener(new o0(q0Var2));
            linkedList4.add(objectAnimatorOfFloat7);
            linkedList4.add(objectAnimatorOfFloat8);
            linkedList4.add(objectAnimatorOfFloat9);
            linkedList4.add(valueAnimatorOfFloat2);
            SnsMethodCalculate.markEndTimeMs("createAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            linkedList.addAll(linkedList4);
        }
        animatorSet.playTogether(linkedList);
        if (this.I) {
            animatorSet.setDuration(0L);
        } else {
            animatorSet.setDuration(500L);
        }
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("animationLogic", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onVideoWaitingEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        l();
        m2.j("MicroMsg.Sns.AdLandingGeneralVideoWrapper", "mediaId = " + str2 + ", end loading", null);
        SnsMethodCalculate.markEndTimeMs("onVideoWaitingEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public nt3.a getAdLandingVideoFullScreenFloatBarReportInfo() {
        SnsMethodCalculate.markStartTimeMs("getAdLandingVideoFullScreenFloatBarReportInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        q0 q0Var = this.f153273J;
        nt3.a aVar = null;
        if (q0Var == null) {
            SnsMethodCalculate.markEndTimeMs("getAdLandingVideoFullScreenFloatBarReportInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("getAdLandingVideoFullScreenFloatBarReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        SnsMethodCalculate.markStartTimeMs("getBtnComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        o2 o2Var = q0Var.f155687y;
        SnsMethodCalculate.markEndTimeMs("getBtnComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        if (o2Var != null) {
            aVar = new nt3.a();
            q0Var.L();
            aVar.f314643d = o2Var.x();
            aVar.f314644e = o2Var.p();
            aVar.f314645f = o2Var.u();
            aVar.f314646g = o2Var.O();
            aVar.f314640a = q0Var.p();
            aVar.f314641b = q0Var.u();
            aVar.f314642c = q0Var.A;
            SnsMethodCalculate.markEndTimeMs("getAdLandingVideoFullScreenFloatBarReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        } else {
            SnsMethodCalculate.markEndTimeMs("getAdLandingVideoFullScreenFloatBarReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        }
        SnsMethodCalculate.markEndTimeMs("getAdLandingVideoFullScreenFloatBarReportInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return aVar;
    }

    public int getCurrPosMs() {
        SnsMethodCalculate.markStartTimeMs("getCurrPosMs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView == null) {
            SnsMethodCalculate.markEndTimeMs("getCurrPosMs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return 0;
        }
        int currPosMs = adLandingGeneralVideoView.getCurrPosMs();
        SnsMethodCalculate.markEndTimeMs("getCurrPosMs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return currPosMs;
    }

    public int getCurrPosSec() {
        SnsMethodCalculate.markStartTimeMs("getCurrPosSec", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView == null) {
            SnsMethodCalculate.markEndTimeMs("getCurrPosSec", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return 0;
        }
        int currPosSec = adLandingGeneralVideoView.getCurrPosSec();
        SnsMethodCalculate.markEndTimeMs("getCurrPosSec", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return currPosSec;
    }

    public View getInnerVideoView() {
        SnsMethodCalculate.markStartTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView == null) {
            SnsMethodCalculate.markEndTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return null;
        }
        View innerVideoView = adLandingGeneralVideoView.getInnerVideoView();
        SnsMethodCalculate.markEndTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return innerVideoView;
    }

    public int getPlayCount() {
        SnsMethodCalculate.markStartTimeMs("getPlayCount", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        int i16 = this.M;
        SnsMethodCalculate.markEndTimeMs("getPlayCount", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return i16;
    }

    public int getPlayTimeInterval() {
        SnsMethodCalculate.markStartTimeMs("getPlayTimeInterval", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        int i16 = this.L;
        SnsMethodCalculate.markEndTimeMs("getPlayTimeInterval", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return i16;
    }

    public ImageView getThumbView() {
        SnsMethodCalculate.markStartTimeMs("getThumbView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView == null) {
            SnsMethodCalculate.markEndTimeMs("getThumbView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return null;
        }
        ImageView thumbView = adLandingGeneralVideoView.getThumbView();
        SnsMethodCalculate.markEndTimeMs("getThumbView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return thumbView;
    }

    public AdLandingVideoPlayerToolBar getToolBar() {
        SnsMethodCalculate.markStartTimeMs("getToolBar", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingVideoPlayerToolBar adLandingVideoPlayerToolBar = this.f153275e;
        SnsMethodCalculate.markEndTimeMs("getToolBar", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return adLandingVideoPlayerToolBar;
    }

    public ViewGroup getVideoCompContainer() {
        SnsMethodCalculate.markStartTimeMs("getVideoCompContainer", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        ViewGroup viewGroup = this.f153276f;
        SnsMethodCalculate.markEndTimeMs("getVideoCompContainer", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return viewGroup;
    }

    public int getVideoDurationMs() {
        SnsMethodCalculate.markStartTimeMs("getVideoDurationMs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        View innerVideoView = getInnerVideoView();
        if (innerVideoView instanceof AdThumbPlayerVideoView) {
            int duration = ((AdThumbPlayerVideoView) innerVideoView).getDuration();
            SnsMethodCalculate.markEndTimeMs("getVideoDurationMs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return duration;
        }
        if (innerVideoView instanceof ThumbPlayerVideoView) {
            int duration2 = ((ThumbPlayerVideoView) innerVideoView).getDuration();
            SnsMethodCalculate.markEndTimeMs("getVideoDurationMs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return duration2;
        }
        if (innerVideoView instanceof VideoPlayerTextureView) {
            int duration3 = ((VideoPlayerTextureView) innerVideoView).getDuration();
            SnsMethodCalculate.markEndTimeMs("getVideoDurationMs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return duration3;
        }
        int videoDurationSec = getVideoDurationSec() * 1000;
        SnsMethodCalculate.markEndTimeMs("getVideoDurationMs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return videoDurationSec;
    }

    public int getVideoDurationSec() {
        SnsMethodCalculate.markStartTimeMs("getVideoDurationSec", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView != null) {
            int videoDurationSec = adLandingGeneralVideoView.getVideoDurationSec();
            SnsMethodCalculate.markEndTimeMs("getVideoDurationSec", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return videoDurationSec;
        }
        int i16 = this.f153277g;
        SnsMethodCalculate.markEndTimeMs("getVideoDurationSec", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return i16;
    }

    public AdLandingGeneralVideoView getVideoView() {
        SnsMethodCalculate.markStartTimeMs("getVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        SnsMethodCalculate.markEndTimeMs("getVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return adLandingGeneralVideoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        try {
            View innerVideoView = getInnerVideoView();
            if (this.Q == null && u() && (innerVideoView instanceof ThumbPlayerVideoView)) {
                ThumbPlayerVideoView thumbPlayerVideoView = (ThumbPlayerVideoView) innerVideoView;
                this.Q = thumbPlayerVideoView.getBitmap(thumbPlayerVideoView.getWidth() / 2, thumbPlayerVideoView.getHeight() / 2);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.Sns.AdLandingGeneralVideoWrapper", "onVideoPause, ThumbPlayerVideoView is not playing and getBitmap from it but exp is " + th6, null);
        }
        c cVar = this.f153281n;
        if (cVar != null) {
            cVar.h(str, str2);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public final void i(float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("calcPortraitLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        float f18 = this.G;
        float f19 = f16 / f18;
        float f26 = this.H;
        if (f19 > f17 / f26) {
            int i16 = (int) f18;
            this.f153285r = i16;
            this.f153286s = ((int) ((i16 * f17) / f16)) + 1;
        } else {
            int i17 = (int) f26;
            this.f153286s = i17;
            this.f153285r = ((int) ((i17 * f16) / f17)) + 1;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.f153285r, this.f153286s);
        this.f153287t = layoutParams;
        int i18 = (((int) this.G) - this.f153285r) / 2;
        layoutParams.leftMargin = i18;
        layoutParams.rightMargin = i18;
        int i19 = (((int) this.H) - this.f153286s) / 2;
        layoutParams.topMargin = i19;
        layoutParams.bottomMargin = i19;
        SnsMethodCalculate.markEndTimeMs("calcPortraitLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoFirstFrameDraw", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onVideoFirstFrameDraw", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void idkeyStat(long j16, long j17, long j18, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("idkeyStat", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        g0.INSTANCE.idkeyStat(j16, j17, j18, z16);
        SnsMethodCalculate.markEndTimeMs("idkeyStat", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public void j(float f16, float f17, float f18, float f19) {
        SnsMethodCalculate.markStartTimeMs("calcVideoFullScreenParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        try {
            this.G = f18;
            this.H = f19;
            this.f153284q = (RelativeLayout.LayoutParams) this.f153274d.getLayoutParams();
            i(f16, f17);
            SnsMethodCalculate.markStartTimeMs("calcLandScapeScale", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            float f26 = this.H;
            float f27 = this.G;
            float f28 = f26 / f27;
            float f29 = this.f153285r;
            float f36 = this.f153286s;
            if (f28 > f29 / f36) {
                this.f153292y = f27 / f36;
            } else {
                this.f153292y = f26 / f29;
            }
            SnsMethodCalculate.markEndTimeMs("calcLandScapeScale", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            this.f153293z = (f19 - f18) / 2.0f;
            this.B = f18 / 2.0f;
            AdLandingVideoPlayerToolBar adLandingVideoPlayerToolBar = this.f153275e;
            if (adLandingVideoPlayerToolBar == null || adLandingVideoPlayerToolBar.getHeight() <= 0) {
                this.C = ((-f19) / 2.0f) + is4.a.b(getContext(), 64);
            } else {
                this.C = ((-f19) / 2.0f) + this.f153275e.getHeight();
            }
            this.D = this.B;
            this.E = ((-f19) / 2.0f) + is4.a.b(getContext(), 96);
            this.A = is4.a.b(getContext(), 64);
            this.F = f19 - ((int) (r8 * 2.0f));
        } catch (Throwable th6) {
            m2.e("MicroMsg.Sns.AdLandingGeneralVideoWrapper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("calcVideoFullScreenParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        this.Q = null;
        c cVar = this.f153281n;
        if (cVar != null) {
            cVar.k(str, str2);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void kvStat(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("kvStat", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        g0.INSTANCE.kvStat(i16, str);
        SnsMethodCalculate.markEndTimeMs("kvStat", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public final void l() {
        SnsMethodCalculate.markStartTimeMs("calcVideoLoadingTime", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        if (this.N != 0) {
            this.P = (int) (this.P + (System.currentTimeMillis() - this.N));
            this.N = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("calcVideoLoadingTime", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public boolean m() {
        SnsMethodCalculate.markStartTimeMs("checkFullScreenFloatBarShowing", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        q0 q0Var = this.f153273J;
        if (q0Var == null) {
            SnsMethodCalculate.markEndTimeMs("checkFullScreenFloatBarShowing", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return false;
        }
        q0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("isShowing", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        boolean z16 = q0Var.f155683u.getVisibility() == 0;
        SnsMethodCalculate.markEndTimeMs("isShowing", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        SnsMethodCalculate.markEndTimeMs("checkFullScreenFloatBarShowing", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        this.f153282o = false;
        m2.j("MicroMsg.Sns.AdLandingGeneralVideoWrapper", "player callback onPrepared, %s", str2);
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public void o(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleFullScreenFloatBarStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        if (!this.f153283p) {
            SnsMethodCalculate.markEndTimeMs("handleFullScreenFloatBarStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return;
        }
        q0 q0Var = this.f153273J;
        if (q0Var == null) {
            SnsMethodCalculate.markEndTimeMs("handleFullScreenFloatBarStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return;
        }
        if (z16) {
            q0Var.O(true, 0L);
        } else {
            q0Var.S(true, 0L);
        }
        SnsMethodCalculate.markEndTimeMs("handleFullScreenFloatBarStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        c cVar = this.f153281n;
        if (cVar == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return false;
        }
        boolean zOnDoubleTap = cVar.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTapEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onDoubleTapEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDown", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onDown", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs(m.NAME, "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
        SnsMethodCalculate.markEndTimeMs(m.NAME, "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        SnsMethodCalculate.markStartTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onShowPress", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onShowPress", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        c cVar = this.f153281n;
        if (cVar == null) {
            SnsMethodCalculate.markEndTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return false;
        }
        boolean zOnSingleTapConfirmed = cVar.onSingleTapConfirmed(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return zOnSingleTapConfirmed;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        GestureDetector gestureDetector = this.f153279i;
        if (gestureDetector == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(motionEvent);
        Collections.reverse(arrayList2);
        ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/sns/ad/landingpage/component/view/AdLandingGeneralVideoWrapper", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return zOnTouchEvent;
    }

    public void p(int i16) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        Context context = this.R;
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return;
        }
        if (i16 == 0) {
            this.f153274d = new AdLandingGeneralVideoView(context, null);
        } else {
            this.f153274d = new AdLandingGeneralVideoView(context, null, 0, i16);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.f153274d, layoutParams);
        this.f153279i = new GestureDetector(this);
        this.f153280m = new i();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.g1
    public void q(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onDownloadFinish", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onDownloadFinish", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public void r(c cVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("initVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        this.f153281n = cVar;
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView != null) {
            adLandingGeneralVideoView.setLoop(true);
            this.f153274d.setReporter(this);
            this.f153274d.setIMMVideoViewCallback(this);
            this.f153274d.setIMMDownloadFinish(this);
            this.f153274d.setLoopCompletionCallback(this);
            setOnTouchListener(this);
            setOnClickListener(this);
            String strG = t0.g();
            w6.v(strG);
            this.f153274d.setRootPath(strG);
            at3.g gVar = new at3.g();
            SnsMethodCalculate.markStartTimeMs("setPreAllocStorage", "com.tencent.mm.plugin.sns.ad.landingpage.proxy.AdLandingGeneralVideoProxy");
            gVar.f9171f = z16;
            SnsMethodCalculate.markEndTimeMs("setPreAllocStorage", "com.tencent.mm.plugin.sns.ad.landingpage.proxy.AdLandingGeneralVideoProxy");
            this.f153274d.setIOnlineVideoProxy(gVar);
        }
        SnsMethodCalculate.markEndTimeMs("initVideoView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoPlayFps", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        SnsMethodCalculate.markEndTimeMs("onGetVideoPlayFps", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public boolean s() {
        SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView == null) {
            SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return false;
        }
        boolean zIsPlaying = adLandingGeneralVideoView.isPlaying();
        SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return zIsPlaying;
    }

    public void setAnimImmediately(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setAnimImmediately", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        this.I = z16;
        SnsMethodCalculate.markEndTimeMs("setAnimImmediately", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public void setCover(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("setCover", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView != null) {
            adLandingGeneralVideoView.setCover(bitmap);
        }
        SnsMethodCalculate.markEndTimeMs("setCover", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public void setFullScreen(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setFullScreen", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        this.f153283p = z16;
        SnsMethodCalculate.markEndTimeMs("setFullScreen", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public void setMute(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setMute", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView != null) {
            adLandingGeneralVideoView.setMute(z16);
        }
        SnsMethodCalculate.markEndTimeMs("setMute", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public void setPlayerMode(int i16) {
        SnsMethodCalculate.markStartTimeMs("setPlayerMode", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView != null) {
            adLandingGeneralVideoView.setVideoPlayerMode(i16);
        }
        SnsMethodCalculate.markEndTimeMs("setPlayerMode", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public void setScaleType(k1 k1Var) {
        SnsMethodCalculate.markStartTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView == null) {
            SnsMethodCalculate.markEndTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return;
        }
        ImageView thumbView = adLandingGeneralVideoView.getThumbView();
        if (thumbView != null) {
            if (k1Var == k1.COVER) {
                thumbView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else if (k1Var == k1.CONTAIN) {
                thumbView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            }
        }
        this.f153274d.setScaleType(k1Var);
        SnsMethodCalculate.markEndTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public void setVideoContainer(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("setVideoContainer", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        this.f153276f = viewGroup;
        SnsMethodCalculate.markEndTimeMs("setVideoContainer", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public void setVideoToolBar(AdLandingVideoPlayerToolBar adLandingVideoPlayerToolBar) {
        SnsMethodCalculate.markStartTimeMs("setVideoToolBar", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        this.f153275e = adLandingVideoPlayerToolBar;
        SnsMethodCalculate.markEndTimeMs("setVideoToolBar", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean u() {
        /*
            r4 = this;
            java.lang.String r0 = "isUseTPPlayer"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView r2 = r4.f153274d
            if (r2 == 0) goto L1d
            r2.getClass()
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r3)
            boolean r2 = r2.f179454v
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r3)
            if (r2 == 0) goto L1d
            r2 = 1
            goto L1e
        L1d:
            r2 = 0
        L1e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper.u():boolean");
    }

    public void v(int i16) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        if (i16 == -1 || i16 == 180) {
            SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return;
        }
        int i17 = this.f153288u;
        if (i17 == i16) {
            SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            return;
        }
        if (i16 == 90) {
            this.f153290w = 90.0f;
            if (i17 == 0) {
                float f16 = this.f153289v;
                float f17 = this.f153291x;
                float f18 = this.f153292y;
                float f19 = this.f153293z;
                g(f16, 90.0f, f17, f18, 0.0f, f19, 0.0f, this.A + (-f19), this.G, this.F);
            } else {
                float f26 = this.f153289v;
                float f27 = this.f153292y;
                float f28 = this.f153293z;
                float f29 = -f28;
                float f36 = this.A;
                float f37 = this.F;
                g(f26, 90.0f, f27, f27, f29, f28, f28 - f36, f29 + f36, f37, f37);
            }
            this.f153289v = this.f153290w;
        } else if (i16 == -90) {
            this.f153290w = -90.0f;
            if (i17 == 0) {
                float f38 = this.f153289v;
                float f39 = this.f153291x;
                float f46 = this.f153292y;
                float f47 = this.f153293z;
                g(f38, -90.0f, f39, f46, 0.0f, -f47, 0.0f, f47 - this.A, this.G, this.F);
            } else {
                float f48 = this.f153289v;
                float f49 = this.f153292y;
                float f56 = this.f153293z;
                float f57 = -f56;
                float f58 = this.A;
                float f59 = this.F;
                g(f48, -90.0f, f49, f49, f56, f57, f57 + f58, f56 - f58, f59, f59);
            }
            this.f153289v = this.f153290w;
        } else {
            this.f153290w = 0.0f;
            if (i17 == 90) {
                float f66 = this.f153289v;
                float f67 = this.f153292y;
                float f68 = this.f153291x;
                float f69 = this.f153293z;
                g(f66, 0.0f, f67, f68, f69, 0.0f, this.A + (-f69), 0.0f, this.F, this.G);
            } else {
                float f76 = this.f153289v;
                float f77 = this.f153292y;
                float f78 = this.f153291x;
                float f79 = this.f153293z;
                g(f76, 0.0f, f77, f78, -f79, 0.0f, f79 - this.A, 0.0f, this.F, this.G);
            }
            this.f153289v = this.f153290w;
        }
        q0 q0Var = this.f153273J;
        if (q0Var != null) {
            SnsMethodCalculate.markStartTimeMs("setVideoOrientation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            q0Var.C = i16;
            SnsMethodCalculate.markEndTimeMs("setVideoOrientation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        }
        this.f153288u = i16;
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public void w() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f153274d;
        if (adLandingGeneralVideoView != null) {
            adLandingGeneralVideoView.c();
        }
        l();
        pw3.d0.a("landing_page_video_comp_loading_time", String.valueOf(this.P), 0, 0, "");
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public void x() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        x3.h(new ks3.b(this));
        if (this.K != 0) {
            this.L = (int) (this.L + (System.currentTimeMillis() - this.K));
            this.K = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public boolean y(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("seekTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        x3.h(new ks3.a(this, i16, z16));
        SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        return false;
    }

    public void z() {
        Bitmap bitmap;
        SnsMethodCalculate.markStartTimeMs("setCurrentFrameBitmapToThumb", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        try {
            View innerVideoView = getInnerVideoView();
            if (u() && (innerVideoView instanceof ThumbPlayerVideoView)) {
                if (!s() && (bitmap = this.Q) != null) {
                    setCover(bitmap);
                    SnsMethodCalculate.markEndTimeMs("setCurrentFrameBitmapToThumb", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
                    return;
                } else {
                    ThumbPlayerVideoView thumbPlayerVideoView = (ThumbPlayerVideoView) innerVideoView;
                    Bitmap bitmap2 = thumbPlayerVideoView.getBitmap(thumbPlayerVideoView.getWidth() / 2, thumbPlayerVideoView.getHeight() / 2);
                    if (bitmap2 != null) {
                        setCover(bitmap2);
                    }
                }
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.Sns.AdLandingGeneralVideoWrapper", "setCurrentFrameBitmapToThumb, exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("setCurrentFrameBitmapToThumb", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
    }

    public AdLandingGeneralVideoWrapper(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f153282o = false;
        this.f153288u = 0;
        this.f153289v = 0.0f;
        this.f153290w = 0.0f;
        this.f153291x = 1.0f;
        this.K = 0L;
        this.L = 0;
        this.M = 0;
        this.R = context;
    }
}

package vu3;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.widget.FullCardContentBackgroundView;
import com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper;
import com.tencent.mm.plugin.sns.ad.widget.living.i0;
import com.tencent.mm.plugin.sns.ad.widget.living.j0;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.n;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView;
import com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView;
import com.tencent.mm.pluginsdk.ui.tools.VideoSightView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import iu3.g;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.g3;
import mt3.a1;
import nr3.z2;
import pw3.l0;
import pw3.p;
import rq3.v;
import uq3.q0;
import wz3.r;
import wz3.z;
import xz3.i;
import y45.i2;

/* loaded from: classes4.dex */
public class f {

    /* renamed from: a */
    public d f386236a;

    /* renamed from: b */
    public n f386237b;

    /* renamed from: c */
    public SnsInfo f386238c;

    /* renamed from: d */
    public Context f386239d;

    /* renamed from: e */
    public a1 f386240e;

    /* renamed from: f */
    public TimeLineObject f386241f;

    /* renamed from: g */
    public z f386242g;

    /* renamed from: h */
    public mv3.e f386243h;

    /* renamed from: i */
    public j0 f386244i;

    /* renamed from: j */
    public e f386245j;

    public static /* synthetic */ e a(f fVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        e eVar = fVar.f386245j;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        return eVar;
    }

    public static d g(View view) {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        d dVar = new d();
        dVar.f386210a = view.findViewById(R.id.o47);
        dVar.f386211b = (FullCardContentBackgroundView) view.findViewById(R.id.o46);
        dVar.f386212c = view.findViewById(R.id.ofu);
        dVar.f386213d = (TextView) view.findViewById(R.id.ofw);
        dVar.f386214e = (TextView) view.findViewById(R.id.ofv);
        dVar.f386215f = view.findViewById(R.id.aug);
        dVar.f386216g = (TextView) view.findViewById(R.id.aui);
        dVar.f386217h = (TextView) view.findViewById(R.id.auh);
        FullCardContentBackgroundView fullCardContentBackgroundView = dVar.f386211b;
        View topLayer = dVar.f386212c;
        View bottomLayer = dVar.f386215f;
        fullCardContentBackgroundView.getClass();
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.FullCardContentBackgroundView");
        o.g(topLayer, "topLayer");
        o.g(bottomLayer, "bottomLayer");
        fullCardContentBackgroundView.f153501d = topLayer;
        fullCardContentBackgroundView.f153502e = bottomLayer;
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.FullCardContentBackgroundView");
        float fD = l0.D(R.dimen.a_q);
        float fD2 = l0.D(R.dimen.a_l);
        dVar.f386213d.setTextSize(0, fD);
        dVar.f386214e.setTextSize(0, fD2);
        dVar.f386216g.setTextSize(0, fD);
        dVar.f386217h.setTextSize(0, fD2);
        dVar.f386218i = view.findViewById(R.id.aut);
        dVar.f386219j = (ImageView) view.findViewById(R.id.jkr);
        dVar.f386220k = (TextView) view.findViewById(R.id.jks);
        MaskImageView maskImageView = (MaskImageView) view.findViewById(R.id.ggp);
        dVar.f386221l = maskImageView;
        maskImageView.setScaleType(i2.CENTER_CROP);
        f9 f9Var = new f9();
        dVar.f386224o = f9Var;
        f9Var.f158537h = view.findViewById(R.id.ggs);
        f9 f9Var2 = dVar.f386224o;
        View view2 = f9Var2.f158537h;
        f9Var2.f158533d = view2;
        f9Var2.f158534e = (VideoSightView) view2.findViewById(R.id.h88);
        f9 f9Var3 = dVar.f386224o;
        f9Var3.f158536g = (SnsAdTimelineVideoView) f9Var3.f158537h.findViewById(R.id.khn);
        dVar.f386224o.f158536g.setMute(true);
        dVar.f386224o.f158538i = (ImageView) view.findViewById(R.id.ggr);
        f9 f9Var4 = dVar.f386224o;
        f9Var4.f158539j = (MMPinProgressBtn) f9Var4.f158537h.findViewById(R.id.lbi);
        f9 f9Var5 = dVar.f386224o;
        f9Var5.f158541l = (TextView) f9Var5.f158537h.findViewById(R.id.dgp);
        f9 f9Var6 = dVar.f386224o;
        f9Var6.f158540k = (TextView) f9Var6.f158537h.findViewById(R.id.dhd);
        dVar.f386222m = (ImageView) view.findViewById(R.id.gff);
        dVar.f386223n = (ImageView) view.findViewById(R.id.dge);
        dVar.f386227r = (ViewStub) view.findViewById(R.id.ke);
        dVar.f386229t = (ViewStub) view.findViewById(R.id.k6);
        dVar.f386231v = (ViewGroup) view.findViewById(R.id.ggq);
        dVar.S = (ViewStub) view.findViewById(R.id.n1p);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        return dVar;
    }

    public static void m(int i16) {
        SnsMethodCalculate.markStartTimeMs("updateAbTestCfg", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        try {
            m2.j("FullCardAdWrapper", "updateFullCardExptCfg, expt=" + ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_timeline_full_card_item_new, 0) + ", snene=" + i16, null);
            if (i16 == 1) {
                g0.INSTANCE.y(1697, 21);
            }
        } catch (Throwable th6) {
            m2.e("FullCardAdWrapper", "updateAbTestCfg, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("updateAbTestCfg", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
    }

    public static boolean n(ADXml aDXml) {
        SnsMethodCalculate.markStartTimeMs("useOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        if (aDXml != null && aDXml.isLongPressGestureAd()) {
            m2.j("FullCardAdWrapper", "fullcard useOnlineVideoView false, longPressAd disable", null);
            SnsMethodCalculate.markEndTimeMs("useOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return false;
        }
        if (aDXml != null && aDXml.isAdBreakFrameVideo()) {
            m2.j("FullCardAdWrapper", "fullcard useOnlineVideoView false, isAdBreakFrameVideo disable", null);
            SnsMethodCalculate.markEndTimeMs("useOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return false;
        }
        if (aDXml != null && aDXml.isAdIpInteractVideo()) {
            m2.j("FullCardAdWrapper", "fullcard useOnlineVideoView false, isAdIpInteractVideo disable", null);
            SnsMethodCalculate.markEndTimeMs("useOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return false;
        }
        if (aDXml != null && aDXml.isAdSolidBreakFrameVideo()) {
            m2.j("FullCardAdWrapper", "fullcard useOnlineVideoView false, isAdSolidBreakFrameVideo disable", null);
            SnsMethodCalculate.markEndTimeMs("useOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return false;
        }
        int i16 = v.f348647a;
        if (i16 == 1) {
            m2.j("FullCardAdWrapper", "fullcard useOnlineVideoView false, force offline", null);
            SnsMethodCalculate.markEndTimeMs("useOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return false;
        }
        if (i16 == 2) {
            m2.j("FullCardAdWrapper", "fullcard useOnlineVideoView true, force online", null);
            SnsMethodCalculate.markEndTimeMs("useOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return true;
        }
        SnsMethodCalculate.markStartTimeMs("isExptUseOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        SnsMethodCalculate.markEndTimeMs("isExptUseOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        if (qu3.l0.c(aDXml)) {
            m2.j("FullCardAdWrapper", "fullcard useOnlineVideoView true", null);
            SnsMethodCalculate.markEndTimeMs("useOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return true;
        }
        m2.j("FullCardAdWrapper", "fullcard useOnlineVideoView false, adXml StreamingMode disable", null);
        SnsMethodCalculate.markEndTimeMs("useOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        return false;
    }

    public final void b(q0 q0Var, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("checkShowLivingAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        if (FinderLivingAnimWrapper.e(q0Var, z16)) {
            d dVar = this.f386236a;
            if (dVar.f386230u == null) {
                dVar.f386230u = (FinderLivingAnimWrapper) dVar.f386229t.inflate();
            }
            if (this.f386236a.f386230u != null) {
                this.f386236a.f386230u.d(q0Var, str, is4.a.b(this.f386239d, 60), is4.a.b(this.f386239d, 35));
                this.f386236a.f386230u.setVisibility(0);
            }
        } else {
            FinderLivingAnimWrapper finderLivingAnimWrapper = this.f386236a.f386230u;
            if (finderLivingAnimWrapper != null) {
                finderLivingAnimWrapper.setVisibility(8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkShowLivingAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0687  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.ViewGroup.LayoutParams c(int r33) {
        /*
            Method dump skipped, instructions count: 1691
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vu3.f.c(int):android.view.ViewGroup$LayoutParams");
    }

    public void d(SnsInfo snsInfo) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        try {
            SnsMethodCalculate.markStartTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            if (snsInfo == null || snsInfo.getAdXml() == null || snsInfo.getAdXml().adLiveInfo == null) {
                SnsMethodCalculate.markEndTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
                z16 = false;
            } else {
                SnsMethodCalculate.markEndTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
                z16 = true;
            }
            if (z16) {
                TimeLineObject timeLine = snsInfo.getTimeLine();
                d dVar = this.f386236a;
                if (dVar.f386228s == null) {
                    dVar.f386228s = (ViewGroup) dVar.f386227r.inflate();
                }
                if (this.f386244i == null) {
                    this.f386244i = new j0(this.f386236a.f386228s, null, null);
                }
                if (timeLine != null && this.f386244i != null) {
                    q0 q0Var = snsInfo.getAdXml().adLiveInfo;
                    int iC = i0.c(timeLine.Id, q0Var.f375003a);
                    this.f386244i.g(timeLine.Id, q0Var);
                    this.f386244i.h(iC);
                    i0.a(timeLine.Id, this.f386244i);
                    if (!com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f386238c)) {
                        g.e().c(0, snsInfo);
                    }
                    b(q0Var, timeLine.Id, j0.f(iC));
                }
            } else {
                ViewGroup viewGroup = this.f386236a.f386228s;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                FinderLivingAnimWrapper finderLivingAnimWrapper = this.f386236a.f386230u;
                if (finderLivingAnimWrapper != null) {
                    finderLivingAnimWrapper.setVisibility(8);
                }
            }
        } catch (Throwable th6) {
            m2.e("FullCardAdWrapper", "fillLivingViewInfo, exp=" + Log.getStackTraceString(th6), null);
        }
        SnsMethodCalculate.markEndTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0689  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(wq4.q84 r36, com.tencent.mm.plugin.sns.model.i1 r37, int r38, boolean r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1684
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vu3.f.e(wq4.q84, com.tencent.mm.plugin.sns.model.i1, int, boolean):void");
    }

    public void f(d dVar) {
        SnsMethodCalculate.markStartTimeMs("initRootView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        if (dVar != null) {
            try {
                View view = dVar.f386233x;
                if (view != null) {
                    dVar.A = (SnsAvatarImageView) view.findViewById(R.id.od);
                    dVar.B = (ViewGroup) dVar.f386233x.findViewById(R.id.afc);
                    dVar.C = (LinearLayout) dVar.f386233x.findViewById(R.id.kq);
                    dVar.D = (LinearLayout) dVar.f386233x.findViewById(R.id.nbz);
                    dVar.N = (ViewStub) dVar.f386233x.findViewById(R.id.n1s);
                    dVar.F = (ViewStub) dVar.f386233x.findViewById(R.id.mv_);
                    dVar.f386209J = (ViewStub) dVar.f386233x.findViewById(R.id.qwk);
                    dVar.L = (ViewStub) dVar.f386233x.findViewById(R.id.n1r);
                }
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("initRootView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
    }

    public void h(boolean z16, boolean z17) {
        z zVar;
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        SnsInfo snsInfo = this.f386238c;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return;
        }
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(snsInfo)) {
            SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return;
        }
        SnsInfo snsInfo2 = this.f386238c;
        if (snsInfo2 == null || (!(snsInfo2.isBreakFrameAd() || this.f386238c.isAdIpInteractVideo() || this.f386238c.isSolidBreakFrameAd()) || (zVar = this.f386242g) == null)) {
            m2.j("FullCardAdWrapper", "pausePlay, onlineVideo=" + z16, null);
            if (z16) {
                SnsTimelineVideoView snsTimelineVideoView = this.f386236a.f386232w;
                if (snsTimelineVideoView != null && snsTimelineVideoView.t()) {
                    this.f386236a.f386232w.C();
                }
            } else {
                this.f386236a.f386224o.f158536g.setShouldPlayWhenPrepared(false);
                SnsAdTimelineVideoView snsAdTimelineVideoView = this.f386236a.f386224o.f158536g;
                snsAdTimelineVideoView.getClass();
                SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView");
                m2.j("MicroMsg.SnsAdTimelineVideoView", "pause", null);
                snsAdTimelineVideoView.r();
                SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView");
            }
            SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return;
        }
        r rVar = (r) zVar;
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        g3 g3Var = (g3) rVar.f418512l;
        if (g3Var.getValue() != wz3.e.f418370f) {
            g3Var.i(wz3.e.f418369e);
            i iVar = rVar.f418519s;
            if (iVar != null) {
                SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureLogic");
                try {
                    xz3.g gVar = iVar.f428537b;
                    if (gVar != null) {
                        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                        m2.j(gVar.j(), "pausePlay", null);
                        gVar.z();
                        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                    }
                } catch (Throwable th6) {
                    p.c("AdBreakFrameGestureLogic", th6);
                }
                SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureLogic");
            }
        }
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
    }

    /* JADX WARN: Removed duplicated region for block: B:423:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(com.tencent.mm.plugin.sns.storage.SnsInfo r27, com.tencent.mm.plugin.sns.model.i1 r28, wq4.q84 r29, com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView r30, com.tencent.mm.storage.w6 r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1871
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vu3.f.i(com.tencent.mm.plugin.sns.storage.SnsInfo, com.tencent.mm.plugin.sns.model.i1, wq4.q84, com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView, com.tencent.mm.storage.w6):void");
    }

    public void j(boolean z16) {
        z zVar;
        f9 f9Var;
        SnsAdTimelineVideoView snsAdTimelineVideoView;
        SnsMethodCalculate.markStartTimeMs("restartPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        SnsInfo snsInfo = this.f386238c;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("restartPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return;
        }
        if (snsInfo.isAdForbidAutoPlay()) {
            m2.j("FullCardAdWrapper", "restartPlay, forbidAutoPlay=true", null);
            SnsMethodCalculate.markEndTimeMs("restartPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return;
        }
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f386238c)) {
            SnsMethodCalculate.markEndTimeMs("restartPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return;
        }
        SnsInfo snsInfo2 = this.f386238c;
        if (snsInfo2 == null || (!(snsInfo2.isBreakFrameAd() || this.f386238c.isAdIpInteractVideo() || this.f386238c.isSolidBreakFrameAd()) || (zVar = this.f386242g) == null)) {
            m2.j("FullCardAdWrapper", "restartPlay, onlineVideo=" + z16, null);
            if (z16) {
                SnsTimelineVideoView snsTimelineVideoView = this.f386236a.f386232w;
                if (snsTimelineVideoView != null) {
                    snsTimelineVideoView.J(0, true);
                }
            } else {
                this.f386236a.f386224o.f158536g.v();
            }
            SnsMethodCalculate.markEndTimeMs("restartPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return;
        }
        r rVar = (r) zVar;
        rVar.getClass();
        SnsMethodCalculate.markStartTimeMs("restartPlay", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        d dVarE = rVar.e();
        if (dVarE != null && (f9Var = dVarE.f386224o) != null && (snsAdTimelineVideoView = f9Var.f158536g) != null) {
            snsAdTimelineVideoView.v();
        }
        SnsMethodCalculate.markEndTimeMs("restartPlay", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        SnsMethodCalculate.markEndTimeMs("restartPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
    }

    public void k(View view, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("setViewLayoutParams", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && (layoutParams.width != i16 || layoutParams.height != i17)) {
            layoutParams.width = i16;
            layoutParams.height = i17;
            view.setLayoutParams(layoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("setViewLayoutParams", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
    }

    public void l(boolean z16) {
        z zVar;
        int i16;
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        SnsInfo snsInfo = this.f386238c;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return;
        }
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(snsInfo)) {
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("notifyPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        if (!this.f386238c.isAdForbidAutoPlay() && ((i16 = this.f386236a.T.f386201a) == 1 || i16 == 2)) {
            z2.f313937a.h(this.f386238c);
        }
        SnsMethodCalculate.markEndTimeMs("notifyPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
        SnsInfo snsInfo2 = this.f386238c;
        if (snsInfo2 != null && ((snsInfo2.isBreakFrameAd() || this.f386238c.isAdIpInteractVideo() || this.f386238c.isSolidBreakFrameAd()) && (zVar = this.f386242g) != null)) {
            r rVar = (r) zVar;
            rVar.getClass();
            SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
            ((g3) rVar.f418512l).i(wz3.e.f418368d);
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            return;
        }
        m2.j("FullCardAdWrapper", "startPlay, onlineVideo=" + z16, null);
        if (z16) {
            SnsTimelineVideoView snsTimelineVideoView = this.f386236a.f386232w;
            if (snsTimelineVideoView != null) {
                if (snsTimelineVideoView.t() || this.f386236a.f386232w.c0()) {
                    m2.j("FullCardAdWrapper", "onlineVideo, resumePlay, hash=" + hashCode(), null);
                    this.f386236a.f386232w.H();
                } else {
                    m2.j("FullCardAdWrapper", "onlineVideo, onResume, hash=" + hashCode(), null);
                    this.f386236a.f386232w.z();
                }
            }
        } else {
            this.f386236a.f386224o.f158536g.setShouldPlayWhenPrepared(true);
            this.f386236a.f386224o.f158536g.m();
        }
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
    }
}

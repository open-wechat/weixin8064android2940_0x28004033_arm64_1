package ks3;

import android.view.Surface;
import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.pluginsdk.ui.tools.s3;
import com.tencent.mm.pluginsdk.ui.tools.t3;
import com.tencent.mm.pluginsdk.ui.tools.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class n implements ITPPlayerListener.IOnStateChangeListener, ITPPlayerListener.IOnErrorListener, ITPPlayerListener.IOnPreparedListener, ITPPlayerListener.IOnCompletionListener, ITPPlayerListener.IOnSeekCompleteListener, ITPPlayerListener.IOnInfoListener, ITPPlayerListener.IOnVideoSizeChangedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdThumbPlayerVideoView f293985d;

    public n(AdThumbPlayerVideoView adThumbPlayerVideoView) {
        this.f293985d = adThumbPlayerVideoView;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public void onCompletion(ITPPlayer player) {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
        kotlin.jvm.internal.o.g(player, "player");
        AdThumbPlayerVideoView adThumbPlayerVideoView = this.f293985d;
        m2.j(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "onCompletion", null);
        SnsMethodCalculate.markStartTimeMs("access$stopProgress", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        adThumbPlayerVideoView.u();
        SnsMethodCalculate.markEndTimeMs("access$stopProgress", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        AdThumbPlayerVideoView.o(adThumbPlayerVideoView, g.f293976d);
        r3 r3VarB = AdThumbPlayerVideoView.k(adThumbPlayerVideoView).b();
        if (r3VarB != null) {
            r3VarB.onCompletion();
        }
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public void onError(ITPPlayer iTPPlayer, int i16, int i17, long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
        AdThumbPlayerVideoView adThumbPlayerVideoView = this.f293985d;
        m2.e(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "onError: type=" + i16 + ", code=" + i17 + ", " + j16 + ", " + j17, null);
        AdThumbPlayerVideoView.o(adThumbPlayerVideoView, new h(i17));
        SnsMethodCalculate.markStartTimeMs("access$release", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        adThumbPlayerVideoView.q();
        SnsMethodCalculate.markEndTimeMs("access$release", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        r3 r3VarB = AdThumbPlayerVideoView.k(adThumbPlayerVideoView).b();
        if (r3VarB != null) {
            r3VarB.onError(i17, i16);
        }
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
        AdThumbPlayerVideoView adThumbPlayerVideoView = this.f293985d;
        if (i16 == 3) {
            s3 s3VarA = AdThumbPlayerVideoView.k(adThumbPlayerVideoView).a();
            if (s3VarA != null) {
                s3VarA.k(3, 0);
            }
        } else if (i16 == 150) {
            m2.j(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "loop start", null);
            adThumbPlayerVideoView.getLoopStartCallback();
        } else if (i16 == 1006) {
            m2.j(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "download progress updated", null);
        } else if (i16 == 1014) {
            m2.j(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "player stopped", null);
        } else if (i16 == 105) {
            m2.j(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "first audio frame rendered", null);
        } else if (i16 == 106) {
            m2.j(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "first video frame rendered", null);
            SnsMethodCalculate.markStartTimeMs("access$tryNotifyFirstFrameRendered", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            SnsMethodCalculate.markStartTimeMs("tryNotifyFirstFrameRendered", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            d dVar = adThumbPlayerVideoView.f153300q;
            dVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getFirstFrameRendered", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
            v3 v3Var = dVar.f293972b;
            SnsMethodCalculate.markEndTimeMs("getFirstFrameRendered", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
            if (v3Var != null) {
                m2.j(adThumbPlayerVideoView.f153294h, "notify onTextureUpdate", null);
                v3Var.q();
                SnsMethodCalculate.markStartTimeMs("setFirstFrameRendered", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
                dVar.f293972b = null;
                SnsMethodCalculate.markEndTimeMs("setFirstFrameRendered", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
            }
            if (!adThumbPlayerVideoView.f153302s) {
                adThumbPlayerVideoView.f153302s = true;
                SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
                Iterator it = adThumbPlayerVideoView.G.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$tryNotifyFirstFrameRendered$2");
                    c74.d report = (c74.d) next;
                    SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$tryNotifyFirstFrameRendered$2");
                    kotlin.jvm.internal.o.g(report, "$this$report");
                    report.w();
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$tryNotifyFirstFrameRendered$2");
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$tryNotifyFirstFrameRendered$2");
                }
                SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            }
            adThumbPlayerVideoView.t();
            SnsMethodCalculate.markEndTimeMs("tryNotifyFirstFrameRendered", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            SnsMethodCalculate.markEndTimeMs("access$tryNotifyFirstFrameRendered", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        } else if (i16 == 200) {
            int i17 = AdThumbPlayerVideoView.I;
            SnsMethodCalculate.markStartTimeMs("access$getSeekTime$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            long j18 = adThumbPlayerVideoView.f153303t;
            SnsMethodCalculate.markEndTimeMs("access$getSeekTime$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis() - j18;
            boolean z17 = jCurrentTimeMillis <= 300;
            AdThumbPlayerVideoView.n(adThumbPlayerVideoView);
            if (z17) {
                i iVar = new i(adThumbPlayerVideoView);
                SnsMethodCalculate.markStartTimeMs("access$setDelayBufferingAction$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
                adThumbPlayerVideoView.f153308y = iVar;
                SnsMethodCalculate.markEndTimeMs("access$setDelayBufferingAction$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
                adThumbPlayerVideoView.postDelayed(AdThumbPlayerVideoView.l(adThumbPlayerVideoView), 300 - jCurrentTimeMillis);
            } else {
                s3 s3VarA2 = AdThumbPlayerVideoView.k(adThumbPlayerVideoView).a();
                if (s3VarA2 != null) {
                    s3VarA2.k(701, 0);
                }
            }
            AdThumbPlayerVideoView.o(adThumbPlayerVideoView, j.f293979d);
        } else if (i16 != 201) {
            m2.j(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "unhandled event: what=" + i16 + ", (" + j16 + ", " + j17 + ')', null);
        } else {
            AdThumbPlayerVideoView.n(adThumbPlayerVideoView);
            Objects.toString(AdThumbPlayerVideoView.l(adThumbPlayerVideoView));
            if (AdThumbPlayerVideoView.l(adThumbPlayerVideoView) != null) {
                adThumbPlayerVideoView.removeCallbacks(AdThumbPlayerVideoView.l(adThumbPlayerVideoView));
                SnsMethodCalculate.markStartTimeMs("access$setDelayBufferingAction$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
                adThumbPlayerVideoView.f153308y = null;
                SnsMethodCalculate.markEndTimeMs("access$setDelayBufferingAction$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            } else {
                s3 s3VarA3 = AdThumbPlayerVideoView.k(adThumbPlayerVideoView).a();
                if (s3VarA3 != null) {
                    s3VarA3.k(702, 0);
                }
            }
            AdThumbPlayerVideoView.o(adThumbPlayerVideoView, k.f293980d);
        }
        AdThumbPlayerVideoView.o(adThumbPlayerVideoView, new l(i16, j16, j17));
        SnsMethodCalculate.markEndTimeMs("onInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public void onPrepared(ITPPlayer iTPPlayer) {
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
        AdThumbPlayerVideoView adThumbPlayerVideoView = this.f293985d;
        m2.j(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "onPrepared", null);
        if (iTPPlayer != null) {
            int iLongValue = (int) Long.valueOf(iTPPlayer.getPropertyLong(205)).longValue();
            SnsMethodCalculate.markStartTimeMs("access$setFixRotation$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            adThumbPlayerVideoView.C = iLongValue;
            SnsMethodCalculate.markEndTimeMs("access$setFixRotation$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        }
        SnsMethodCalculate.markStartTimeMs("access$getSurfaceListener$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        SnsMethodCalculate.markEndTimeMs("access$getSurfaceListener$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        o oVar = adThumbPlayerVideoView.f153301r;
        oVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getSurface", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        Surface surface = oVar.f293987e;
        SnsMethodCalculate.markEndTimeMs("getSurface", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        if (surface != null && iTPPlayer != null) {
            iTPPlayer.setSurface(surface, 1);
        }
        r3 r3VarB = AdThumbPlayerVideoView.k(adThumbPlayerVideoView).b();
        if (r3VarB != null) {
            r3VarB.onPrepared();
        }
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        SnsMethodCalculate.markStartTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
        AdThumbPlayerVideoView adThumbPlayerVideoView = this.f293985d;
        m2.j(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "onSeekComplete: shouldPlay=" + AdThumbPlayerVideoView.m(adThumbPlayerVideoView) + ", isPlaying=" + adThumbPlayerVideoView.isPlaying(), null);
        if (AdThumbPlayerVideoView.m(adThumbPlayerVideoView)) {
            adThumbPlayerVideoView.start();
        }
        AdThumbPlayerVideoView.o(adThumbPlayerVideoView, m.f293984d);
        d dVarK = AdThumbPlayerVideoView.k(adThumbPlayerVideoView);
        dVarK.getClass();
        SnsMethodCalculate.markStartTimeMs("getSeekCompletion", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        t3 t3Var = dVarK.f293975e;
        SnsMethodCalculate.markEndTimeMs("getSeekCompletion", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        if (t3Var != null) {
            t3Var.r(AdThumbPlayerVideoView.m(adThumbPlayerVideoView));
        }
        SnsMethodCalculate.markStartTimeMs("access$setShouldPlayAfterSeek$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        adThumbPlayerVideoView.f153297n = false;
        SnsMethodCalculate.markEndTimeMs("access$setShouldPlayAfterSeek$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        SnsMethodCalculate.markEndTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public void onStateChange(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onStateChange", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
        AdThumbPlayerVideoView adThumbPlayerVideoView = this.f293985d;
        m2.j(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "preState=" + i16 + ", curState=" + i17, null);
        SnsMethodCalculate.markStartTimeMs("access$setState$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        adThumbPlayerVideoView.f153304u = i17;
        SnsMethodCalculate.markEndTimeMs("access$setState$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        SnsMethodCalculate.markEndTimeMs("onStateChange", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnVideoSizeChangedListener
    public void onVideoSizeChanged(ITPPlayer iTPPlayer, long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("onVideoSizeChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
        AdThumbPlayerVideoView adThumbPlayerVideoView = this.f293985d;
        m2.j(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "onVideoSizeChanged: " + j16 + " x " + j17, null);
        int i16 = (int) j16;
        int i17 = (int) j17;
        adThumbPlayerVideoView.getClass();
        SnsMethodCalculate.markStartTimeMs("setVideoSize", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        m2.j(adThumbPlayerVideoView.f153294h, "setVideoSize: videoWidth=" + adThumbPlayerVideoView.f153307x + ", videoHeight=" + adThumbPlayerVideoView.f153306w + ", width=" + i16 + ", height=" + i17, null);
        if (adThumbPlayerVideoView.f153307x != i16 || adThumbPlayerVideoView.f153306w != i17) {
            adThumbPlayerVideoView.f153307x = i16;
            adThumbPlayerVideoView.f153306w = i17;
            adThumbPlayerVideoView.s();
            adThumbPlayerVideoView.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("setVideoSize", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        r3 r3VarB = AdThumbPlayerVideoView.k(adThumbPlayerVideoView).b();
        if (r3VarB != null) {
            r3VarB.R4(i16, i17);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoSizeChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners");
    }
}

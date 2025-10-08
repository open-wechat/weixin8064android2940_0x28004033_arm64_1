package av3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import mt3.a1;
import pw3.x0;

/* loaded from: classes4.dex */
public class e implements OnlineVideoView.IVideoViewCallbackEx {

    /* renamed from: a */
    public final SnsInfo f9645a;

    /* renamed from: b */
    public final Reference f9646b;

    /* renamed from: c */
    public final Reference f9647c;

    /* renamed from: d */
    public final int f9648d;

    /* renamed from: e */
    public c f9649e = null;

    /* renamed from: f */
    public a f9650f = null;

    public e(SnsInfo snsInfo, OnlineVideoView onlineVideoView, a1 a1Var, int i16) {
        this.f9645a = snsInfo;
        this.f9646b = new WeakReference(onlineVideoView);
        this.f9647c = new WeakReference(a1Var);
        this.f9648d = i16;
    }

    public static String b(int i16) {
        SnsMethodCalculate.markStartTimeMs("toItemString", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
        if (i16 == 1) {
            SnsMethodCalculate.markEndTimeMs("toItemString", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
            return "normal time line item";
        }
        if (i16 == 3) {
            SnsMethodCalculate.markEndTimeMs("toItemString", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
            return "base card time line item";
        }
        if (i16 != 4) {
            SnsMethodCalculate.markEndTimeMs("toItemString", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
            return "";
        }
        SnsMethodCalculate.markEndTimeMs("toItemString", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
        return "grid card time line item";
    }

    public final void a(b bVar, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onCallbackListener", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
        c cVar = this.f9649e;
        OnlineVideoView onlineVideoView = (OnlineVideoView) this.f9646b.get();
        if (cVar != null && onlineVideoView != null) {
            cVar.a(onlineVideoView, bVar, i16, i17);
        }
        SnsMethodCalculate.markEndTimeMs("onCallbackListener", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void c(int i16) {
        SnsInfo snsInfo;
        SnsMethodCalculate.markStartTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
        a1 a1Var = (a1) this.f9647c.get();
        OnlineVideoView onlineVideoView = (OnlineVideoView) this.f9646b.get();
        if (onlineVideoView != null && (snsInfo = this.f9645a) != null && a1Var != null) {
            long j16 = i16;
            long duration = onlineVideoView.getDuration();
            SnsMethodCalculate.markStartTimeMs("doOnlineVideoPlaying", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
            long j17 = snsInfo.field_snsId;
            if (snsInfo.isAd()) {
                a1Var.v(snsInfo.field_snsId);
                a1Var.y(snsInfo.field_snsId, j16);
                if (!a1Var.o(j17)) {
                    boolean z16 = x8.f182599a;
                    a1Var.A(j17, SystemClock.elapsedRealtime());
                    a1Var.B(j17, (int) (duration / 1000), true);
                    a1Var.d(j17, j17);
                    x0.t0(j17);
                }
                SnsMethodCalculate.markEndTimeMs("doOnlineVideoPlaying", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
            } else {
                m2.s("SnsAd.OnlineAdVideoCallback", "doOnlinePlayerPlaying, the info is not Ad, snsId=" + x0.t0(j17), null);
                SnsMethodCalculate.markEndTimeMs("doOnlineVideoPlaying", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
            }
        }
        a(b.f9640e, 0, i16);
        SnsMethodCalculate.markEndTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
        b(this.f9648d);
        a(b.f9639d, i16 * 1000, 0);
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void onCompletion() {
        boolean zA;
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
        b(this.f9648d);
        a1 a1Var = (a1) this.f9647c.get();
        OnlineVideoView onlineVideoView = (OnlineVideoView) this.f9646b.get();
        SnsMethodCalculate.markStartTimeMs("doOnlineVideoCompletion", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
        SnsInfo snsInfo = this.f9645a;
        if (snsInfo == null || a1Var == null) {
            SnsMethodCalculate.markEndTimeMs("doOnlineVideoCompletion", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
        } else {
            long j16 = snsInfo.field_snsId;
            x0.t0(j16);
            if (snsInfo.isAd()) {
                a1Var.b(j16);
                SnsMethodCalculate.markEndTimeMs("doOnlineVideoCompletion", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
            } else {
                m2.e("SnsAd.OnlineAdVideoCallback", "online player completion, !isAd,  snsId=" + x0.t0(j16), null);
                SnsMethodCalculate.markEndTimeMs("doOnlineVideoCompletion", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
            }
        }
        if (onlineVideoView != null) {
            SnsMethodCalculate.markStartTimeMs("shouldLoopPlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
            a aVar = this.f9650f;
            if (aVar == null) {
                SnsMethodCalculate.markEndTimeMs("shouldLoopPlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
                zA = true;
            } else {
                zA = aVar.a();
                SnsMethodCalculate.markEndTimeMs("shouldLoopPlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
            }
            if (zA) {
                onlineVideoView.J(0, true);
            }
        }
        a(b.f9642g, 0, 0);
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallbackEx
    public void onPause() {
        SnsInfo snsInfo;
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
        a1 a1Var = (a1) this.f9647c.get();
        if (a1Var != null && (snsInfo = this.f9645a) != null) {
            a1Var.s(snsInfo.field_snsId);
        }
        a(b.f9641f, 0, 0);
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
    }
}

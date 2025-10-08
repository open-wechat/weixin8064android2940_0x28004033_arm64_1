package av3;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Map;
import n04.b0;

/* loaded from: classes4.dex */
public class i {

    /* renamed from: b */
    public String f9670b;

    /* renamed from: a */
    public final Map f9669a = new ArrayMap();

    /* renamed from: c */
    public boolean f9671c = true;

    /* renamed from: d */
    public long f9672d = 0;

    public OnlineVideoView a(Context context, String str) {
        SnsMethodCalculate.markStartTimeMs("getVideoViewWithMediaId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        Map map = this.f9669a;
        if (map == null) {
            m2.s("VideoViewManager", "are you sure? the map is null? I don't think the statement can reach!!", null);
            SnsMethodCalculate.markEndTimeMs("getVideoViewWithMediaId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            return null;
        }
        try {
            OnlineVideoView onlineVideoView = (OnlineVideoView) ((ArrayMap) map).get(str);
            SnsMethodCalculate.markStartTimeMs("shouldUseNewVideoView", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            boolean z16 = onlineVideoView == null || b(onlineVideoView);
            SnsMethodCalculate.markEndTimeMs("shouldUseNewVideoView", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            if (z16) {
                SnsMethodCalculate.markStartTimeMs("onNewVideoView", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
                SnsTimelineVideoView snsTimelineVideoView = new SnsTimelineVideoView(context, true);
                snsTimelineVideoView.setShowLoadingDelayTime(this.f9672d);
                snsTimelineVideoView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                SnsMethodCalculate.markEndTimeMs("onNewVideoView", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
                onlineVideoView = snsTimelineVideoView;
            }
            SnsMethodCalculate.markEndTimeMs("getVideoViewWithMediaId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            return onlineVideoView;
        } catch (Throwable unused) {
            m2.e("VideoViewManager", "getVideoViewWithMediaId has something wrong!", null);
            SnsMethodCalculate.markEndTimeMs("getVideoViewWithMediaId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            return null;
        }
    }

    public boolean b(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("isVideoViewDestroyed", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        if (!(onlineVideoView instanceof SnsTimelineVideoView)) {
            m2.s("VideoViewManager", "the video view is not SnsTimelineVideoView", null);
            SnsMethodCalculate.markEndTimeMs("isVideoViewDestroyed", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            return true;
        }
        SnsTimelineVideoView snsTimelineVideoView = (SnsTimelineVideoView) onlineVideoView;
        if (!snsTimelineVideoView.f160779i2 && !snsTimelineVideoView.f160777g2 && !snsTimelineVideoView.F1) {
            SnsMethodCalculate.markEndTimeMs("isVideoViewDestroyed", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            return false;
        }
        m2.j("VideoViewManager", "the video view is destroyed", null);
        SnsMethodCalculate.markEndTimeMs("isVideoViewDestroyed", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        return true;
    }

    public void c(OnlineVideoView onlineVideoView) {
        OnlineVideoView onlineVideoView2;
        SnsMethodCalculate.markStartTimeMs("pauseOthers", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        Map map = this.f9669a;
        if (map == null) {
            SnsMethodCalculate.markEndTimeMs("pauseOthers", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            return;
        }
        for (Map.Entry entry : ((ArrayMap) map).entrySet()) {
            if (entry != null && entry.getValue() != null && (onlineVideoView2 = (OnlineVideoView) entry.getValue()) != onlineVideoView) {
                onlineVideoView2.C();
            }
        }
        SnsMethodCalculate.markEndTimeMs("pauseOthers", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
    }

    public void d() {
        OnlineVideoView onlineVideoView;
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        Map map = this.f9669a;
        String str = this.f9670b;
        try {
            if (!TextUtils.isEmpty(str) && map != null && (onlineVideoView = (OnlineVideoView) ((ArrayMap) map).get(str)) != null) {
                onlineVideoView.C();
            }
        } catch (Throwable unused) {
            m2.e("VideoViewManager", "pausePlay has something wrong!", null);
        }
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("removeDestroyed", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        Map map = this.f9669a;
        if (map == null) {
            SnsMethodCalculate.markEndTimeMs("removeDestroyed", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            return;
        }
        Iterator it = ((ArrayMap) map).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry != null && b((OnlineVideoView) entry.getValue())) {
                it.remove();
            }
        }
        SnsMethodCalculate.markEndTimeMs("removeDestroyed", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
    }

    public void f(OnlineVideoView onlineVideoView, String str) {
        boolean zC0;
        SnsMethodCalculate.markStartTimeMs("resumePlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        try {
            boolean z16 = !this.f9671c || (str != null && str.equals(this.f9670b));
            if (onlineVideoView == null || !z16) {
                m2.j("VideoViewManager", "the media is is not same as the current one!!!", null);
            } else {
                SnsMethodCalculate.markStartTimeMs("isVideoViewPause", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
                if (onlineVideoView instanceof SnsTimelineVideoView) {
                    zC0 = ((SnsTimelineVideoView) onlineVideoView).c0();
                    SnsMethodCalculate.markEndTimeMs("isVideoViewPause", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
                } else {
                    SnsMethodCalculate.markEndTimeMs("isVideoViewPause", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
                    zC0 = false;
                }
                if (zC0) {
                    if (onlineVideoView.getDuration() - onlineVideoView.getCurrentPosition() < 500) {
                        m2.j("VideoViewManager", "the current position is too near to end of the video!!", null);
                        onlineVideoView.J(0, true);
                    } else {
                        onlineVideoView.H();
                    }
                }
            }
        } catch (Throwable unused) {
            m2.e("VideoViewManager", "resumePlay has something wrong!", null);
        }
        SnsMethodCalculate.markEndTimeMs("resumePlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
    }

    public void g(OnlineVideoView onlineVideoView, String str) {
        SnsMethodCalculate.markStartTimeMs("seekPlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        try {
            Map map = this.f9669a;
            if (map == null || str == null || ((OnlineVideoView) ((ArrayMap) map).get(str)) != onlineVideoView || onlineVideoView == null || b(onlineVideoView)) {
                onlineVideoView = null;
            }
            if (onlineVideoView != null) {
                onlineVideoView.J(0, true);
                onlineVideoView.setTag(R.id.n33, 1);
            } else {
                m2.j("VideoViewManager", "the media is is not same as the current one, or the view is destroyed!!!", null);
            }
        } catch (Throwable unused) {
            m2.s("VideoViewManager", "seekPlay has something wrong!", null);
        }
        SnsMethodCalculate.markEndTimeMs("seekPlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
    }

    public void h(OnlineVideoView onlineVideoView, b0 b0Var, String str, String str2, int i16) {
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        if (onlineVideoView == null || b0Var == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            return;
        }
        try {
            onlineVideoView.setVisibility(0);
            if (this.f9671c) {
                c(onlineVideoView);
            }
            e();
            onlineVideoView.M(b0Var.f307991a, b0Var.f307992b, b0Var.f307993c);
            onlineVideoView.u(false);
            onlineVideoView.setMute(true);
            onlineVideoView.A(i16);
            Map map = this.f9669a;
            if (map != null) {
                ((ArrayMap) map).put(str2, onlineVideoView);
            }
            ((ArrayMap) map).size();
            if (this.f9671c) {
                this.f9670b = str2;
            }
        } catch (Throwable unused) {
            m2.e("VideoViewManager", "startPlay has something wrong!", null);
        }
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
    }

    public void i() {
        Map map;
        SnsMethodCalculate.markStartTimeMs("stopAll", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        try {
            map = this.f9669a;
        } catch (Throwable unused) {
            m2.e("VideoViewManager", "stopAll has something wrong!", null);
        }
        if (map == null) {
            SnsMethodCalculate.markEndTimeMs("stopAll", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            return;
        }
        for (Map.Entry entry : ((ArrayMap) map).entrySet()) {
            if (entry != null && entry.getValue() != null) {
                OnlineVideoView onlineVideoView = (OnlineVideoView) entry.getValue();
                if (onlineVideoView instanceof SnsTimelineVideoView) {
                    ((SnsTimelineVideoView) onlineVideoView).d0();
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("stopAll", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
    }
}

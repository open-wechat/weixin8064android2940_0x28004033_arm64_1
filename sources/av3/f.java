package av3;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import bv3.y0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f9651a;

    /* renamed from: b, reason: collision with root package name */
    public ViewGroup f9652b;

    /* renamed from: c, reason: collision with root package name */
    public TimeLineObject f9653c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9654d;

    public f(String str) {
        this.f9651a = TextUtils.isEmpty(str) ? "OnlineVideoChecker" : str;
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("checkAndRemoveOnlineViewIfNeeded", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoChecker");
        ViewGroup viewGroup = this.f9652b;
        String str = this.f9651a;
        if (viewGroup == null) {
            m2.e(str, "OnlineVideoChecker: the container is null", null);
            SnsMethodCalculate.markEndTimeMs("checkAndRemoveOnlineViewIfNeeded", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoChecker");
            return;
        }
        TimeLineObject timeLineObject = this.f9653c;
        if (timeLineObject == null) {
            m2.e(str, "OnlineVideoChecker: the timeline object is null", null);
            SnsMethodCalculate.markEndTimeMs("checkAndRemoveOnlineViewIfNeeded", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoChecker");
        } else {
            try {
                b(viewGroup, timeLineObject, this.f9654d);
            } catch (Throwable unused) {
            }
            SnsMethodCalculate.markEndTimeMs("checkAndRemoveOnlineViewIfNeeded", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoChecker");
        }
    }

    public final void b(ViewGroup viewGroup, TimeLineObject timeLineObject, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("checkAndRemoveOnlineViewIfNeeded", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoChecker");
        boolean zE = y0.e(viewGroup);
        String str = this.f9651a;
        if (!zE) {
            m2.j(str, "OnlineVideoChecker: there is no child video view in container!!", null);
        } else if (z16) {
            View childAt = viewGroup.getChildAt(0);
            if ((childAt instanceof SnsTimelineVideoView) && !x8.D0(((SnsTimelineVideoView) childAt).f160774d2, timeLineObject.Id)) {
                m2.j(str, "OnlineVideoChecker: the online video container has child, but the time line id is different!!", null);
                y0.c(viewGroup);
            }
        } else {
            m2.j(str, "OnlineVideoChecker: it doesn't use online video container!!", null);
            y0.c(viewGroup);
        }
        SnsMethodCalculate.markEndTimeMs("checkAndRemoveOnlineViewIfNeeded", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoChecker");
    }

    public f c(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("container", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoChecker");
        this.f9652b = viewGroup;
        SnsMethodCalculate.markEndTimeMs("container", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoChecker");
        return this;
    }

    public f d(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("timeLineObject", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoChecker");
        this.f9653c = timeLineObject;
        SnsMethodCalculate.markEndTimeMs("timeLineObject", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoChecker");
        return this;
    }

    public f e(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("useOnlineVideo", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoChecker");
        this.f9654d = z16;
        SnsMethodCalculate.markEndTimeMs("useOnlineVideo", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoChecker");
        return this;
    }
}

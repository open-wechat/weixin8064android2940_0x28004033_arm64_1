package av3;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import bv3.y0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import n04.e0;
import wq4.q84;

/* loaded from: classes4.dex */
public class g {

    /* renamed from: a */
    public final String f9655a;

    /* renamed from: b */
    public ViewGroup f9656b;

    /* renamed from: c */
    public TimeLineObject f9657c;

    /* renamed from: d */
    public q84 f9658d;

    /* renamed from: e */
    public String f9659e;

    public g(String str) {
        this.f9655a = TextUtils.isEmpty(str) ? "OnlineVideoLayoutBuilder" : str;
    }

    public final void a() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("doLayout", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
        q84 q84Var = this.f9658d;
        String str = this.f9655a;
        if (q84Var == null) {
            m2.e(str, "OnlineVideoLayoutBuilder: the media object is null", null);
            z16 = false;
        } else {
            z16 = true;
        }
        if (this.f9657c == null) {
            m2.e(str, "OnlineVideoLayoutBuilder: the time line object is null", null);
            z16 = false;
        }
        if (this.f9656b == null) {
            m2.e(str, "OnlineVideoLayoutBuilder: the video container is null", null);
            z16 = false;
        }
        if (TextUtils.isEmpty(this.f9659e)) {
            m2.e(str, "OnlineVideoLayoutBuilder: the sns local id is empty", null);
            z16 = false;
        }
        if (z16) {
            q84 q84Var2 = this.f9658d;
            TimeLineObject timeLineObject = this.f9657c;
            ViewGroup viewGroup = this.f9656b;
            String str2 = this.f9659e;
            SnsMethodCalculate.markStartTimeMs("layout", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
            String str3 = timeLineObject.Id;
            boolean zF = e0.d().f(str3);
            SnsTimelineVideoView snsTimelineVideoViewB = e0.d().b(str3);
            if (y0.e(viewGroup)) {
                View childAt = viewGroup.getChildAt(0);
                if ((childAt instanceof SnsTimelineVideoView) && !x8.D0(str3, ((SnsTimelineVideoView) childAt).f160774d2)) {
                    m2.s(str, "the obj id is not equal, remove child!!!!", null);
                    y0.c(viewGroup);
                }
            }
            if (snsTimelineVideoViewB == null) {
                m2.s(str, "the item is  null!!!!", null);
            } else {
                snsTimelineVideoViewB.M(q84Var2, str2, timeLineObject.CreateTime);
            }
            if (snsTimelineVideoViewB != null && !y0.e(viewGroup)) {
                m2.s(str, "the videoView is not null, the container is empty", null);
                y0.h(snsTimelineVideoViewB);
                y0.n(snsTimelineVideoViewB, -1, -1);
                y0.o(snsTimelineVideoViewB, true);
                snsTimelineVideoViewB.setVideoScaleType(k1.COVER);
                y0.b(viewGroup, snsTimelineVideoViewB, 0);
            } else if (zF && y0.e(viewGroup) && !e0.d().e(str3)) {
                m2.s(str, "the container is not empty, the state is invalid", null);
                y0.c(viewGroup);
            }
            SnsMethodCalculate.markEndTimeMs("layout", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
        }
        SnsMethodCalculate.markEndTimeMs("doLayout", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
    }
}

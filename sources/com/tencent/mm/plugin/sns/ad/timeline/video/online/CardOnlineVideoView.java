package com.tencent.mm.plugin.sns.ad.timeline.video.online;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import av3.d;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import rd5.t0;
import t64.k;
import t64.u;

/* loaded from: classes4.dex */
public class CardOnlineVideoView extends OnlineVideoView {

    /* renamed from: b2, reason: collision with root package name */
    public String f153494b2;

    /* renamed from: c2, reason: collision with root package name */
    public volatile int f153495c2;

    /* renamed from: d2, reason: collision with root package name */
    public View f153496d2;

    public CardOnlineVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f153495c2 = 0;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        this.f153496d2 = findViewById(R.id.f43707p13);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView
    public void H() {
        SnsMethodCalculate.markStartTimeMs("resumePlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        this.f153495c2 = 1;
        super.H();
        Y();
        R(true);
        SnsMethodCalculate.markEndTimeMs("resumePlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
    }

    public void Y() {
        SnsMethodCalculate.markStartTimeMs("hidePlayBtn", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        View view = this.f153496d2;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/video/online/CardOnlineVideoView", "hidePlayBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/video/online/CardOnlineVideoView", "hidePlayBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("hidePlayBtn", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
    }

    public String getMediaId() {
        SnsMethodCalculate.markStartTimeMs("getMediaId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        String str = this.f153494b2;
        SnsMethodCalculate.markEndTimeMs("getMediaId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        return str;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        super.onAttachedToWindow();
        hashCode();
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        super.onDetachedFromWindow();
        hashCode();
        SnsMethodCalculate.markStartTimeMs("asyncStop", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        hashCode();
        this.f153494b2 = "";
        if (this.f153495c2 == 2 || this.f153495c2 == 0) {
            SnsMethodCalculate.markEndTimeMs("asyncStop", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        } else {
            u uVar = this.f156712r1;
            if (uVar != null) {
                ((k) uVar).p();
                this.f156712r1 = null;
            }
            if (this.G != null) {
                this.G.p();
                this.G.d();
                this.G = null;
            }
            q();
            this.f153495c2 = 2;
            ((t0) t0.f344539d).g(new d(this));
            SnsMethodCalculate.markEndTimeMs("asyncStop", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        }
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
    }

    public void setMediaId(String str) {
        SnsMethodCalculate.markStartTimeMs("setMediaId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        this.f153494b2 = str;
        SnsMethodCalculate.markEndTimeMs("setMediaId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView
    public void y() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        hashCode();
        super.y();
        this.f153495c2 = 0;
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView
    public void z() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        this.f153495c2 = 1;
        Y();
        super.z();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
    }

    public CardOnlineVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f153495c2 = 0;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
        this.f153496d2 = findViewById(R.id.f43707p13);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView");
    }
}

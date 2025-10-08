package com.tencent.mm.plugin.sns.ui.widget;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(SnsAdBreakFrameVideoView snsAdBreakFrameVideoView) {
        super(0);
        this.f161407d = snsAdBreakFrameVideoView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$mBreakThumbView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$mBreakThumbView$2");
        ImageView imageView = (ImageView) this.f161407d.findViewById(R.id.twg);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$mBreakThumbView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$mBreakThumbView$2");
        return imageView;
    }
}

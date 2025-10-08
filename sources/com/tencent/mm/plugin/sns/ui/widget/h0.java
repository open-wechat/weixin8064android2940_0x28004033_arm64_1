package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161288d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(SnsAdBreakFrameVideoView snsAdBreakFrameVideoView) {
        super(1);
        this.f161288d = snsAdBreakFrameVideoView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$stop$1");
        View it = (View) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$stop$1");
        kotlin.jvm.internal.o.g(it, "it");
        this.f161288d.removeView(it);
        Boolean bool = Boolean.TRUE;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$stop$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$stop$1");
        return bool;
    }
}

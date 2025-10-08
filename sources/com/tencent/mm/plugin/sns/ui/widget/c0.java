package com.tencent.mm.plugin.sns.ui.widget;

import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161239d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f161240e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(SnsAdBreakFrameVideoView snsAdBreakFrameVideoView, ViewGroup.LayoutParams layoutParams) {
        super(0);
        this.f161239d = snsAdBreakFrameVideoView;
        this.f161240e = layoutParams;
    }

    @Override // di5.a
    public Object invoke() {
        Object objM311constructorimpl;
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$setThumbViewLayoutParams$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$setThumbViewLayoutParams$1");
        SnsAdBreakFrameVideoView snsAdBreakFrameVideoView = this.f161239d;
        ViewGroup.LayoutParams layoutParams = this.f161240e;
        try {
            Result.Companion companion = Result.INSTANCE;
            snsAdBreakFrameVideoView.getMBreakThumbView().setLayoutParams(layoutParams);
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$setThumbViewLayoutParams$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$setThumbViewLayoutParams$1");
        return f0Var;
    }
}

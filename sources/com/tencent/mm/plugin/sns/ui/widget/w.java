package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;

/* loaded from: classes.dex */
public final class w implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f161422a;

    public w(kotlinx.coroutines.q qVar) {
        this.f161422a = qVar;
    }

    @Override // f4.a
    public void accept(Object obj) {
        SnsMethodCalculate.markStartTimeMs("accept", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2$1$2");
        SnsMethodCalculate.markStartTimeMs("accept", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2$1$2");
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f161422a).resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2$1$2");
        SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2$1$2");
    }
}

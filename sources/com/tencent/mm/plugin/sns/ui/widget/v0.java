package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;

/* loaded from: classes.dex */
public final class v0 implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f161420a;

    public v0(kotlinx.coroutines.q qVar) {
        this.f161420a = qVar;
    }

    @Override // f4.a
    public void accept(Object obj) {
        SnsMethodCalculate.markStartTimeMs("accept", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2$1$1");
        SnsMethodCalculate.markStartTimeMs("accept", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2$1$1");
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f161420a).resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2$1$1");
        SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2$1$1");
    }
}

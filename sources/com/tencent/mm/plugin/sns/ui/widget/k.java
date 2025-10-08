package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class k implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f161311a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f161312b;

    public k(l lVar, kotlinx.coroutines.q qVar) {
        this.f161311a = lVar;
        this.f161312b = qVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.f
    public final void a(boolean z16, Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$waitForPreDraw$2$1");
        try {
            com.tencent.mm.sdk.platformtools.m2.j(this.f161311a.j(), "waitForPreDraw end!", null);
            kotlinx.coroutines.q qVar = this.f161312b;
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        } catch (IllegalStateException unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$waitForPreDraw$2$1");
    }
}

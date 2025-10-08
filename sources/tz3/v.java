package tz3;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;

/* loaded from: classes4.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f368404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f368405e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar, kotlinx.coroutines.q qVar) {
        super(1);
        this.f368404d = yVar;
        this.f368405e = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$awaitResourceReady$2$1");
        CdnLogic.VideoInfo videoInfo = (CdnLogic.VideoInfo) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$awaitResourceReady$2$1");
        SnsMethodCalculate.markStartTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        y yVar = this.f368404d;
        yVar.c("moov ready:" + videoInfo);
        SnsMethodCalculate.markEndTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        SnsMethodCalculate.markStartTimeMs("access$setMoovReadyInfo$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        yVar.f368421e = videoInfo;
        SnsMethodCalculate.markEndTimeMs("access$setMoovReadyInfo$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        ((kotlinx.coroutines.r) this.f368405e).resumeWith(Result.m311constructorimpl(videoInfo));
        vs4.c.a();
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$awaitResourceReady$2$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$awaitResourceReady$2$1");
        return f0Var;
    }
}

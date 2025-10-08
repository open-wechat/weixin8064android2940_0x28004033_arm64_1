package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f339552d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(kotlinx.coroutines.q qVar) {
        super(2);
        this.f339552d = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2$1$1");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        y ele = (y) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2$1$1");
        kotlin.jvm.internal.o.g(ele, "ele");
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f339552d).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.valueOf(zBooleanValue), ele)));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2$1$1");
        return f0Var;
    }
}

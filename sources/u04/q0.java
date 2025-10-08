package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f368850d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f368851e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f368850d = r0Var;
        this.f368851e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc$resumeWaitWorkFinishContinuation$1");
        q0 q0Var = new q0(this.f368850d, this.f368851e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc$resumeWaitWorkFinishContinuation$1");
        return q0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc$resumeWaitWorkFinishContinuation$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc$resumeWaitWorkFinishContinuation$1");
        q0 q0Var = (q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q0Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc$resumeWaitWorkFinishContinuation$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc$resumeWaitWorkFinishContinuation$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc$resumeWaitWorkFinishContinuation$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        SnsMethodCalculate.markStartTimeMs("access$getWaitWorkFinishContinuation$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        r0 r0Var = this.f368850d;
        Continuation continuation = r0Var.f368855p;
        SnsMethodCalculate.markEndTimeMs("access$getWaitWorkFinishContinuation$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        if (continuation != null) {
            boolean z16 = this.f368851e;
            if (!z16) {
                r0Var.j().p();
            }
            SnsMethodCalculate.markStartTimeMs("access$getWaitWorkFinishContinuation$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
            Continuation continuation2 = r0Var.f368855p;
            SnsMethodCalculate.markEndTimeMs("access$getWaitWorkFinishContinuation$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
            if (continuation2 != null) {
                continuation2.resumeWith(Result.m311constructorimpl(new f1(!z16, true)));
            }
            SnsMethodCalculate.markStartTimeMs("access$setWaitWorkFinishContinuation$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
            r0Var.f368855p = null;
            SnsMethodCalculate.markEndTimeMs("access$setWaitWorkFinishContinuation$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc$resumeWaitWorkFinishContinuation$1");
        return f0Var;
    }
}

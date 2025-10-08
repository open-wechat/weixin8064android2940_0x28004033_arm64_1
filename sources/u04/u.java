package u04;

import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import d80.d2;
import e80.g1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f368870d;

    /* renamed from: e */
    public final /* synthetic */ v f368871e;

    /* renamed from: f */
    public final /* synthetic */ RecordConfigProvider f368872f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, RecordConfigProvider recordConfigProvider, Continuation continuation) {
        super(2, continuation);
        this.f368871e = vVar;
        this.f368872f = recordConfigProvider;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc$doCaptureMMSight$1");
        u uVar = new u(this.f368871e, this.f368872f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc$doCaptureMMSight$1");
        return uVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc$doCaptureMMSight$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc$doCaptureMMSight$1");
        Object objInvokeSuspend = ((u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc$doCaptureMMSight$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc$doCaptureMMSight$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc$doCaptureMMSight$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f368870d;
        v vVar = this.f368871e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e80.w0 w0Var = (e80.w0) bv4.n0.c(e80.w0.class);
            SnsMethodCalculate.markStartTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc");
            MMActivity mMActivityC = vVar.c();
            SnsMethodCalculate.markEndTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc");
            this.f368870d = 1;
            obj = ((d2) w0Var).aa(mMActivityC, this.f368872f, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc$doCaptureMMSight$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc$doCaptureMMSight$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        vVar.q((g1) obj);
        vVar.n().q(1);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc$doCaptureMMSight$1");
        return f0Var;
    }
}

package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.k2;

/* loaded from: classes4.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f368884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f368885e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(z0 z0Var, Continuation continuation) {
        super(2, continuation);
        this.f368885e = z0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1");
        y0 y0Var = new y0(this.f368885e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1");
        return y0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1");
        Object objInvokeSuspend = ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        e3 e3Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f368884d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z0 z0Var = this.f368885e;
            r0 r0VarL = z0Var.l();
            r0VarL.getClass();
            SnsMethodCalculate.markStartTimeMs("getWorkMgrEventFlow", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
            w04.e eVar = r0VarL.f368853n;
            if (eVar != null) {
                SnsMethodCalculate.markStartTimeMs("getEventFlow", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
                e3Var = eVar.f388278l;
                SnsMethodCalculate.markEndTimeMs("getEventFlow", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
            } else {
                e3Var = null;
            }
            SnsMethodCalculate.markEndTimeMs("getWorkMgrEventFlow", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
            if (e3Var == null) {
                oh5.f0 f0Var = oh5.f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1");
                return f0Var;
            }
            x0 x0Var = new x0(z0Var);
            this.f368884d = 1;
            if (((k2) e3Var).a(x0Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.d dVar = new oh5.d();
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc$initLivePhotoCollectEventJob$1");
        throw dVar;
    }
}

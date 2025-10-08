package pi3;

import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f327668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f327669e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f327670f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(q2 q2Var, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f327668d = q2Var;
        this.f327669e = z16;
        this.f327670f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r1(this.f327668d, this.f327669e, this.f327670f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r1 r1Var = (r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Boolean bool = Boolean.TRUE;
        q2 q2Var = this.f327668d;
        RecordConfigProvider recordConfigProvider = q2Var.f327653n;
        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = new CaptureDataManager$CaptureVideoNormalModel(bool, "", recordConfigProvider != null ? recordConfigProvider.E : null, new Long(-1L), bool, yi3.h.f437076a.l());
        captureDataManager$CaptureVideoNormalModel.f146453n = Boolean.valueOf(this.f327669e);
        di5.l lVar = this.f327670f;
        if (lVar != null) {
            lVar.invoke(captureDataManager$CaptureVideoNormalModel);
        } else {
            gi3.e.f247261c.a(q2Var.f327648f.getContext(), captureDataManager$CaptureVideoNormalModel);
        }
        return oh5.f0.f319900a;
    }
}

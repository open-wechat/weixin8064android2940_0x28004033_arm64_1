package ki3;

import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f290202d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f290203e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f290202d = str;
        this.f290203e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q1(this.f290202d, this.f290203e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q1 q1Var = (q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Boolean bool = Boolean.TRUE;
        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = new CaptureDataManager$CaptureVideoNormalModel(bool, "", this.f290202d, new Long(-1L), bool, yi3.h.f437076a.l());
        di5.l lVar = this.f290203e;
        if (lVar != null) {
            lVar.invoke(captureDataManager$CaptureVideoNormalModel);
        }
        return oh5.f0.f319900a;
    }
}

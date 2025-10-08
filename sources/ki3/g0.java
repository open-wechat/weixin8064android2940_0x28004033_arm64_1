package ki3;

import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f290051d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f290052e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f290053f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(p0 p0Var, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f290051d = p0Var;
        this.f290052e = z16;
        this.f290053f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f290051d, this.f290052e, this.f290053f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g0 g0Var = (g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Boolean bool = Boolean.TRUE;
        p0 p0Var = this.f290051d;
        RecordConfigProvider recordConfigProvider = p0Var.f290181i;
        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = new CaptureDataManager$CaptureVideoNormalModel(bool, "", recordConfigProvider != null ? recordConfigProvider.E : null, new Long(-1L), bool, yi3.h.f437076a.l());
        captureDataManager$CaptureVideoNormalModel.f146453n = Boolean.valueOf(this.f290052e);
        di5.l lVar = this.f290053f;
        if (lVar != null) {
            lVar.invoke(captureDataManager$CaptureVideoNormalModel);
        } else {
            gi3.e.f247261c.a(p0Var.f290185p, captureDataManager$CaptureVideoNormalModel);
        }
        return oh5.f0.f319900a;
    }
}

package jr0;

import com.tencent.maas.camstudio.MJCamSegmentationDesc;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282764e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJCamSegmentationDesc f282765f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(z7 z7Var, MJCamSegmentationDesc mJCamSegmentationDesc, Continuation continuation) {
        super(2, continuation);
        this.f282764e = z7Var;
        this.f282765f = mJCamSegmentationDesc;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n5(this.f282764e, this.f282765f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282763d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "setExposureCheck", null);
            zj0.p0 p0Var = this.f282764e.H;
            if (p0Var == null) {
                return null;
            }
            MJCamSegmentationDesc mJCamSegmentationDesc = this.f282765f;
            this.f282763d = 1;
            obj = p0Var.W(mJCamSegmentationDesc, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (Boolean) obj;
    }
}

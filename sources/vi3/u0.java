package vi3;

import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382729d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f382729d = professionalCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u0(this.f382729d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u0 u0Var = (u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f382729d.getKitContext().f298288m.postValue(new li3.b(3, null));
        return oh5.f0.f319900a;
    }
}

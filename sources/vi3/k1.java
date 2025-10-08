package vi3;

import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f382599d = professionalCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k1(this.f382599d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k1 k1Var = (k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = ProfessionalCameraKitPluginLayout.f146637p1;
        this.f382599d.K(0, 1);
        return oh5.f0.f319900a;
    }
}

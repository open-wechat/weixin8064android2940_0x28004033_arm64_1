package vi3;

import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382486d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f382486d = professionalCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f382486d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout = this.f382486d;
        ProfessionalCameraKitPluginLayout.H(professionalCameraKitPluginLayout);
        professionalCameraKitPluginLayout.I();
        return Boolean.valueOf(professionalCameraKitPluginLayout.performHapticFeedback(0, 3));
    }
}

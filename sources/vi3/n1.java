package vi3;

import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382643d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f382643d = professionalCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n1(this.f382643d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n1 n1Var = (n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout = this.f382643d;
        if (professionalCameraKitPluginLayout.getKitContext().B3(2)) {
            professionalCameraKitPluginLayout.getKitContext().L3(new n0(1, 1, null, 4, null));
            ki3.b recordPlugin = professionalCameraKitPluginLayout.getRecordPlugin();
            if (recordPlugin != null) {
                recordPlugin.e(8);
            }
        }
        return oh5.f0.f319900a;
    }
}

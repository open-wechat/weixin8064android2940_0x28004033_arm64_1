package vi3;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ oh5.l f382674d;

    /* renamed from: e */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382675e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(oh5.l lVar, ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f382674d = lVar;
        this.f382675e = professionalCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f382674d, this.f382675e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q0 q0Var = (q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Bundle bundle = (Bundle) this.f382674d.f319908e;
        boolean z16 = bundle != null ? bundle.getBoolean("camera_boolean") : false;
        int i16 = ProfessionalCameraKitPluginLayout.f146637p1;
        ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout = this.f382675e;
        professionalCameraKitPluginLayout.getCameraSwitchPlugin().a(z16);
        yi3.h.f437076a.n("KEY_MEDIA_SOURCE_INT", new Integer(z16 ? 1 : 2));
        if (z16) {
            professionalCameraKitPluginLayout.H.setVisibility(4);
        }
        if (professionalCameraKitPluginLayout.getKitContext().B3(1)) {
            li3.a.J3(professionalCameraKitPluginLayout.getKitContext(), 1, false, null, !z16, false, 20, null);
        } else {
            li3.a.J3(professionalCameraKitPluginLayout.getKitContext(), 1, false, null, !z16, false, 4, null);
        }
        li3.a kitContext = professionalCameraKitPluginLayout.getKitContext();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("KEY_CAMERA_KIT_CONTEXT_INT", 0);
        kitContext.f298288m.postValue(new li3.b(2, bundle2));
        if (professionalCameraKitPluginLayout.getKitContext().A3(10) == 0) {
            li3.a.I3(professionalCameraKitPluginLayout.getKitContext(), 10, 4, null, 4, null);
        }
        professionalCameraKitPluginLayout.getKitContext().getClass();
        return oh5.f0.f319900a;
    }
}

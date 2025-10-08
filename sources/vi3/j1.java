package vi3;

import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f382589d;

    /* renamed from: e */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382590e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f382590e = professionalCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f382590e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f382589d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout = this.f382590e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f382589d = 1;
            if (ProfessionalCameraKitPluginLayout.G(professionalCameraKitPluginLayout, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f382589d = 2;
        int i17 = ProfessionalCameraKitPluginLayout.f146637p1;
        professionalCameraKitPluginLayout.getClass();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new n1(professionalCameraKitPluginLayout, null), this);
        if (objG != aVar) {
            objG = f0Var;
        }
        return objG == aVar ? aVar : f0Var;
    }
}

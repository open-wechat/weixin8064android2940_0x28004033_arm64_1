package vi3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382544d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f382544d = professionalCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f382544d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "record error", null);
        ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout = this.f382544d;
        return tw4.e1.D(professionalCameraKitPluginLayout.getContext(), is4.a.r(professionalCameraKitPluginLayout.getContext(), R.string.f48577ht1), "", is4.a.r(professionalCameraKitPluginLayout.getContext(), R.string.f48576ht0), false, new f1(professionalCameraKitPluginLayout));
    }
}

package vi3;

import android.os.Bundle;
import android.widget.TextView;
import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ oh5.l f382712d;

    /* renamed from: e */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382713e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(oh5.l lVar, ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f382712d = lVar;
        this.f382713e = professionalCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f382712d, this.f382713e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Bundle bundle = (Bundle) this.f382712d.f319908e;
        if (bundle == null) {
            return null;
        }
        float f16 = bundle.getFloat("camera_float_1");
        s sVar = this.f382713e.H;
        sVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKitIndicatorPlugin", "updateCurrentIndicator >> " + f16, null);
        sVar.f382711z = ((float) fi5.d.b(f16 * 10.0f)) / 10.0f;
        if (sVar.b().getVisibility() == 0) {
            if (sVar.c().getVisibility() == 0) {
                Object value = ((oh5.n) sVar.f382696h).getValue();
                kotlin.jvm.internal.o.f(value, "getValue(...)");
                ((TextView) value).setText(sVar.e());
            } else if (sVar.d().getVisibility() == 0) {
                sVar.n();
            }
        }
        return oh5.f0.f319900a;
    }
}

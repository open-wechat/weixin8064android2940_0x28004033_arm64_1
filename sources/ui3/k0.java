package ui3;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout;
import com.tencent.wxmm.v2helper;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes13.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f373138d;

    /* renamed from: e */
    public final /* synthetic */ ImproveCameraKitPluginLayout f373139e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ImproveCameraKitPluginLayout improveCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f373139e = improveCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f373139e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f373138d;
        ImproveCameraKitPluginLayout improveCameraKitPluginLayout = this.f373139e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveCameraKitPluginLayout", b3.NAME, null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            j0 j0Var = new j0(improveCameraKitPluginLayout, null);
            this.f373138d = 1;
            if (kotlinx.coroutines.l.g(f3Var, j0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    yi3.j jVar = yi3.j.f437087a;
                    jVar.u(SystemClock.elapsedRealtime());
                    jVar.q(zBooleanValue);
                    return oh5.f0.f319900a;
                }
                if (i16 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                zBooleanValue = ((Boolean) obj).booleanValue();
                yi3.j jVar2 = yi3.j.f437087a;
                jVar2.u(SystemClock.elapsedRealtime());
                jVar2.q(zBooleanValue);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        int i17 = ((-improveCameraKitPluginLayout.getOrientationPlugin().f290316f) + v2helper.VOIP_ENC_HEIGHT_LV1) % v2helper.VOIP_ENC_HEIGHT_LV1;
        boolean zA = improveCameraKitPluginLayout.getOrientationPlugin().a();
        improveCameraKitPluginLayout.getCameraUsage().setLightTorch(improveCameraKitPluginLayout.getSwitchFlashPlugin().f289944f == ki3.c.f289970d);
        if (improveCameraKitPluginLayout.getEnableLandscape()) {
            wi3.l recorder = improveCameraKitPluginLayout.getRecorder();
            this.f373138d = 2;
            obj = recorder.j(0, false, this);
            if (obj == aVar) {
                return aVar;
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
            yi3.j jVar22 = yi3.j.f437087a;
            jVar22.u(SystemClock.elapsedRealtime());
            jVar22.q(zBooleanValue);
            return oh5.f0.f319900a;
        }
        wi3.l recorder2 = improveCameraKitPluginLayout.getRecorder();
        this.f373138d = 3;
        obj = recorder2.j(i17, zA, this);
        if (obj == aVar) {
            return aVar;
        }
        zBooleanValue = ((Boolean) obj).booleanValue();
        yi3.j jVar222 = yi3.j.f437087a;
        jVar222.u(SystemClock.elapsedRealtime());
        jVar222.q(zBooleanValue);
        return oh5.f0.f319900a;
    }
}

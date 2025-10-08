package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes12.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f373175d;

    /* renamed from: e */
    public final /* synthetic */ ImproveCameraKitPluginLayout f373176e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(ImproveCameraKitPluginLayout improveCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f373176e = improveCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f373176e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f373175d;
        ImproveCameraKitPluginLayout improveCameraKitPluginLayout = this.f373176e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            p0 p0Var = new p0(improveCameraKitPluginLayout, null);
            this.f373175d = 1;
            if (kotlinx.coroutines.l.g(f3Var, p0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f373175d = 2;
        if (ImproveCameraKitPluginLayout.H(improveCameraKitPluginLayout, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}

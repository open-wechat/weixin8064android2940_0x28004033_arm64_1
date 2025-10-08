package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426270e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426270e = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c7(this.f426270e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.e3 cameraState;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426269d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ShootComposingPluginLayout shootComposingPluginLayout = this.f426270e;
            em0.j jVar = shootComposingPluginLayout.f65462q;
            if (jVar == null || (cameraState = jVar.getCameraState()) == null) {
                return oh5.f0.f319900a;
            }
            b7 b7Var = new b7(shootComposingPluginLayout);
            this.f426269d = 1;
            if (cameraState.a(b7Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}

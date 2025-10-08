package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f426799d;

    /* renamed from: e */
    public final /* synthetic */ ShootComposingPluginLayout f426800e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426800e = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w4(this.f426800e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426799d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jr0.z7 z7Var = this.f426800e.f65472v;
            this.f426799d = 1;
            z7Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "resumeMusic", null);
            Object objS = ((kotlinx.coroutines.b3) kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new jr0.u4(z7Var, null), 3, null)).S(this);
            if (objS != aVar) {
                objS = f0Var;
            }
            if (objS == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}

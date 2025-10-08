package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426708e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426708e = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s4(this.f426708e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426707d;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426708e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.q2 q2Var = shootComposingPluginLayout.f65461p1;
            if (q2Var != null && q2Var.a()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "cancel record job", null);
                kotlinx.coroutines.q2 q2Var2 = shootComposingPluginLayout.f65461p1;
                if (q2Var2 != null) {
                    kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                }
            }
            shootComposingPluginLayout.f65461p1 = null;
            em0.j jVar = shootComposingPluginLayout.f65462q;
            if (jVar != null) {
                jVar.setLightTorch(false);
            }
            jr0.z7 z7Var = shootComposingPluginLayout.f65472v;
            this.f426707d = 1;
            if (z7Var.k0(true, false, false, this) == aVar) {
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
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        r4 r4Var = new r4(shootComposingPluginLayout, null);
        this.f426707d = 2;
        if (kotlinx.coroutines.l.g(f3Var, r4Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}

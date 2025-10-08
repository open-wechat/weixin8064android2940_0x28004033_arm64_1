package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426400e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426400e = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h5(this.f426400e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426399d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426400e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jr0.z7 z7Var = shootComposingPluginLayout.f65472v;
            this.f426399d = 1;
            z7Var.getClass();
            ((js0.k8) ((zj0.q0) bv4.n0.c(zj0.q0.class))).getClass();
            ls0.g5 g5Var = ls0.g5.f299614a;
            ls0.g5.f299630q = null;
            z7Var.a0(true);
            Object objS = ((kotlinx.coroutines.b3) kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new jr0.t7(z7Var, null), 3, null)).S(this);
            if (objS != aVar) {
                objS = f0Var;
            }
            if (objS == aVar) {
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
        vj2.u.f383463a.d();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        g5 g5Var2 = new g5(shootComposingPluginLayout, null);
        this.f426399d = 2;
        return kotlinx.coroutines.l.g(f3Var, g5Var2, this) == aVar ? aVar : f0Var;
    }
}

package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426250d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hi3.o f426251e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(ShootComposingPluginLayout shootComposingPluginLayout, hi3.o oVar, Continuation continuation) {
        super(2, continuation);
        this.f426250d = shootComposingPluginLayout;
        this.f426251e = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b5(this.f426250d, this.f426251e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b5 b5Var = (b5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f426251e.f261968m;
        int i16 = ShootComposingPluginLayout.T1;
        this.f426250d.Y0(z16);
        return oh5.f0.f319900a;
    }
}

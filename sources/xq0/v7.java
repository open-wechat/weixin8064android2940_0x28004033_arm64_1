package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426777d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426777d = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v7(this.f426777d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v7 v7Var = (v7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        em0.j jVar = this.f426777d.f65462q;
        em0.h hVar = jVar instanceof em0.h ? (em0.h) jVar : null;
        if (hVar != null) {
            hVar.d();
        }
        return oh5.f0.f319900a;
    }
}

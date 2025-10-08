package xq0;

import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426776d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426776d = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v6(this.f426776d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v6 v6Var = (v6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426776d;
        tw4.e1.B(shootComposingPluginLayout.getContext(), is4.a.r(shootComposingPluginLayout.getContext(), R.string.hss), is4.a.r(shootComposingPluginLayout.getContext(), R.string.hsu), is4.a.r(shootComposingPluginLayout.getContext(), R.string.hst), is4.a.r(shootComposingPluginLayout.getContext(), R.string.hsr), false, new t6(shootComposingPluginLayout), u6.f426756d);
        return oh5.f0.f319900a;
    }
}

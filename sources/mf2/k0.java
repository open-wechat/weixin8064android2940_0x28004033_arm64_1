package mf2;

import com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMemberSearchUI f304801d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(FinderMemberSearchUI finderMemberSearchUI, Continuation continuation) {
        super(2, continuation);
        this.f304801d = finderMemberSearchUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f304801d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k0 k0Var = (k0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f304801d.W6().f(false);
        return oh5.f0.f319900a;
    }
}

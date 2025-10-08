package cp2;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f205187d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(u uVar, Continuation continuation) {
        super(2, continuation);
        this.f205187d = uVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f205187d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s sVar = (s) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        sVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        k0 k0Var;
        ViewGroup viewGroup;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        u uVar = this.f205187d;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarC = uVar.c();
        if (k0VarC != null && (k0Var = (k0) k0VarC.getPlugin(k0.class)) != null && (viewGroup = k0Var.f3734d) != null) {
            viewGroup.postDelayed(new r(uVar), 2000L);
        }
        return oh5.f0.f319900a;
    }
}

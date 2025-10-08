package lx4;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import x25.m;

/* loaded from: classes.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f301293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f301294e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f301293d = iVar;
        this.f301294e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f301293d, this.f301294e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i iVar = this.f301293d;
        LifecycleScope lifecycleScopeB3 = iVar.B3();
        if (lifecycleScopeB3 != null) {
            o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeB3, b0.f293133a, null, new c(iVar, this.f301294e, null), 2, null);
        }
        return f0.f319900a;
    }
}

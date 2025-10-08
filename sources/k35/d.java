package k35;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.storage.k8;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import r53.i3;
import rg0.j1;
import vh5.l;

/* loaded from: classes.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ f f286082d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, Continuation continuation) {
        super(2, continuation);
        this.f286082d = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f286082d, continuation);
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
        LifecycleScope lifecycleScopeB3;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        f fVar = this.f286082d;
        String stringExtra = fVar.getIntent().getStringExtra("key_create_chatroom_from_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (k8VarKa.N2(stringExtra) > 0 && (lifecycleScopeB3 = fVar.B3()) != null) {
            o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeB3, b0.f293133a, null, new c(fVar, null), 2, null);
        }
        return f0.f319900a;
    }
}

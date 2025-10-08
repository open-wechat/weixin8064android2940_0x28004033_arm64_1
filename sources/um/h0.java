package um;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.storage.b4;
import gl.v7;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ i0 f374188d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i0 i0Var, Continuation continuation) {
        super(2, continuation);
        this.f374188d = i0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f374188d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h0 h0Var = (h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LifecycleScope lifecycleScopeB3;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i0 i0Var = this.f374188d;
        String stringExtra = i0Var.getIntent().getStringExtra("chatroomName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        long jE0 = ((b4) ((u1) ((i3) j1.s(i3.class))).ma()).e0(stringExtra);
        lt4.i0 i0Var2 = v7.f253138y0;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList.add(v7.f253128l1);
        lt4.i iVarD = v7.f253132s1.j(stringExtra).d(v7.f253131r1.o(Long.valueOf(jE0)));
        lt4.d0 d0VarG = v7.f253138y0.g(linkedList);
        d0VarG.f300465d = iVarD;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        if (d0VarG.a().h(j1.u().f345459f) && (lifecycleScopeB3 = i0Var.B3()) != null) {
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new g0(i0Var, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}

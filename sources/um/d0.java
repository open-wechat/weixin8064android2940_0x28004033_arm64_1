package um;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import ox0.i2;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f374173d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f374174e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f374175f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var, x25.m mVar, x25.l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f374173d = f0Var;
        this.f374174e = mVar;
        this.f374175f = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f374173d, this.f374174e, this.f374175f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d0 d0Var = (d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (((LinkedList) ((u1) ((i3) j1.s(i3.class))).fa().Q()).size() > 0) {
            String strMa = ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).ma("3552365301", "openim_acct_type_title", mx0.a0.TYPE_WORDING);
            LifecycleScope lifecycleScopeB3 = this.f374173d.B3();
            if (lifecycleScopeB3 != null) {
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new c0(this.f374173d, this.f374174e, strMa, this.f374175f, null), 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}

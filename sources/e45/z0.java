package e45;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.storage.o3;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import nt0.n8;
import ox0.i2;

/* loaded from: classes.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f218567d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f218568e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f218569f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(b1 b1Var, x25.m mVar, x25.l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f218567d = b1Var;
        this.f218568e = mVar;
        this.f218569f = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f218567d, this.f218568e, this.f218569f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z0 z0Var = (z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (((LinkedList) ((o3) n8.b().r()).Q()).size() > 0) {
            String strMa = ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).ma("3552365301", "openim_acct_type_title", mx0.a0.TYPE_WORDING);
            LifecycleScope lifecycleScopeB3 = this.f218567d.B3();
            if (lifecycleScopeB3 != null) {
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new y0(this.f218567d, this.f218568e, strMa, this.f218569f, null), 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}

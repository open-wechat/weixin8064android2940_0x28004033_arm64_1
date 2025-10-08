package i45;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.storage.o3;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import nt0.n8;
import ox0.i2;

/* loaded from: classes.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f266908d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(n nVar, Continuation continuation) {
        super(2, continuation);
        this.f266908d = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f266908d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (((LinkedList) ((o3) n8.b().r()).Q()).size() > 0) {
            ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).ma("3552365301", "openim_acct_type_title", mx0.a0.TYPE_WORDING);
            n nVar = this.f266908d;
            LifecycleScope lifecycleScopeB3 = nVar.B3();
            if (lifecycleScopeB3 != null) {
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new h(nVar, null), 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}

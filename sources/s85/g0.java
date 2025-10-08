package s85;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f353895d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f353895d = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f353895d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g0 g0Var = (g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p0 p0Var = this.f353895d;
        x85.h.b(p0Var.f353954n, false, 1, null);
        if (p0Var.C0()) {
            bv4.m mVarC = bv4.n0.c(s95.o.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            s95.o.Rc((s95.o) mVarC, context, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}

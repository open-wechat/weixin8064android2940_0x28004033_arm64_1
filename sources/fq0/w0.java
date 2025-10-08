package fq0;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f232803d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(c1 c1Var, Continuation continuation) {
        super(2, continuation);
        this.f232803d = c1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f232803d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w0 w0Var = (w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c1 c1Var = this.f232803d;
        mr0.q.a(c1Var.getContext(), R.string.f48323mu3, c1Var.Q);
        return oh5.f0.f319900a;
    }
}

package si3;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f356588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f356589e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(boolean z16, n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f356588d = z16;
        this.f356589e = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f356588d, this.f356589e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f356588d;
        n0 n0Var = this.f356589e;
        if (z16) {
            ((q0) ((oh5.n) n0Var.E).getValue()).b(is4.a.r(n0Var.f356593d.getContext(), R.string.hth));
            ((q0) ((oh5.n) n0Var.E).getValue()).show();
        } else {
            ((q0) ((oh5.n) n0Var.E).getValue()).dismiss();
        }
        return oh5.f0.f319900a;
    }
}

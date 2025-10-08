package xs0;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes6.dex */
public final class k1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f427404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f427405e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f427406f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(b2 b2Var, String str, Continuation continuation) {
        super(3, continuation);
        this.f427405e = b2Var;
        this.f427406f = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        k1 k1Var = new k1(this.f427405e, this.f427406f, (Continuation) obj3);
        k1Var.f427404d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        k1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f427404d;
        b2 b2Var = this.f427405e;
        b2Var.T3().dismiss();
        b2Var.f4(th6, this.f427406f);
        if (th6 != null) {
            u7.g(b2Var.getContext(), b2Var.getString(R.string.aq5));
        } else {
            b2.D3(b2Var);
        }
        return oh5.f0.f319900a;
    }
}

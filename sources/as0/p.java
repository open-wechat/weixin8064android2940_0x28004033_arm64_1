package as0;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes6.dex */
public final class p extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f8879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f8880e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(y yVar, Continuation continuation) {
        super(3, continuation);
        this.f8880e = yVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        p pVar = new p(this.f8880e, (Continuation) obj3);
        pVar.f8879d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        pVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f8879d;
        y yVar = this.f8880e;
        yVar.C3().dismiss();
        if (th6 != null) {
            u7.g(yVar.getContext(), yVar.getString(R.string.aq5));
        }
        return oh5.f0.f319900a;
    }
}

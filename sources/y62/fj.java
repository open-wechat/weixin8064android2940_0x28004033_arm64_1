package y62;

import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f430644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj(MMPAGView mMPAGView, Continuation continuation) {
        super(2, continuation);
        this.f430644d = mMPAGView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fj(this.f430644d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        fj fjVar = (fj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        fjVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f430644d.g();
        return oh5.f0.f319900a;
    }
}

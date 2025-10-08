package y62;

import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class x7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b8 f432137d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(b8 b8Var, Continuation continuation) {
        super(2, continuation);
        this.f432137d = b8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x7(this.f432137d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x7 x7Var = (x7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MMPAGView mMPAGView = this.f432137d.f430282s;
        if (mMPAGView != null) {
            mMPAGView.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}

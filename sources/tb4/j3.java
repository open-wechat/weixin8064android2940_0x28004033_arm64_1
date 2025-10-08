package tb4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class j3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ p3 f363144d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(p3 p3Var, Continuation continuation) {
        super(2, continuation);
        this.f363144d = p3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j3(this.f363144d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j3 j3Var = (j3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p3 p3Var = this.f363144d;
        p3Var.f363260i = 3;
        p3Var.f363257f.setVisibility(8);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = p3Var.f363259h;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        p3Var.f363259h = null;
        return oh5.f0.f319900a;
    }
}

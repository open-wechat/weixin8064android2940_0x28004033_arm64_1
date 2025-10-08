package bw;

import com.tencent.mm.ui.widget.dialog.c4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f18502d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(c4 c4Var, Continuation continuation) {
        super(2, continuation);
        this.f18502d = c4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f18502d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m mVar = (m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f18502d.dismiss();
        return oh5.f0.f319900a;
    }
}

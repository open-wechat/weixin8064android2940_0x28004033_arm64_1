package pl3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f328295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f328296e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(v0 v0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f328295d = v0Var;
        this.f328296e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f328295d, this.f328296e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r0 r0Var = (r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v0 v0Var = this.f328295d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(v0Var.getActivity());
        r1Var.g(this.f328296e + "\n\u547d\u540d\u4e0d\u5408\u6cd5\uff01\uff01");
        r1Var.b(new q0(v0Var));
        r1Var.o();
        return oh5.f0.f319900a;
    }
}

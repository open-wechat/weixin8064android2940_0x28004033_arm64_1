package j72;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes3.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f278223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o1 f278224e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(m82.h hVar, Continuation continuation, o1 o1Var) {
        super(2, continuation);
        this.f278223d = hVar;
        this.f278224e = o1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i1(this.f278223d, continuation, this.f278224e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i1 i1Var = (i1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f278223d).f303333b;
        o1 o1Var = this.f278224e;
        m2.s(o1Var.f278290c, "reserveLottery failed. " + aVar2, null);
        u7.g(o1Var.f278288a.getContext(), o1Var.f278288a.getContext().getString(R.string.drh));
        return oh5.f0.f319900a;
    }
}

package j72;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes3.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f278353d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f278354e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(m82.h hVar, Continuation continuation, v0 v0Var) {
        super(2, continuation);
        this.f278353d = hVar;
        this.f278354e = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f278353d, continuation, this.f278354e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u uVar = (u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        uVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f278353d).f303333b;
        v0 v0Var = this.f278354e;
        m2.e(v0Var.f278368c, "attendLottery failed. " + aVar2, null);
        u7.g(v0Var.f278366a.getContext(), v0Var.f278366a.getContext().getString(R.string.dor));
        return oh5.f0.f319900a;
    }
}

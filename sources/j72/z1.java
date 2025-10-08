package j72;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes3.dex */
public final class z1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f278427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c2 f278428e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d2 f278429f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f278430g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(m82.h hVar, Continuation continuation, c2 c2Var, d2 d2Var, String str) {
        super(2, continuation);
        this.f278427d = hVar;
        this.f278428e = c2Var;
        this.f278429f = d2Var;
        this.f278430g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z1(this.f278427d, continuation, this.f278428e, this.f278429f, this.f278430g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z1 z1Var = (z1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f278427d).f303333b;
        c2 c2Var = this.f278428e;
        String str = c2Var.f278133c;
        StringBuilder sb6 = new StringBuilder("vote ");
        d2 d2Var = this.f278429f;
        sb6.append(d2Var.f278151h);
        sb6.append(", ");
        sb6.append(d2Var.f278147d.getInteger(0));
        sb6.append(", voteId:");
        sb6.append(this.f278430g);
        sb6.append(", failed. ");
        sb6.append(aVar2);
        m2.j(str, sb6.toString(), null);
        u7.g(c2Var.f278131a.getContext(), c2Var.f278131a.getContext().getString(R.string.ds5));
        return oh5.f0.f319900a;
    }
}

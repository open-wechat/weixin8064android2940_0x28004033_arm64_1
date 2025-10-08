package r44;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f342018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f342019e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f342020f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(boolean z16, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f342019e = z16;
        this.f342020f = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t tVar = new t(this.f342019e, this.f342020f, continuation);
        tVar.f342018d = obj;
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t tVar = (t) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f342018d;
        u uVar = u.f342021a;
        StringBuilder sb6 = new StringBuilder("transferToAffDB: start taskRetryNum=");
        sb6.append(u.f342026f);
        sb6.append(", maxTryCount:");
        u uVar2 = u.f342021a;
        sb6.append(uVar2.e());
        m2.j("MicroMsg.StatusAffDBTransfer", sb6.toString(), null);
        u.f342022b.x(uVar2.d(), u.f342026f + 1);
        if (!this.f342019e) {
            kotlinx.coroutines.l.d(x0Var, null, null, new o(null), 3, null);
        }
        if (!this.f342020f) {
            kotlinx.coroutines.l.d(x0Var, null, null, new s(null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}

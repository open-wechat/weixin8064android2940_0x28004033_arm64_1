package os0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.wb;

/* loaded from: classes6.dex */
public final class t0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f322034d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wb f322035e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f322036f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ls0.e f322037g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f322038h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(wb wbVar, kotlin.jvm.internal.h0 h0Var, ls0.e eVar, String str, Continuation continuation) {
        super(3, continuation);
        this.f322035e = wbVar;
        this.f322036f = h0Var;
        this.f322037g = eVar;
        this.f322038h = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        t0 t0Var = new t0(this.f322035e, this.f322036f, this.f322037g, this.f322038h, (Continuation) obj3);
        t0Var.f322034d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        t0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f322035e.f300142a = ((Throwable) this.f322034d) == null && this.f322036f.f292782d == null;
        ls0.e eVar = this.f322037g;
        if (eVar != null) {
            ((xs0.w1) eVar).b(this.f322038h);
        }
        return oh5.f0.f319900a;
    }
}

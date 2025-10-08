package ox0;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.up5;
import wq4.vp5;

/* loaded from: classes4.dex */
public final class p1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mb3.b f322942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f322943e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f322944f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f322945g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(mb3.b bVar, String str, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f322942d = bVar;
        this.f322943e = str;
        this.f322944f = z16;
        this.f322945g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p1(this.f322942d, this.f322943e, this.f322944f, this.f322945g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p1 p1Var = (p1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        up5 up5Var = new up5();
        up5Var.f411845d = this.f322943e;
        up5Var.f411846e = 8589934592L;
        up5Var.f411847f = this.f322944f ? 8589934592L : 0L;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 11957;
        lVar.f66576c = "/cgi-bin/micromsg-bin/setopenimkefucontactflag";
        lVar.f66574a = up5Var;
        lVar.f66575b = new vp5();
        kotlinx.coroutines.flow.j jVarA = zt0.d.f447376a.a(lVar.a());
        LifecycleScope lifecycleScopeB3 = this.f322942d.B3();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.c(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, kotlinx.coroutines.z0.DEFAULT, new o1(jVarA, this.f322945g, null));
        return oh5.f0.f319900a;
    }
}

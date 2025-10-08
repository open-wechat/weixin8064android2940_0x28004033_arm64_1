package ox0;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.oo4;
import wq4.po4;

/* loaded from: classes4.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f322918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f322919e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f322920f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f322921g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f322922h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f322923i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f322924m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(String str, String str2, double d16, double d17, double d18, int i16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f322918d = str;
        this.f322919e = str2;
        this.f322920f = d16;
        this.f322921g = d17;
        this.f322922h = d18;
        this.f322923i = i16;
        this.f322924m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m1(this.f322918d, this.f322919e, this.f322920f, this.f322921g, this.f322922h, this.f322923i, this.f322924m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m1 m1Var = (m1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oo4 oo4Var = new oo4();
        oo4Var.f406699d = this.f322918d;
        String str = this.f322919e;
        if (str != null) {
            oo4Var.f406700e = str;
        }
        oo4Var.f406701f = this.f322920f;
        oo4Var.f406702g = this.f322921g;
        oo4Var.f406703h = this.f322922h;
        oo4Var.f406704i = this.f322923i;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/openimkefucontactreportlocation";
        lVar.f66577d = 8291;
        lVar.f66574a = oo4Var;
        lVar.f66575b = new po4();
        kotlinx.coroutines.flow.j jVarA = zt0.d.f447376a.a(lVar.a());
        LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.c(lifecycleScope, kotlinx.coroutines.internal.b0.f293133a, kotlinx.coroutines.z0.DEFAULT, new l1(jVarA, this.f322924m, null));
        }
        return oh5.f0.f319900a;
    }
}

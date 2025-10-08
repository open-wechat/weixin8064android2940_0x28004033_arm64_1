package vs0;

import com.tencent.mm.mj_template.sns.compose.widget.l7;
import j1.u2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l7 f385861d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.mj_template.sns.compose.widget.c1 f385862e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.mj_template.sns.compose.widget.y f385863f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f385864g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u2 f385865h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u2 f385866i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f385867m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(l7 l7Var, com.tencent.mm.mj_template.sns.compose.widget.c1 c1Var, com.tencent.mm.mj_template.sns.compose.widget.y yVar, di5.l lVar, u2 u2Var, u2 u2Var2, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f385861d = l7Var;
        this.f385862e = c1Var;
        this.f385863f = yVar;
        this.f385864g = lVar;
        this.f385865h = u2Var;
        this.f385866i = u2Var2;
        this.f385867m = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f385861d, this.f385862e, this.f385863f, this.f385864g, this.f385865h, this.f385866i, this.f385867m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v vVar = (v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        di5.l lVar = this.f385864g;
        u2 u2Var = this.f385865h;
        u2 u2Var2 = this.f385866i;
        q qVar = new q(lVar, u2Var, u2Var2);
        l7 l7Var = this.f385861d;
        l7Var.getClass();
        l7Var.f65968h = qVar;
        l7Var.f65969i = new r(lVar, u2Var, u2Var2);
        l7Var.f65970j = new s(lVar, u2Var, u2Var2);
        com.tencent.mm.mj_template.sns.compose.widget.c1 c1Var = this.f385862e;
        c1Var.getClass();
        di5.a aVar2 = this.f385867m;
        kotlin.jvm.internal.o.g(aVar2, "<set-?>");
        c1Var.f65772e = aVar2;
        c1Var.f65773f = new t(l7Var);
        u uVar = new u(aVar2);
        com.tencent.mm.mj_template.sns.compose.widget.y yVar = this.f385863f;
        yVar.getClass();
        yVar.f66219f = uVar;
        return oh5.f0.f319900a;
    }
}

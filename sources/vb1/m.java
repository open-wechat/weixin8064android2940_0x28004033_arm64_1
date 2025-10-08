package vb1;

import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.oe;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f380763d;

    /* renamed from: e */
    public final /* synthetic */ j0 f380764e;

    /* renamed from: f */
    public final /* synthetic */ y f380765f;

    /* renamed from: g */
    public final /* synthetic */ n f380766g;

    /* renamed from: h */
    public final /* synthetic */ l23.a0 f380767h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(j0 j0Var, y yVar, n nVar, l23.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f380764e = j0Var;
        this.f380765f = yVar;
        this.f380766g = nVar;
        this.f380767h = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f380764e, this.f380765f, this.f380766g, this.f380767h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f380763d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j0 j0Var = this.f380764e;
            kotlin.jvm.internal.o.e(j0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<com.tencent.mm.plugin.appbrand.jsapi.AppBrandComponent>");
            b0 b0Var = this.f380765f.f380791k;
            if (b0Var == null) {
                kotlin.jvm.internal.o.o("jsapiInvokePermissionController");
                throw null;
            }
            com.tencent.mm.plugin.appbrand.jsapi.f fVar = (com.tencent.mm.plugin.appbrand.jsapi.f) this.f380764e;
            this.f380763d = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            ib1.j jVarB = b0Var.f380746b.b(b0Var.f380745a.d(), fVar, "", "", 0, new a0(rVar));
            if (jVarB.f269122a != -2 && rVar.m()) {
                rVar.resumeWith(Result.m311constructorimpl(jVarB));
            }
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ib1.j jVar = (ib1.j) obj;
        if (jVar.f269122a == 0) {
            h hVarD = this.f380765f.d();
            di5.l lVarR = this.f380766g.r();
            int iIncrementAndGet = hVarD.f380758m.incrementAndGet();
            synchronized (hVarD.f380759n) {
                hVarD.f380759n.put(iIncrementAndGet, lVarR);
            }
            j0 j0Var2 = this.f380764e;
            if (j0Var2 instanceof com.tencent.mm.plugin.appbrand.jsapi.g) {
                oe oeVar = new oe(null, this.f380765f.d(), this.f380767h, null, iIncrementAndGet);
                Object obj2 = this.f380764e;
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApiEx<com.tencent.mm.plugin.appbrand.jsapi.AppBrandComponent>");
                ((com.tencent.mm.plugin.appbrand.jsapi.g) obj2).i(oeVar);
            } else if (j0Var2 instanceof u51.c) {
                ((com.tencent.mm.plugin.appbrand.jsapi.f) j0Var2).B(this.f380765f.d(), this.f380767h, iIncrementAndGet, this.f380765f.d().getF139120e());
            } else {
                ((com.tencent.mm.plugin.appbrand.jsapi.f) j0Var2).A(this.f380765f.d(), this.f380767h, iIncrementAndGet);
            }
        } else {
            di5.l lVarR2 = this.f380766g.r();
            l23.a0 a0VarD = q.d(jVar.f269124c);
            kotlin.jvm.internal.o.f(a0VarD, "errorsInfoToJson(...)");
            lVarR2.invoke(a0VarD);
        }
        return f0.f319900a;
    }
}

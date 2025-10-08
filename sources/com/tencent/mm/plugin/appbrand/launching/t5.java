package com.tencent.mm.plugin.appbrand.launching;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.je;
import wq4.ke;
import wq4.l53;
import wq4.u20;

/* loaded from: classes8.dex */
public final class t5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f80314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f80315e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.q f80316f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x6 f80317g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f80318h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u20 f80319i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f80320m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(String str, di5.q qVar, x6 x6Var, int i16, u20 u20Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f80315e = str;
        this.f80316f = qVar;
        this.f80317g = x6Var;
        this.f80318h = i16;
        this.f80319i = u20Var;
        this.f80320m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t5(this.f80315e, this.f80316f, this.f80317g, this.f80318h, this.f80319i, this.f80320m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f80314d;
        x6 x6Var = this.f80317g;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                je jeVar = new je();
                int i17 = this.f80318h;
                u20 u20Var = this.f80319i;
                jeVar.f402292d.addAll(v5.f80390a.b(x6Var));
                jeVar.f402293e = i17;
                jeVar.f402294f = u20Var;
                com.tencent.mm.plugin.appbrand.appcache.t tVar = new com.tencent.mm.plugin.appbrand.appcache.t(jeVar, this.f80315e);
                this.f80314d = 1;
                obj = ch0.h.a(tVar, 0L, null, this, 3, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            di5.l lVar = this.f80320m;
            l53[] l53VarArrA = r4.a((ke) obj, x6Var);
            kotlin.jvm.internal.o.d(l53VarArrA);
            lVar.invoke(l53VarArrA);
        } catch (ch0.j e16) {
            this.f80316f.invoke(new Integer(e16.f23797e), new Integer(e16.f23798f), e16.f23799g);
        }
        return oh5.f0.f319900a;
    }
}

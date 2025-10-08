package com.tencent.mm.ipcinvoker.wx_extension;

import kotlin.coroutines.Continuation;
import wq4.df5;
import wq4.hu;
import wq4.yf5;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final df5 f64420a;

    /* renamed from: b, reason: collision with root package name */
    public final yf5 f64421b;

    /* renamed from: c, reason: collision with root package name */
    public hu f64422c;

    public c(df5 request, yf5 response) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(response, "response");
        this.f64420a = request;
        this.f64421b = response;
    }

    public abstract int a();

    public abstract String b();

    public abstract String c();

    public Object d(Continuation continuation) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = c();
        lVar.f66577d = a();
        lVar.f66574a = this.f64420a;
        lVar.f66575b = this.f64421b;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        c65.c cVar = new c65.c();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        ((z30.i) ((x) bv4.n0.c(x.class))).da(oVarA, new a(this, rVar, cVar), cVar);
        rVar.l(new b(cVar));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}

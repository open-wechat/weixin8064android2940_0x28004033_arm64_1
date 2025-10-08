package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class q9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ fa f112900d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(fa faVar) {
        super(1);
        this.f112900d = faVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        vi0.w0 m16 = (vi0.w0) obj;
        kotlin.jvm.internal.o.g(m16, "m");
        fa faVar = this.f112900d;
        fa.a(faVar);
        qb2.ae aeVar = qb2.ae.f334170a;
        String str = m16.f382101a;
        aeVar.j(str);
        faVar.b().g(m16.f382106f, m16.f382107g);
        for (vi0.x0 x0Var : m16.f382110j) {
            sh0.t tVarB = faVar.b();
            int i16 = x0Var.f382117f;
            tVarB.f(i16, qb2.ae.f334170a.h(str, i16));
        }
        sh0.f.a(faVar.b(), qb2.ae.f334170a.i(str, 2), false, false, 4, null);
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes9.dex */
public final class v8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p9 f113406d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(p9 p9Var) {
        super(1);
        this.f113406d = p9Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        vi0.i0 it = (vi0.i0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        p9 p9Var = this.f113406d;
        p9Var.f112801k = it;
        ri0.b bVar = qb2.nc.f334711w;
        String str = it.f382021a;
        if (bVar != null) {
            kotlin.jvm.internal.o.g(str, "<set-?>");
            bVar.f346116a = str;
        }
        ri0.b bVar2 = qb2.nc.f334711w;
        if (bVar2 != null) {
            bVar2.f346117b = it.f382022b;
        }
        if (bVar2 != null) {
            bVar2.f346118c = it.f382024d;
        }
        p9Var.d();
        if (kotlin.jvm.internal.o.b(str, oa.b.ORIGIN)) {
            p9.a(p9Var).e(p9.a(p9Var).f356121f, false, false);
        } else {
            sh0.f.a(p9.a(p9Var), 0, true, false, 4, null);
        }
        sh0.t tVarA = p9.a(p9Var);
        tVarA.f356117b.m(qb2.nc.f334711w);
        return oh5.f0.f319900a;
    }
}

package uk2;

import wq4.jy4;

/* loaded from: classes3.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f373606d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(1);
        this.f373606d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jy4 it = (jy4) obj;
        kotlin.jvm.internal.o.g(it, "it");
        c cVar = this.f373606d;
        c.a(cVar);
        di5.l lVar = cVar.f373619d;
        if (lVar != null) {
            lVar.invoke(it);
        }
        return oh5.f0.f319900a;
    }
}

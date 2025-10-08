package a62;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f1411d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar) {
        super(0);
        this.f1411d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f1411d;
        jVar.a();
        g gVar = jVar.f1408b;
        if (gVar != null) {
            ((d) gVar).a();
            return f0.f319900a;
        }
        o.o("partHost");
        throw null;
    }
}

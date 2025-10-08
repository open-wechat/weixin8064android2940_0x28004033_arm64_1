package d64;

import kotlin.jvm.internal.q;
import oh5.f0;
import rg0.j1;

/* loaded from: classes10.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b f208426d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f208426d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        b bVar = this.f208426d;
        bVar.f208428e = jCurrentTimeMillis;
        t54.b bVar2 = new t54.b(bVar.f208427d);
        j1.d().a(5293, bVar);
        j1.d().g(bVar2);
        return f0.f319900a;
    }
}

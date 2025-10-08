package q30;

import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import o30.r;
import oh5.f0;
import oh5.n;
import ph5.n0;

/* loaded from: classes7.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e30.b f332824d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(e30.b bVar) {
        super(0);
        this.f332824d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        e30.b bVar = this.f332824d;
        e30.a aVar = bVar.f218100a.f218118m;
        if (aVar != null) {
            aVar.a(bVar);
        }
        bVar.f218100a.getClass();
        Iterator it = n0.Q0((HashSet) ((n) ((r) bv4.n0.c(r.class)).f316261p).getValue()).iterator();
        while (it.hasNext()) {
            ((e30.a) it.next()).a(bVar);
        }
        Iterator it5 = n0.Q0((HashSet) ((n) ((r) bv4.n0.c(r.class)).f316262q).getValue()).iterator();
        while (it5.hasNext()) {
            e30.a aVar2 = (e30.a) ((WeakReference) it5.next()).get();
            if (aVar2 != null) {
                aVar2.a(bVar);
            }
        }
        return f0.f319900a;
    }
}

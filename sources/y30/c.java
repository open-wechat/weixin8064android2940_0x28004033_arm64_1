package y30;

import bv4.n0;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import o30.r;
import oh5.f0;

/* loaded from: classes7.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l30.e f428851d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l30.e eVar) {
        super(0);
        this.f428851d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        l30.b bVar;
        l30.e eVar = this.f428851d;
        WeakReference weakReference = eVar.f295475a.f295496k;
        if (weakReference != null && (bVar = (l30.b) weakReference.get()) != null) {
            ((x30.l) bVar).a(eVar);
        }
        Iterator it = ((HashSet) ((oh5.n) ((r) n0.c(r.class)).f316259n).getValue()).iterator();
        while (it.hasNext()) {
            ((x30.l) ((l30.b) it.next())).a(eVar);
        }
        return f0.f319900a;
    }
}

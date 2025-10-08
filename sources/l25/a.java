package l25;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import oh5.l;
import ph5.c1;
import sz4.g;
import sz4.h;
import sz4.k;
import sz4.m;
import ug0.o;

@cv4.b
/* loaded from: classes7.dex */
public final class a extends o implements sz4.f {

    /* renamed from: m, reason: collision with root package name */
    public final Map f295386m = c1.j(new l(h.class, m25.b.class), new l(g.class, m25.a.class), new l(m.class, m25.e.class), new l(k.class, m25.c.class), new l(sz4.l.class, m25.d.class));

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        Iterator it = this.f295386m.values().iterator();
        while (it.hasNext()) {
            set.add((Class) it.next());
        }
    }
}

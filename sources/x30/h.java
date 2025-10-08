package x30;

import bv4.n0;
import java.util.HashSet;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes7.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k30.c f419713d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k30.c cVar) {
        super(0);
        this.f419713d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        k30.c cVar = this.f419713d;
        cVar.f285928a.getClass();
        Iterator it = ((HashSet) ((oh5.n) ((o30.r) n0.c(o30.r.class)).f316258m).getValue()).iterator();
        while (it.hasNext()) {
            ((k30.b) it.next()).W(cVar);
        }
        return f0.f319900a;
    }
}

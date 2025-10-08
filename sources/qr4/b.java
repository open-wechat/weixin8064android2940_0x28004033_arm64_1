package qr4;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;

/* loaded from: classes13.dex */
public abstract class b implements c {

    /* renamed from: a */
    public c f339411a;

    public void a() {
        c cVar;
        if (b() || (cVar = this.f339411a) == null) {
            return;
        }
        ((b) cVar).a();
    }

    public boolean b() {
        return false;
    }

    public Object c(l53.d dVar, l53.e eVar, Continuation continuation) {
        return l.g(p1.f293216c, new a(this, dVar, eVar, null), continuation);
    }

    public abstract Object d(l53.d dVar, l53.e eVar, Continuation continuation);

    public c e(c chain) {
        o.g(chain, "chain");
        c cVar = this.f339411a;
        if (cVar == null) {
            this.f339411a = chain;
            return this;
        }
        if (cVar != null) {
            ((b) cVar).e(chain);
        }
        return this;
    }
}

package ol2;

import java.util.Map;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;

/* loaded from: classes11.dex */
public final class k implements ac5.d {

    /* renamed from: a */
    public final ac5.a f320489a;

    /* renamed from: b */
    public q2 f320490b;

    /* renamed from: c */
    public ac5.b f320491c;

    /* renamed from: d */
    public boolean f320492d;

    /* renamed from: e */
    public boolean f320493e;

    public k(ac5.a collectWhat) {
        kotlin.jvm.internal.o.g(collectWhat, "collectWhat");
        this.f320489a = collectWhat;
    }

    @Override // ac5.d
    public void a(Map map) {
        if (this.f320492d && !this.f320493e) {
            kotlinx.coroutines.l.d(y0.b(), p1.f293214a, null, new j(this, null), 2, null);
        }
    }

    @Override // ac5.d
    public void cancel() {
        this.f320493e = true;
        q2 q2Var = this.f320490b;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        ac5.b bVar = this.f320491c;
        if (bVar != null) {
            ml2.c cVar = (ml2.c) bVar;
            ml2.d dVar = cVar.f305784b;
            dVar.getClass();
            ac5.p uniqueTag = cVar.f305783a;
            kotlin.jvm.internal.o.g(uniqueTag, "uniqueTag");
            if (uniqueTag.f2450a.f2440d || ml2.a.a(ml2.d.f305786d)) {
                ml2.e eVar = dVar.f305787a;
                eVar.getClass();
                eVar.f305791b.remove(uniqueTag);
            }
        }
    }

    @Override // ac5.d
    public void start() {
        if (this.f320492d) {
            return;
        }
        this.f320492d = true;
        this.f320490b = kotlinx.coroutines.l.d(y0.b(), p1.f293214a, null, new i(this, null), 2, null);
    }
}

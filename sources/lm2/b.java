package lm2;

import kotlin.jvm.internal.o;
import pj0.p;
import pj0.u;

/* loaded from: classes2.dex */
public final class b implements p {

    /* renamed from: a */
    public final /* synthetic */ c f298756a;

    public b(c cVar) {
        this.f298756a = cVar;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, u status) {
        e task = (e) dVar;
        o.g(task, "task");
        o.g(status, "status");
        this.f298756a.f298758b.remove(task.f298759f);
    }
}

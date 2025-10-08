package lm2;

import java.util.Iterator;
import java.util.Vector;
import pj0.o;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final o f298757a;

    /* renamed from: b, reason: collision with root package name */
    public final Vector f298758b;

    public c(String id6, int i16) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f298758b = new Vector();
        o oVar = new o(new qj0.g(new qj0.b(100, Integer.MAX_VALUE), new qj0.h(i16, 5), i16, id6));
        this.f298757a = oVar;
        oVar.g(new b(this));
    }

    public final void a(e pipelineTask) {
        g gVar;
        kotlin.jvm.internal.o.g(pipelineTask, "pipelineTask");
        Vector vector = this.f298758b;
        Iterator it = vector.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            gVar = pipelineTask.f298759f;
            if (!zHasNext) {
                i16 = -1;
                break;
            } else if (kotlin.jvm.internal.o.b(((g) it.next()).b(), gVar.b())) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 < 0) {
            vector.add(gVar);
        }
        this.f298757a.a(pipelineTask);
    }
}

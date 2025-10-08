package am2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import pj0.u;

/* loaded from: classes2.dex */
public final class a implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ c f4438a;

    public a(c cVar) {
        this.f4438a = cVar;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, u status) {
        d task = (d) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        c cVar = c.f4440c;
        m2.j("MicroMsg.TextStatus.TextStatusActionManager", "task callback " + status, null);
        if (status != u.f327774f) {
            c cVar2 = this.f4438a;
            x3.l(cVar2.f4442b);
            x3.i(cVar2.f4442b, 120000L);
        }
    }
}

package am2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import pj0.u;

/* loaded from: classes2.dex */
public final class f implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ h f4448a;

    public f(h hVar) {
        this.f4448a = hVar;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, u status) {
        i task = (i) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        h hVar = h.f4450c;
        m2.j("MicroMsg.MusicUni.ActionManager", "task callback " + status, null);
        if (status != u.f327774f) {
            h hVar2 = this.f4448a;
            x3.l(hVar2.f4452b);
            x3.i(hVar2.f4452b, jm2.a.f281041a);
        }
    }
}

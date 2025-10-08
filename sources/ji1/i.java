package ji1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static volatile d f280182a;

    public static final void a() {
        d dVar = f280182a;
        de5.c cVar = dVar != null ? dVar.f280172b : null;
        if (cVar == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("cancelAutoCollapse taskId: ");
        d dVar2 = f280182a;
        sb6.append(dVar2 != null ? Long.valueOf(dVar2.f280171a) : null);
        sb6.append(", isDone: ");
        sb6.append(cVar.isDone());
        sb6.append(", isCancelled: ");
        sb6.append(cVar.isCancelled());
        m2.j("MicroMsg.FloatBallCollapseHelper", sb6.toString(), null);
        if (!cVar.isDone() && !cVar.isCancelled()) {
            cVar.cancel(false);
        }
        f280182a = null;
    }
}

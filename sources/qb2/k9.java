package qb2;

import com.tencent.wcdb.core.Database;
import java.util.LinkedList;
import java.util.PriorityQueue;

/* loaded from: classes13.dex */
public final class k9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p9 f334570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f334571e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.f f334572f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y8 f334573g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f334574h;

    public k9(p9 p9Var, int i16, com.tencent.mm.protobuf.f fVar, y8 y8Var, boolean z16) {
        this.f334570d = p9Var;
        this.f334571e = i16;
        this.f334572f = fVar;
        this.f334573g = y8Var;
        this.f334574h = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p9 p9Var = this.f334570d;
        tb2.e eVar = p9Var.f334792g;
        int i16 = this.f334571e;
        if (eVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FinderLivePollingService", "startPolling but liveContext = null: " + i16 + ", " + p9Var.c(), null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("startPolling ");
        sb6.append(i16);
        sb6.append(' ');
        com.tencent.mm.protobuf.f fVar = this.f334572f;
        sb6.append(fVar);
        sb6.append(' ');
        sb6.append(p9Var.c());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", sb6.toString(), null);
        p9Var.f334789d.put(i16, this.f334573g);
        x8 x8Var = new x8(i16, fVar);
        PriorityQueue priorityQueue = p9Var.f334786a;
        ph5.h0.z(priorityQueue, new j9(i16));
        p9Var.f334787b.remove(Integer.valueOf(i16));
        if (!((LinkedList) p9Var.f334790e).contains(Integer.valueOf(i16))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "startPolling but cmdId not in enabled list " + i16, null);
            x8Var.f335116f = true;
            x8Var.f335118h = Database.DictDefaultMatchValue;
        }
        if (this.f334574h) {
            ((LinkedList) p9Var.f334791f).add(Integer.valueOf(i16));
        }
        priorityQueue.add(x8Var);
        p9.b(p9Var);
    }
}

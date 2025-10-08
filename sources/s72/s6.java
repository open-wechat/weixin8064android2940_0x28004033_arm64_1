package s72;

import com.tencent.wcdb.core.Database;
import java.util.LinkedList;
import java.util.PriorityQueue;

/* loaded from: classes13.dex */
public final class s6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x6 f353316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f353317e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.f f353318f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g6 f353319g;

    public s6(x6 x6Var, int i16, com.tencent.mm.protobuf.f fVar, g6 g6Var) {
        this.f353316d = x6Var;
        this.f353317e = i16;
        this.f353318f = fVar;
        this.f353319g = g6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x6 x6Var = this.f353316d;
        if (x6Var.f353486g) {
            return;
        }
        h6 h6Var = x6Var.f353487h;
        int i16 = this.f353317e;
        if (h6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.LivePollingService", "startPolling but liveContext = null: " + i16 + ", " + x6Var.c(), null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("startPolling ");
        sb6.append(i16);
        sb6.append(' ');
        com.tencent.mm.protobuf.f fVar = this.f353318f;
        sb6.append(fVar);
        sb6.append(' ');
        sb6.append(x6Var.c());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", sb6.toString(), null);
        x6Var.f353483d.put(i16, this.f353319g);
        f6 f6Var = new f6(i16, fVar);
        PriorityQueue priorityQueue = x6Var.f353480a;
        ph5.h0.z(priorityQueue, new r6(i16));
        x6Var.f353481b.remove(Integer.valueOf(i16));
        if (!((LinkedList) x6Var.f353484e).contains(Integer.valueOf(i16))) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "startPolling but cmdId not in enabled list " + i16, null);
            f6Var.f352956f = true;
            f6Var.f352958h = Database.DictDefaultMatchValue;
        }
        priorityQueue.add(f6Var);
        x6.b(x6Var);
    }
}

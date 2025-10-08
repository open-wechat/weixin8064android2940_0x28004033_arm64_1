package h21;

import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class b4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AtomicInteger f258117d;

    /* renamed from: e */
    public final /* synthetic */ ConcurrentLinkedQueue f258118e;

    /* renamed from: f */
    public final /* synthetic */ e65.b f258119f;

    /* renamed from: g */
    public final /* synthetic */ e4 f258120g;

    public b4(e4 e4Var, AtomicInteger atomicInteger, ConcurrentLinkedQueue concurrentLinkedQueue, e65.b bVar) {
        this.f258120g = e4Var;
        this.f258117d = atomicInteger;
        this.f258118e = concurrentLinkedQueue;
        this.f258119f = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f258117d.getAndDecrement() == 1) {
            e4 e4Var = this.f258120g;
            Integer numValueOf = Integer.valueOf(e4Var.f258164b.size());
            ConcurrentLinkedQueue concurrentLinkedQueue = this.f258118e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAttrSyncHelper", "batchSync callback list_size:%d, updated_size:%d, scene:%d", numValueOf, Integer.valueOf(concurrentLinkedQueue.size()), Integer.valueOf(e4Var.f258165c.f258405d));
            this.f258119f.c(new LinkedList(concurrentLinkedQueue));
            k4 k4Var = e4Var.f258166d;
            if (k4Var != null) {
                k4Var.a();
            }
        }
    }
}

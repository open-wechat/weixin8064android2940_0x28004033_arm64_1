package go3;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final h1 f254915d = new h1();

    @Override // java.lang.Runnable
    public final void run() {
        m1 m1Var = o1.f254972c;
        HashMap map = o1.f254980k;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCameraThreadPoolManager", "releaseAllTasksInner taskSize: %s", Integer.valueOf(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            n1 n1Var = (n1) entry.getValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCameraThreadPoolManager", "releaseAllTasksInner key: " + ((String) entry.getKey()), null);
            rd5.q state = n1Var.f254955a.getState();
            rd5.q qVar = rd5.q.WAITING;
            de5.c cVar = n1Var.f254955a;
            if (state != qVar) {
                m1 m1Var2 = o1.f254972c;
                rd5.q state2 = cVar.getState();
                kotlin.jvm.internal.o.f(state2, "getState(...)");
                if (!(state2 == rd5.q.COMPLETE || state2 == rd5.q.THROW || state2 == rd5.q.ERROR)) {
                }
            }
            Runnable runnable = n1Var.f254956b;
            if ((runnable instanceof zc5.c) || (runnable instanceof zc5.a)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCameraThreadPoolManager", "releaseAllTasksInner cancelTask: " + ((String) entry.getKey()) + ", state: " + cVar.getState() + ", ret: " + cVar.cancel(true), null);
            }
        }
        o1.f254980k.clear();
    }
}

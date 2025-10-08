package he;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f260741a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f260742b = new ConcurrentHashMap();

    public final void a(String instanceId) {
        o.g(instanceId, "instanceId");
        c cVar = (c) f260742b.remove(instanceId);
        if (cVar != null) {
            m2.j("Luggage.AppBrandParallelTasksCollection", "finishAllTask: ", null);
            HashMap map = cVar.f260739a;
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                FutureTask futureTask = ((b) ((Map.Entry) it.next()).getValue()).f260734a;
                if (futureTask != null) {
                    if (futureTask == null) {
                        throw new IllegalStateException();
                    }
                    futureTask.cancel(false);
                }
            }
            map.clear();
            LinkedList linkedList = cVar.f260740b;
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                ((di5.a) it5.next()).invoke();
            }
            linkedList.clear();
        }
    }

    public final c b(String instanceId, boolean z16) {
        o.g(instanceId, "instanceId");
        ConcurrentHashMap concurrentHashMap = f260742b;
        c cVar = (c) concurrentHashMap.get(instanceId);
        if (cVar != null) {
            return cVar;
        }
        if (!z16) {
            return null;
        }
        c cVar2 = new c();
        concurrentHashMap.put(instanceId, cVar2);
        return cVar2;
    }
}

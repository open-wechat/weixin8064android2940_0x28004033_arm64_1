package he;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.o;
import rd5.t0;
import rd5.u0;

/* loaded from: classes8.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f260739a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f260740b = new LinkedList();

    public final void a(b preFetchLaunchTask) {
        o.g(preFetchLaunchTask, "preFetchLaunchTask");
        this.f260739a.put(Integer.valueOf(preFetchLaunchTask.b()), preFetchLaunchTask);
        preFetchLaunchTask.f260734a = new FutureTask(new a(preFetchLaunchTask));
        u0 u0Var = t0.f344539d;
        FutureTask futureTask = preFetchLaunchTask.f260734a;
        if (futureTask != null) {
            ((t0) u0Var).g(futureTask);
        } else {
            o.o("futureTask");
            throw null;
        }
    }
}

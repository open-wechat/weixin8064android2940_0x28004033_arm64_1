package sw0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import rd5.t0;

/* loaded from: classes13.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f359407a = new o();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f359408b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f359409c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f359410d = new HashMap();

    public final void a(tw0.b task) {
        kotlin.jvm.internal.o.g(task, "task");
        if (task.f367407b) {
            ((t0) t0.f344539d).h(new k(task), "manager_thread");
        }
        ((t0) t0.f344539d).h(new l(task), "manager_thread");
    }

    public final void b(a storageManager, tw0.b task) {
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(task, "task");
        m2.j("MicroMsg.SubscribeMsgStorageTaskManager", "runTask storageManager: %s, task className: %s, async: %b", Integer.valueOf(storageManager.hashCode()), task.getClass().getSimpleName(), Boolean.valueOf(task.f367407b));
        if (task.f367407b) {
            ((t0) t0.f344539d).h(new n(storageManager, task), "manager_thread");
        } else {
            task.run();
            ((t0) t0.f344539d).h(new i(task), "manager_thread");
        }
    }
}

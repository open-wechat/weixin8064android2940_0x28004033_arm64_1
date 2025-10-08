package gl0;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.Process;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import fl0.k4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class r2 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t2 f254192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f254193e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f254194f;

    public r2(t2 t2Var, List list, boolean z16) {
        this.f254192d = t2Var;
        this.f254193e = list;
        this.f254194f = z16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws InterruptedException {
        StringBuilder sb6 = new StringBuilder("post to ipc disconnect, proc=");
        String str = z9.f182650b;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", sb6.toString(), null);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        com.tencent.mm.ipcinvoker.d0.d(str, new IPCString(com.tencent.mm.app.z.f51272c), b1.class, new q2(countDownLatch));
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "wait push proc to unbind", null);
        try {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "await: " + countDownLatch.await((this.f254192d.f254225b ? 3 : 5) * 1000, TimeUnit.MILLISECONDS), null);
        } catch (InterruptedException unused) {
        }
        t2 t2Var = this.f254192d;
        AtomicInteger atomicInteger = t2.f254223f;
        if (t2Var.a()) {
            a3.c(a3.f254075d.a());
            this.f254192d.c();
            x0.f254243a.b("recycle-" + this.f254192d.f254224a, "abort", "5");
            return;
        }
        p1 p1VarA = p1.f254161d.a();
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        p1VarA.a(PROCESS_MAIN);
        t0 t0Var = t0.f254212k;
        t0Var.i().collectRecycleCount(this.f254192d.f254224a);
        t0Var.i().collectRecycleCost(System.currentTimeMillis() - this.f254192d.f254227d);
        this.f254192d.f254227d = 0L;
        t0Var.h();
        com.tencent.mm.feature.performance.f3.f63625a.a(true);
        ((ti1.q0) ((co4.q) bv4.n0.c(co4.q.class))).getClass();
        com.tencent.mm.booter.notification.l0.f60595a.b(-1, null);
        w1 w1Var = a3.f254075d;
        w1Var.a().getClass();
        if (this.f254192d.a()) {
            a3.c(w1Var.a());
            this.f254192d.c();
            x0.f254243a.b("recycle-" + this.f254192d.f254224a, "abort", "6");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "No way to abort any more", null);
        x0.f254243a.b("recycle-" + this.f254192d.f254224a, "finish");
        if (this.f254192d.f254225b) {
            w1Var.a().q("\u5b8c\u6210\u56de\u6536... 1s");
            try {
                List<f4.d> procList = this.f254193e;
                kotlin.jvm.internal.o.f(procList, "$procList");
                for (f4.d dVar : procList) {
                    if (!kotlin.jvm.internal.o.b(z9.f182649a, dVar.f225779b) && !kotlin.jvm.internal.o.b(z9.f182650b, dVar.f225779b)) {
                        Object obj2 = dVar.f225778a;
                        kotlin.jvm.internal.o.d(obj2);
                        int iIntValue = ((Number) obj2).intValue();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(iIntValue));
                        Object obj3 = new Object();
                        Collections.reverse(arrayList);
                        ie0.a.d(obj3, arrayList.toArray(), "com/tencent/mm/matrix/battery/accumulate/ProcLifeRecycler$RecycleTask$recycle$2$1", "onCallback", "(Lcom/tencent/mm/ipcinvoker/type/IPCVoid;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                        Process.killProcess(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(obj3, "com/tencent/mm/matrix/battery/accumulate/ProcLifeRecycler$RecycleTask$recycle$2$1", "onCallback", "(Lcom/tencent/mm/ipcinvoker/type/IPCVoid;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    }
                }
                Thread.sleep(1000L);
            } catch (Exception unused2) {
            }
            r4.G().putInt("battery-accproclife-lastpid-recycle-test", Process.myPid());
        }
        r4.G().putInt("battery-accproclife-lastpid-recycle", Process.myPid());
        r4.G().putLong("battery-accproclife-suicide-last-ms", System.currentTimeMillis());
        p1 p1VarA2 = p1.f254161d.a();
        int iN = a3.f254075d.a().n();
        boolean z16 = this.f254194f;
        p1VarA2.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Manager", "#recycleMainPoc", null);
        if (z16 && !p1VarA2.f254165c) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Manager", "skip recycle: non-quiet launching", null);
            return;
        }
        k4 k4Var = k4.f231100a;
        if (((Boolean) k4.f231101b.getValue()).booleanValue() && com.tencent.mm.sdk.platformtools.a3.q()) {
            r4.G().putBoolean("key_process_track_starting", true);
        }
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
        kotlin.jvm.internal.o.f(appTasks, "getAppTasks(...)");
        for (ActivityManager.AppTask appTask : appTasks) {
            ComponentName componentName = appTask.getTaskInfo().topActivity;
            if (kotlin.jvm.internal.o.b(componentName != null ? componentName.getClassName() : null, "com.tencent.mm.ui.LauncherUI")) {
                appTask.setExcludeFromRecents(true);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Manager", "bye! mode=" + iN, null);
        if (iN == 1) {
            int iMyPid = Process.myPid();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(iMyPid));
            Object obj4 = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj4, arrayList2.toArray(), "com/tencent/mm/matrix/battery/accumulate/ProcLifeManager", "suicide", "(I)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            Process.killProcess(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(obj4, "com/tencent/mm/matrix/battery/accumulate/ProcLifeManager", "suicide", "(I)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            return;
        }
        if (iN != 2) {
            if (iN == 3) {
                Runtime.getRuntime().exit(0);
                return;
            } else if (iN != 4) {
                Runtime.getRuntime().exit(0);
                return;
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(n1.f254146d);
                return;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Object obj5 = new Object();
        Collections.reverse(arrayList3);
        ie0.a.d(obj5, arrayList3.toArray(), "com/tencent/mm/matrix/battery/accumulate/ProcLifeManager", "suicide", "(I)V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(obj5, "com/tencent/mm/matrix/battery/accumulate/ProcLifeManager", "suicide", "(I)V", "java/lang/System_EXEC_", "exit", "(I)V");
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }
}

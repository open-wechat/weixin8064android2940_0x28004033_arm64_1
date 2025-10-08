package gl0;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Process;
import com.tencent.mm.vfs.u6;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class e2 extends j2 {
    public e2() {
        super(1);
    }

    @Override // gl0.j2
    public boolean a() {
        boolean z16;
        int i16;
        boolean z17;
        BufferedReader bufferedReader;
        String line;
        if (!j2.f254112b.a()) {
            return false;
        }
        p1 p1VarA = p1.f254161d.a();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        p1VarA.getClass();
        Iterator it = p1VarA.h(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) it.next();
            if (runningTaskInfo.numActivities > 0) {
                String packageName = context.getPackageName();
                ComponentName componentName = runningTaskInfo.topActivity;
                if (componentName != null && kotlin.jvm.internal.o.b(packageName, componentName.getPackageName())) {
                    z16 = true;
                    break;
                }
            }
        }
        p1 p1VarA2 = p1.f254161d.a();
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        p1VarA2.getClass();
        Iterator it5 = p1VarA2.g(context2).iterator();
        while (true) {
            if (!it5.hasNext()) {
                i16 = -1;
                break;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) it5.next();
            if (runningAppProcessInfo.pid == Process.myPid()) {
                i16 = runningAppProcessInfo.importance;
                break;
            }
        }
        p1.f254161d.a().getClass();
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new u6("/proc/self/cgroup")));
        } catch (Throwable unused) {
        }
        do {
            try {
                line = bufferedReader.readLine();
                kotlin.jvm.internal.o.d(line);
                if (!wk5.n0.A(line, "top-app", false, 2, null) && !wk5.n0.A(line, "foreground", false, 2, null)) {
                    if (wk5.n0.A(line, "background", false, 2, null)) {
                        break;
                    }
                }
                ai5.b.a(bufferedReader, null);
                z17 = true;
                break;
            } finally {
            }
        } while (!wk5.n0.A(line, "restricted", false, 2, null));
        ai5.b.a(bufferedReader, null);
        z17 = false;
        boolean z18 = !z16 || ((i16 <= 0 || i16 > 100) && !z17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "quiet launch: " + z18 + ", top=" + z16 + ", importance=" + i16 + ", cgroup=" + z17, null);
        if (!z18) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "abort: quietLaunching=false", null);
            return false;
        }
        t tVar = t0.f254211j;
        t0 t0Var = t0.f254212k;
        if (t0Var.i().getAccContinuousRecycleCount() < 5 || t0Var.i().getAccDeadDuringMs() / t0Var.i().getAccContinuousRecycleCount() > 10000) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: too many recycle-wakeup, deadMs=" + t0Var.i().getAccDeadDuringMs() + ", continuousCount=" + t0Var.i().getAccContinuousRecycleCount(), null);
        return false;
    }

    @Override // gl0.j2
    public t2 b() {
        List listQ0;
        boolean zIsEmpty;
        h1 h1Var = p1.f254161d;
        synchronized (((List) h1Var.a().f254164b.getValue())) {
            listQ0 = ph5.n0.Q0((List) h1Var.a().f254164b.getValue());
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#recyclingContinuous: quietLaunching=" + h1Var.a().f254165c + ", pullUpActionList=" + listQ0, null);
        if (!a()) {
            return null;
        }
        if (!h1Var.a().f254165c) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: not-quiet-launching", null);
            return null;
        }
        if (listQ0.isEmpty()) {
            zIsEmpty = false;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listQ0) {
                if (!ph5.c0.i("light_push_notify", "light_push_too_many_push", "light_push_too_many_msg_group").contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
            zIsEmpty = ph5.n0.Q0(arrayList).isEmpty();
        }
        if (zIsEmpty) {
            return a3.b(a3.f254075d.a(), this.f254121a);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: continuous recycle not supported:" + listQ0, null);
        return null;
    }
}

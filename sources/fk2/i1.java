package fk2;

import android.app.ActivityManager;
import android.os.Debug;
import android.os.Process;
import com.tencent.tinker.loader.hotplug.EnvConsts;

/* loaded from: classes3.dex */
public final class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f230362d;

    public i1(h1 h1Var) {
        this.f230362d = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g1 g1Var = new g1();
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        Debug.MemoryInfo[] processMemoryInfo = ((ActivityManager) systemService).getProcessMemoryInfo(new int[]{Process.myPid()});
        if (processMemoryInfo != null && processMemoryInfo.length == 1) {
            Debug.MemoryInfo memoryInfo = processMemoryInfo[0];
            g1Var.f230333a = memoryInfo.getTotalPss();
            g1Var.f230334b = memoryInfo.dalvikPss;
            g1Var.f230335c = memoryInfo.nativePss;
        }
        h1 h1Var = this.f230362d;
        if (h1Var != null) {
            com.tencent.mm.plugin.finder.live.view.e0 e0Var = (com.tencent.mm.plugin.finder.live.view.e0) h1Var;
            ah0.v.V(new com.tencent.mm.plugin.finder.live.view.d0(g1Var, e0Var.f109895a, e0Var.f109896b));
        }
    }
}

package ce0;

import android.app.ActivityManager;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class f extends de5.b {

    /* renamed from: e */
    public final /* synthetic */ g f23161e;

    public f(g gVar) {
        this.f23161e = gVar;
    }

    @Override // de5.g
    public String getKey() {
        return "Handle_Monitor_mem_cpu";
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        synchronized (this.f23161e.f23168h) {
            g gVar = this.f23161e;
            if (gVar.f23166f) {
                Iterator it = gVar.f23165e.values().iterator();
                while (it.hasNext()) {
                    c cVar = (c) ((b) it.next());
                    List list = cVar.f23147b;
                    if (list != null && ((ArrayList) list).size() <= 10000 && (context = cVar.f23146a) != null) {
                        ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryInfo(new ActivityManager.MemoryInfo());
                        double d16 = ((r5.totalMem - r5.availMem) / 1024.0d) / 1024.0d;
                        cVar.f23149d = Math.min(d16, cVar.f23149d);
                        ((ArrayList) list).add(Double.valueOf(d16));
                    }
                }
            } else {
                m2.s("MicroMsg.PerformanceMonitor", "hy: already stopped", null);
                b();
            }
        }
    }
}

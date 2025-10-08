package pl3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.repairer.ui.RepairerBlockDetectUI;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f328213d;

    public h(i iVar) {
        this.f328213d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f328213d;
        long j16 = iVar.f328224e;
        long j17 = iVar.f328226g;
        StackTraceElement[] stackTrace = iVar.f328222c.getStackTrace();
        kotlin.jvm.internal.o.f(stackTrace, "getStackTrace(...)");
        c cVar = new c(j16, j17, stackTrace);
        f fVar = i.f328217j;
        fVar.a().add(cVar);
        RepairerBlockDetectUI repairerBlockDetectUI = iVar.f328225f;
        if (repairerBlockDetectUI != null) {
            f0 f0Var = new f0(fVar.a().size() + 1, cVar);
            WxRecyclerView wxRecyclerViewB = repairerBlockDetectUI.L6().b();
            kotlin.jvm.internal.o.f(wxRecyclerViewB, "getRecyclerView(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewB);
            if (mvvmListA != null) {
                MvvmList.p(mvvmListA, f0Var, false, 2, null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Repairer.BlockDetect", "dumpMainThreadStack", null);
    }
}

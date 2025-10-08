package ou0;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.plugin.report.service.g0;
import dl.s2;

/* loaded from: classes6.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CheckResUpdateCacheFileEvent f322462d;

    public a(b bVar, CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent) {
        this.f322462d = checkResUpdateCacheFileEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        g0.INSTANCE.z(933L, 12L);
        j jVarB = j.b();
        s2 s2Var = this.f322462d.f51400g;
        jVarB.d(s2Var.f214048c, s2Var.f214046a, s2Var.f214047b, s2Var.f214049d);
    }
}

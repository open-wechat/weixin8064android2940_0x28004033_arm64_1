package uz1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f377023d;

    public f(q qVar) {
        this.f377023d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f377023d;
        qVar.f377048p = q.b(qVar);
        if (!this.f377023d.f377048p) {
            g0.INSTANCE.idkeyStat(917L, this.f377023d.G == 1 ? 3L : 39L, 1L, false);
            q qVar2 = this.f377023d;
            qVar2.f377048p = q.b(qVar2);
        }
        g0.INSTANCE.idkeyStat(917L, this.f377023d.G == 1 ? 2L : 38L, 1L, false);
        x3.h(new e(this));
    }
}

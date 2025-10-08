package ah1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f3423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3424e;

    public m0(a1 a1Var, long j16) {
        this.f3423d = a1Var;
        this.f3424e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List listJ = com.tencent.mm.plugin.backup.roambackup.q0.f87256a.j(true);
        ArrayList arrayList = new ArrayList();
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(((ih1.d) it.next()).e());
        }
        com.tencent.wechat.aff.affroam.g0 g0Var = this.f3423d.f3310b;
        if (g0Var != null) {
            g0Var.F(this.f3424e, arrayList);
        }
    }
}

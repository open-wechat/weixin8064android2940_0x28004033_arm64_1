package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerXLogUI;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class g6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerXLogUI f24828d;

    public g6(RepairerXLogUI repairerXLogUI) {
        this.f24828d = repairerXLogUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterable iterableT = w6.t(vj0.b.h0(), false);
        if (iterableT != null) {
            Iterator it = iterableT.iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.vfs.x1) it.next()).a();
            }
        }
        RepairerXLogUI repairerXLogUI = this.f24828d;
        repairerXLogUI.runOnUiThread(new f6(repairerXLogUI));
    }
}

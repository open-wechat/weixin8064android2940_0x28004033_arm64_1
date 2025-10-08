package tx1;

import android.app.Activity;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public class j0 implements px1.k {

    /* renamed from: a */
    public final /* synthetic */ l0 f367948a;

    public j0(l0 l0Var) {
        this.f367948a = l0Var;
    }

    @Override // px1.k
    public void a(ViewGroup viewGroup, int i16) {
        int i17;
        l0 l0Var = this.f367948a;
        px1.f fVar = l0Var.f367957b;
        l0Var.getClass();
        if (i16 != 0) {
            i17 = 1;
            if (i16 != 1) {
                i17 = 2;
                if (i16 != 2) {
                    i17 = -1;
                }
            }
        } else {
            i17 = 0;
        }
        fVar.q(viewGroup, i17);
    }

    @Override // px1.k
    public void b(ViewGroup viewGroup, int i16, int i17, int i18, int i19, int i26) {
        l0 l0Var = this.f367948a;
        WeakReference weakReference = l0Var.f367958c;
        if (weakReference == null) {
            return;
        }
        Activity activity = (Activity) weakReference.get();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            m2.o("HABBYGE-MALI.FinderTimelineMonitor", "FinderTimelineMonitor, onScroll, is NULL or finishing", new Object[0]);
        } else {
            l0Var.f367957b.p(activity, viewGroup, i16, i17, i26);
        }
    }
}

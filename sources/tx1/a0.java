package tx1;

import android.app.Activity;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class a0 implements px1.k {

    /* renamed from: a */
    public final /* synthetic */ c0 f367898a;

    public a0(c0 c0Var) {
        this.f367898a = c0Var;
    }

    @Override // px1.k
    public void a(ViewGroup viewGroup, int i16) {
        int i17;
        c0 c0Var = this.f367898a;
        px1.f fVar = c0Var.f367904b;
        c0Var.getClass();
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
        c0 c0Var = this.f367898a;
        WeakReference weakReference = c0Var.f367905c;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            m2.o("HABBYGE-MALI.FinderMachineMonitor", "onScroll, is NULL or finishing", new Object[0]);
        } else {
            c0Var.f367904b.p(activity, viewGroup, i16, i17, i26);
        }
    }
}

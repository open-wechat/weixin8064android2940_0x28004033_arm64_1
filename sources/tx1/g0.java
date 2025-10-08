package tx1;

import android.app.Activity;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public class g0 implements px1.k {

    /* renamed from: a */
    public final /* synthetic */ i0 f367934a;

    public g0(i0 i0Var) {
        this.f367934a = i0Var;
    }

    @Override // px1.k
    public void a(ViewGroup viewGroup, int i16) {
        int i17;
        i0 i0Var = this.f367934a;
        px1.f fVar = i0Var.f367943b;
        i0Var.getClass();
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
        i0 i0Var = this.f367934a;
        WeakReference weakReference = i0Var.f367944c;
        if (weakReference == null) {
            return;
        }
        Activity activity = (Activity) weakReference.get();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            m2.o("HABBYGE-MALI.FinderSearchMonitor", "FinderSearchMonitor, onScroll, is NULL or finishing", new Object[0]);
        } else {
            i0Var.f367943b.p(activity, viewGroup, i16, i17, i26);
        }
    }
}

package tx1;

import android.app.Activity;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public class m0 implements px1.k {

    /* renamed from: a */
    public final /* synthetic */ o0 f367962a;

    public m0(o0 o0Var) {
        this.f367962a = o0Var;
    }

    @Override // px1.k
    public void a(ViewGroup viewGroup, int i16) {
        int i17;
        o0 o0Var = this.f367962a;
        px1.f fVar = o0Var.f367971b;
        o0Var.getClass();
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
        o0 o0Var = this.f367962a;
        WeakReference weakReference = o0Var.f367972c;
        if (weakReference == null) {
            return;
        }
        Activity activity = (Activity) weakReference.get();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            m2.o("HABBYGE-MALI.FinderTopicMonitor", "FinderTopicMonitor, onScroll, is NULL or finishing", new Object[0]);
        } else {
            o0Var.f367971b.p(activity, viewGroup, i16, i17, i26);
        }
    }
}

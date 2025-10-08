package tx1;

import android.app.Activity;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class o implements px1.k {

    /* renamed from: a */
    public final /* synthetic */ q f367969a;

    public o(q qVar) {
        this.f367969a = qVar;
    }

    @Override // px1.k
    public void a(ViewGroup viewGroup, int i16) {
        int i17;
        q qVar = this.f367969a;
        px1.f fVar = qVar.f367977b;
        qVar.getClass();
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
        q qVar = this.f367969a;
        WeakReference weakReference = qVar.f367978c;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            qVar.f367977b.p(activity, viewGroup, i16, i17, i26);
            return;
        }
        StringBuilder sb6 = new StringBuilder("onScroll, is NULL or finishing: ");
        sb6.append(activity != null ? activity.getClass().getName() : null);
        m2.o("HABBYGE-MALI.FinderFollowMonitor", sb6.toString(), new Object[0]);
    }
}

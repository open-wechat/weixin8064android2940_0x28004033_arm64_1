package tx1;

import android.app.Activity;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class r implements px1.k {

    /* renamed from: a */
    public final /* synthetic */ t f367981a;

    public r(t tVar) {
        this.f367981a = tVar;
    }

    @Override // px1.k
    public void a(ViewGroup viewGroup, int i16) {
        int i17;
        t tVar = this.f367981a;
        px1.f fVar = tVar.f367984b;
        tVar.getClass();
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
        t tVar = this.f367981a;
        WeakReference weakReference = tVar.f367985c;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            m2.o("HABBYGE-MALI.FinderFriendMonitor", "onScroll, is NULL or finishing", new Object[0]);
        } else {
            tVar.f367984b.p(activity, viewGroup, i16, i17, i26);
        }
    }
}

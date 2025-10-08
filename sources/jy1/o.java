package jy1;

import android.app.Activity;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public class o implements px1.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f284674a;

    public o(q qVar) {
        this.f284674a = qVar;
    }

    @Override // px1.k
    public void a(ViewGroup listView, int i16) {
        q qVar = this.f284674a;
        qVar.getClass();
        int i17 = i16 != 0 ? i16 != 1 ? i16 != 2 ? -1 : 2 : 1 : 0;
        qVar.f284682i = i17;
        if (i17 == 1) {
            try {
                qVar.f284686p = ((Integer) qVar.f284685o.get(listView)).intValue();
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.SnsMonitor", e16, "beginScrollState", new Object[0]);
            }
        } else if (i17 == 2) {
            qVar.e(listView);
        } else if (i17 == 0) {
            qVar.f284687q = 0;
        }
        j jVarB = qVar.b(qVar.f284677d);
        if (jVarB != null) {
            kotlin.jvm.internal.o.g(listView, "listView");
            px1.f fVar = jVarB.f284639d;
            if (fVar != null) {
                fVar.q(listView, i17);
            }
        }
    }

    @Override // px1.k
    public void b(ViewGroup listView, int i16, int i17, int i18, int i19, int i26) {
        q qVar = this.f284674a;
        WeakReference weakReference = qVar.f284679f;
        if (weakReference == null) {
            return;
        }
        Activity activity = (Activity) weakReference.get();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            m2.o("HABBYGE-MALI.SnsMonitor", "SnsMonitor onScroll is NULL or finishing", new Object[0]);
            return;
        }
        if (qVar.f284682i == 1) {
            qVar.e(listView);
        }
        j jVarB = qVar.b(qVar.f284677d);
        if (jVarB != null) {
            int i27 = qVar.f284687q;
            kotlin.jvm.internal.o.g(listView, "listView");
            px1.f fVar = jVarB.f284639d;
            if (fVar != null) {
                fVar.p(activity, listView, i16, i17, i27);
            }
        }
    }
}

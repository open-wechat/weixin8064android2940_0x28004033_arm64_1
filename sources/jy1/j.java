package jy1;

import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import rd5.t0;
import wq4.yx5;

/* loaded from: classes14.dex */
public final class j extends t2 {

    /* renamed from: d */
    public px1.f f284639d;

    /* renamed from: e */
    public WeakReference f284640e;

    /* renamed from: f */
    public String f284641f = "";

    /* renamed from: g */
    public long f284642g;

    public final void a(String sessionPageName, long j16) {
        Activity activity;
        kotlin.jvm.internal.o.g(sessionPageName, "sessionPageName");
        c(sessionPageName, j16);
        WeakReference weakReference = this.f284640e;
        if (weakReference == null || (activity = (Activity) weakReference.get()) == null) {
            return;
        }
        px1.f fVar = this.f284639d;
        if (fVar != null) {
            fVar.n(0, activity);
        }
        m2.j("MicroMsg.RecycleViewFeedMonitor", "curSessionPage: " + this.f284641f + ", startMonitor: " + this.f284639d, null);
    }

    public final void b() {
        px1.f fVar = this.f284639d;
        if (fVar != null) {
            fVar.n(1, null);
        }
        m2.j("MicroMsg.RecycleViewFeedMonitor", "curSessionPage: " + this.f284641f + ", stopMonitor: " + this.f284639d, null);
    }

    public final void c(String sessionName, long j16) {
        px1.f fVar;
        kotlin.jvm.internal.o.g(sessionName, "sessionName");
        if (this.f284642g == 0) {
            this.f284642g = j16;
            m2.j("MicroMsg.RecycleViewFeedMonitor", "updateAppInTime: " + this.f284642g + ", " + sessionName, null);
            if (q.c(sessionName) || (fVar = this.f284639d) == null || Long.valueOf(j16).longValue() - fVar.f331651h <= 30000) {
                return;
            }
            fVar.f331661r = false;
            m2.j("HABBYGE-MALI.FeedMonitor", "checkOtherPageAppIn: last sessionEnd", null);
            String strD = ay1.c.g().d();
            String strC = by1.j.c();
            fVar.j();
            x3.h(new px1.b(fVar, fVar.f331661r, strD, strC));
            ((t0) t0.f344539d).j(new px1.d(fVar), 500L);
        }
    }

    public final void d(String sessionName, long j16) {
        px1.f fVar;
        yx5 yx5Var;
        kotlin.jvm.internal.o.g(sessionName, "sessionName");
        long j17 = this.f284642g;
        if (j17 != 0) {
            long j18 = j16 - j17;
            px1.f fVar2 = this.f284639d;
            if (fVar2 != null && fVar2.f331646c == 0 && (yx5Var = fVar2.f331650g) != null) {
                long j19 = yx5Var.f415602e + j18;
                yx5Var.f415602e = j19;
                m2.j("HABBYGE-MALI.FeedMonitor", "updateTimeLineFrontStayTime, frontTime: %d", Long.valueOf(j19));
            }
            this.f284642g = 0L;
            m2.j("MicroMsg.RecycleViewFeedMonitor", "updateAppOutTime: " + j16, null);
            if (q.c(sessionName) || (fVar = this.f284639d) == null) {
                return;
            }
            fVar.f331651h = Long.valueOf(j16).longValue();
        }
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        int i17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/hellhound/ext/sns/RecycleViewFeedMonitor", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        px1.f fVar = this.f284639d;
        if (fVar != null) {
            q.a().getClass();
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
            fVar.q(recyclerView, i17);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/expt/hellhound/ext/sns/RecycleViewFeedMonitor", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x009f  */
    @Override // androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrolled(androidx.recyclerview.widget.RecyclerView r11, int r12, int r13) {
        /*
            r10 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/expt/hellhound/ext/sns/RecycleViewFeedMonitor"
            java.lang.String r1 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
            java.lang.String r2 = "onScrolled"
            java.lang.String r3 = "(Landroidx/recyclerview/widget/RecyclerView;II)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r11)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r4.add(r12)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r13)
            r4.add(r12)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r10
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            java.lang.String r12 = "recyclerView"
            kotlin.jvm.internal.o.g(r11, r12)
            java.lang.ref.WeakReference r12 = r10.f284640e
            java.lang.String r0 = "(Landroidx/recyclerview/widget/RecyclerView;II)V"
            java.lang.String r1 = "onScrolled"
            java.lang.String r2 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
            java.lang.String r3 = "com/tencent/mm/plugin/expt/hellhound/ext/sns/RecycleViewFeedMonitor"
            if (r12 == 0) goto Laa
            java.lang.Object r12 = r12.get()
            r5 = r12
            android.app.Activity r5 = (android.app.Activity) r5
            if (r5 == 0) goto Laa
            androidx.recyclerview.widget.RecyclerView$LayoutManager r12 = r11.getLayoutManager()
            boolean r4 = r12 instanceof androidx.recyclerview.widget.LinearLayoutManager
            r6 = 0
            if (r4 != 0) goto L4f
            r12 = r6
            goto L51
        L4f:
            androidx.recyclerview.widget.LinearLayoutManager r12 = (androidx.recyclerview.widget.LinearLayoutManager) r12
        L51:
            r4 = -1
            if (r12 == 0) goto L68
            int r4 = r12.w()     // Catch: java.lang.Exception -> L5c
            r12.getItemCount()     // Catch: java.lang.Exception -> L5c
            goto L68
        L5c:
            r12 = move-exception
            java.lang.String r7 = "onScrolled: "
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.String r8 = "MicroMsg.RecycleViewFeedMonitor"
            com.tencent.mm.sdk.platformtools.m2.e(r8, r7, r12)
        L68:
            r7 = r4
            r11.getChildCount()
            boolean r12 = r5.isFinishing()
            if (r12 != 0) goto La6
            boolean r12 = r5.isDestroyed()
            if (r12 == 0) goto L79
            goto La6
        L79:
            px1.f r4 = r10.f284639d
            if (r4 == 0) goto Laa
            int r12 = r11.getChildCount()
            androidx.recyclerview.widget.RecyclerView$LayoutManager r8 = r11.getLayoutManager()
            boolean r9 = r8 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r9 != 0) goto L8a
            goto L8d
        L8a:
            r6 = r8
            androidx.recyclerview.widget.LinearLayoutManager r6 = (androidx.recyclerview.widget.LinearLayoutManager) r6
        L8d:
            if (r6 == 0) goto L9f
            int r8 = r6.w()     // Catch: java.lang.Exception -> L9f
            int r6 = r6.y()     // Catch: java.lang.Exception -> L9f
            int r6 = r6 - r8
            int r6 = r6 + 1
            if (r6 <= r12) goto L9d
            goto L9f
        L9d:
            r8 = r6
            goto La0
        L9f:
            r8 = r12
        La0:
            r6 = r11
            r9 = r13
            r4.p(r5, r6, r7, r8, r9)
            goto Laa
        La6:
            ie0.a.h(r10, r3, r2, r1, r0)
            return
        Laa:
            ie0.a.h(r10, r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jy1.j.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}

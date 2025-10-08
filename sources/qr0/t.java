package qr0;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import java.util.ArrayList;
import ph5.c0;
import pq0.a0;

/* loaded from: classes12.dex */
public final class t extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final BaseTimelineView f339238d;

    /* renamed from: e, reason: collision with root package name */
    public final r f339239e;

    /* renamed from: f, reason: collision with root package name */
    public final int f339240f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f339241g;

    /* renamed from: h, reason: collision with root package name */
    public int f339242h;

    /* renamed from: i, reason: collision with root package name */
    public int f339243i;

    /* renamed from: m, reason: collision with root package name */
    public double f339244m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f339245n;

    public t(BaseTimelineView timelineView, r callback, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(timelineView, "timelineView");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f339238d = timelineView;
        this.f339239e = callback;
        this.f339240f = i16;
        this.f339241g = z16;
    }

    public final double a() {
        mq0.h timelineLayoutCalc;
        BaseTimelineView baseTimelineView = this.f339238d;
        a0 timelineVM = baseTimelineView.getTimelineVM();
        double dWidth = 0.0d;
        if (timelineVM == null || (timelineLayoutCalc = baseTimelineView.getTimelineLayoutCalc()) == null) {
            return 0.0d;
        }
        int i16 = 0;
        for (Object obj : timelineVM.f329777g.f329857e) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            dWidth += timelineLayoutCalc.b(((pq0.r) obj).f329848b, false).width();
            i16 = i17;
        }
        return ((dWidth + baseTimelineView.getInsets().f419668a) + baseTimelineView.getInsets().f419670c) - this.f339240f;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:8|62|9|(3:12|(2:14|(2:69|30)(10:67|23|58|(1:25)(1:26)|27|60|34|41|(3:47|(1:49)(1:50)|51)|52))(3:65|31|32)|10)|64|33|60|34|41|(5:43|45|47|(0)(0)|51)|52) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(double r16) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qr0.t.b(double):void");
    }

    public final void c(double d16) {
        if (this.f339242h == 0) {
            if (this.f339244m == d16) {
                return;
            }
            this.f339243i = 0;
            this.f339242h = 0;
            if (d16 < 0.0d) {
                d16 = 0.0d;
            }
            double dA = a();
            if (d16 > dA) {
                d16 = dA;
            }
            e(d16, s.f339234d);
            ((g) this.f339239e).a(0, -fi5.d.a(d16), false);
        }
    }

    public final void d(double d16, boolean z16) {
        if (this.f339242h == 0) {
            if (!(this.f339244m == d16) || z16) {
                if (d16 < 0.0d) {
                    d16 = 0.0d;
                }
                double dA = a();
                if (d16 > dA) {
                    d16 = dA;
                }
                this.f339243i = 0;
                this.f339242h = 0;
                this.f339244m = d16;
                e(d16, s.f339234d);
                b(d16);
            }
        }
    }

    public final void e(double d16, s sVar) {
        sVar.name();
        this.f339244m = d16;
        g gVar = (g) this.f339239e;
        gVar.getClass();
        BaseTimelineView baseTimelineView = gVar.f339194a;
        b bVar = baseTimelineView.f65627p;
        if (bVar != null) {
            bVar.a(d16, sVar);
        }
        gVar.f339195b.f306224f = d16;
        baseTimelineView.j();
        baseTimelineView.getRecyclerView().C0();
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/widgets/timelineview/TimelineScrollHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        g gVar = (g) this.f339239e;
        gVar.getClass();
        a aVar = gVar.f339194a.f65629r;
        if (aVar != null) {
            aVar.a(i16);
        }
        this.f339243i = this.f339242h;
        this.f339242h = i16;
        if (i16 == 0) {
            e(this.f339244m, s.f339236f);
        }
        this.f339245n = true;
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/widgets/timelineview/TimelineScrollHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/widgets/timelineview/TimelineScrollHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        recyclerView.getScrollState();
        double d16 = this.f339244m + i16;
        this.f339244m = d16;
        if (d16 < 0.0d) {
            d16 = 0.0d;
        }
        double dA = a();
        if (d16 > dA) {
            d16 = dA;
        }
        this.f339244m = d16;
        boolean z16 = this.f339242h == 0;
        if (!z16 || this.f339243i != 0) {
            if (z16) {
                this.f339243i = 0;
            }
            s sVar = z16 ? s.f339236f : s.f339235e;
            if (this.f339245n) {
                double d17 = d16 >= 0.0d ? d16 : 0.0d;
                double dA2 = a();
                if (d17 > dA2) {
                    d17 = dA2;
                }
                e(d17, s.f339234d);
                b(d17);
                this.f339245n = false;
            }
            e(this.f339244m, sVar);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/widgets/timelineview/TimelineScrollHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}

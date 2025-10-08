package q55;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.widget.sortlist.DragSortListView;

/* loaded from: classes12.dex */
public class r extends t {

    /* renamed from: p, reason: collision with root package name */
    public float f333415p;

    /* renamed from: q, reason: collision with root package name */
    public float f333416q;

    /* renamed from: r, reason: collision with root package name */
    public float f333417r;

    /* renamed from: s, reason: collision with root package name */
    public int f333418s;

    /* renamed from: t, reason: collision with root package name */
    public int f333419t;

    /* renamed from: u, reason: collision with root package name */
    public int f333420u;

    /* renamed from: v, reason: collision with root package name */
    public int f333421v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ DragSortListView f333422w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(DragSortListView dragSortListView, float f16, int i16, e eVar) {
        super(dragSortListView, f16, i16, null);
        this.f333422w = dragSortListView;
        this.f333418s = -1;
        this.f333419t = -1;
    }

    @Override // q55.t
    public void a() {
        DragSortListView dragSortListView = this.f333422w;
        dragSortListView.l(dragSortListView.f199094s - dragSortListView.getHeaderViewsCount());
    }

    @Override // q55.t
    public void b(float f16, float f17) {
        View childAt;
        float f18 = 1.0f - f17;
        DragSortListView dragSortListView = this.f333422w;
        int firstVisiblePosition = dragSortListView.getFirstVisiblePosition();
        View childAt2 = dragSortListView.getChildAt(this.f333420u - firstVisiblePosition);
        if (dragSortListView.f199109y1) {
            float fUptimeMillis = (SystemClock.uptimeMillis() - this.f333423d) / 1000.0f;
            if (fUptimeMillis == 0.0f) {
                return;
            }
            float f19 = dragSortListView.f199111z1 * fUptimeMillis;
            int width = dragSortListView.getWidth();
            float f26 = dragSortListView.f199111z1;
            float f27 = (f26 > 0.0f ? 1 : -1) * fUptimeMillis;
            float f28 = width;
            dragSortListView.f199111z1 = f26 + (f27 * f28);
            float f29 = this.f333415p + f19;
            this.f333415p = f29;
            dragSortListView.f199078e.x = (int) f29;
            if (f29 < f28 && f29 > (-width)) {
                this.f333423d = SystemClock.uptimeMillis();
                dragSortListView.k(true);
                return;
            }
        }
        if (childAt2 != null) {
            if (this.f333418s == -1) {
                this.f333418s = dragSortListView.p(this.f333420u, childAt2, false);
                this.f333416q = childAt2.getHeight() - this.f333418s;
            }
            int iMax = Math.max((int) (this.f333416q * f18), 1);
            ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
            layoutParams.height = this.f333418s + iMax;
            childAt2.setLayoutParams(layoutParams);
        }
        int i16 = this.f333421v;
        if (i16 == this.f333420u || (childAt = dragSortListView.getChildAt(i16 - firstVisiblePosition)) == null) {
            return;
        }
        if (this.f333419t == -1) {
            this.f333419t = dragSortListView.p(this.f333421v, childAt, false);
            this.f333417r = childAt.getHeight() - this.f333419t;
        }
        int iMax2 = Math.max((int) (f18 * this.f333417r), 1);
        ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
        layoutParams2.height = this.f333419t + iMax2;
        childAt.setLayoutParams(layoutParams2);
    }

    public void c() {
        this.f333418s = -1;
        this.f333419t = -1;
        DragSortListView dragSortListView = this.f333422w;
        this.f333420u = dragSortListView.f199087p;
        this.f333421v = dragSortListView.f199090q;
        dragSortListView.f199110z = 1;
        this.f333415p = dragSortListView.f199078e.x;
        if (!dragSortListView.f199109y1) {
            dragSortListView.h();
            return;
        }
        float width = dragSortListView.getWidth() * 2.0f;
        float f16 = dragSortListView.f199111z1;
        if (f16 == 0.0f) {
            dragSortListView.f199111z1 = (this.f333415p >= 0.0f ? 1 : -1) * width;
            return;
        }
        float f17 = width * 2.0f;
        if (f16 < 0.0f) {
            float f18 = -f17;
            if (f16 > f18) {
                dragSortListView.f199111z1 = f18;
                return;
            }
        }
        if (f16 <= 0.0f || f16 >= f17) {
            return;
        }
        dragSortListView.f199111z1 = f17;
    }
}

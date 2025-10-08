package q55;

import android.graphics.Point;
import android.view.View;
import com.tencent.mm.ui.widget.sortlist.DragSortListView;

/* loaded from: classes12.dex */
public class n extends t {

    /* renamed from: p, reason: collision with root package name */
    public int f333407p;

    /* renamed from: q, reason: collision with root package name */
    public int f333408q;

    /* renamed from: r, reason: collision with root package name */
    public float f333409r;

    /* renamed from: s, reason: collision with root package name */
    public float f333410s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ DragSortListView f333411t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(DragSortListView dragSortListView, float f16, int i16, e eVar) {
        super(dragSortListView, f16, i16, null);
        this.f333411t = dragSortListView;
    }

    @Override // q55.t
    public void a() {
        int i16 = DragSortListView.B1;
        this.f333411t.n();
    }

    @Override // q55.t
    public void b(float f16, float f17) {
        int iC = c();
        DragSortListView dragSortListView = this.f333411t;
        int paddingLeft = dragSortListView.getPaddingLeft();
        Point point = dragSortListView.f199078e;
        float f18 = point.y - iC;
        float f19 = point.x - paddingLeft;
        float f26 = 1.0f - f17;
        if (f26 < Math.abs(f18 / this.f333409r) || f26 < Math.abs(f19 / this.f333410s)) {
            Point point2 = dragSortListView.f199078e;
            point2.y = iC + ((int) (this.f333409r * f26));
            point2.x = dragSortListView.getPaddingLeft() + ((int) (this.f333410s * f26));
            dragSortListView.k(true);
        }
    }

    public final int c() {
        DragSortListView dragSortListView = this.f333411t;
        int firstVisiblePosition = dragSortListView.getFirstVisiblePosition();
        int dividerHeight = (dragSortListView.A + dragSortListView.getDividerHeight()) / 2;
        View childAt = dragSortListView.getChildAt(this.f333407p - firstVisiblePosition);
        if (childAt == null) {
            this.f333430n = true;
            return -1;
        }
        int i16 = this.f333407p;
        int i17 = this.f333408q;
        return i16 == i17 ? childAt.getTop() : i16 < i17 ? childAt.getTop() - dividerHeight : (childAt.getBottom() + dividerHeight) - dragSortListView.B;
    }

    public void d() {
        DragSortListView dragSortListView = this.f333411t;
        this.f333407p = dragSortListView.f199086o;
        this.f333408q = dragSortListView.f199094s;
        dragSortListView.f199110z = 2;
        this.f333409r = dragSortListView.f199078e.y - c();
        this.f333410s = dragSortListView.f199078e.x - dragSortListView.getPaddingLeft();
    }
}

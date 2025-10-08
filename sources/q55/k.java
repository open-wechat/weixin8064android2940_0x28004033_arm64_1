package q55;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.ui.widget.sortlist.DragSortListView;

/* loaded from: classes12.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f333393d;

    /* renamed from: e, reason: collision with root package name */
    public long f333394e;

    /* renamed from: f, reason: collision with root package name */
    public long f333395f;

    /* renamed from: g, reason: collision with root package name */
    public int f333396g;

    /* renamed from: h, reason: collision with root package name */
    public int f333397h;

    /* renamed from: i, reason: collision with root package name */
    public float f333398i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f333399m = false;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ DragSortListView f333400n;

    public k(DragSortListView dragSortListView) {
        this.f333400n = dragSortListView;
    }

    public void b(boolean z16) {
        if (!z16) {
            this.f333393d = true;
        } else {
            this.f333400n.removeCallbacks(this);
            this.f333399m = false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f333393d) {
            this.f333399m = false;
            return;
        }
        DragSortListView dragSortListView = this.f333400n;
        int firstVisiblePosition = dragSortListView.getFirstVisiblePosition();
        int lastVisiblePosition = dragSortListView.getLastVisiblePosition();
        int count = dragSortListView.getCount();
        int paddingTop = dragSortListView.getPaddingTop();
        int height = (dragSortListView.getHeight() - paddingTop) - dragSortListView.getPaddingBottom();
        int iMin = Math.min(dragSortListView.S, dragSortListView.f199080g + dragSortListView.C);
        int iMax = Math.max(dragSortListView.S, dragSortListView.f199080g - dragSortListView.C);
        if (this.f333397h == 0) {
            View childAt = dragSortListView.getChildAt(0);
            if (childAt == null) {
                this.f333399m = false;
                return;
            } else if (firstVisiblePosition == 0 && childAt.getTop() == paddingTop) {
                this.f333399m = false;
                return;
            } else {
                this.f333398i = ((e) dragSortListView.Q).f333388a.P * ((dragSortListView.L - iMax) / dragSortListView.M);
            }
        } else {
            View childAt2 = dragSortListView.getChildAt(lastVisiblePosition - firstVisiblePosition);
            if (childAt2 == null) {
                this.f333399m = false;
                return;
            } else if (lastVisiblePosition == count - 1 && childAt2.getBottom() <= height + paddingTop) {
                this.f333399m = false;
                return;
            } else {
                this.f333398i = -(((e) dragSortListView.Q).f333388a.P * ((iMin - dragSortListView.K) / dragSortListView.N));
            }
        }
        this.f333395f = SystemClock.uptimeMillis();
        int iRound = Math.round(this.f333398i * (r7 - this.f333394e));
        this.f333396g = iRound;
        if (iRound >= 0) {
            this.f333396g = Math.min(height, iRound);
            lastVisiblePosition = firstVisiblePosition;
        } else {
            this.f333396g = Math.max(-height, iRound);
        }
        View childAt3 = dragSortListView.getChildAt(lastVisiblePosition - firstVisiblePosition);
        int top = childAt3.getTop() + this.f333396g;
        if (lastVisiblePosition == 0 && top > paddingTop) {
            top = paddingTop;
        }
        dragSortListView.f199097t1 = true;
        dragSortListView.setSelectionFromTop(lastVisiblePosition, top - paddingTop);
        dragSortListView.layoutChildren();
        dragSortListView.invalidate();
        dragSortListView.f199097t1 = false;
        dragSortListView.j(lastVisiblePosition, childAt3, false);
        this.f333394e = this.f333395f;
        dragSortListView.post(this);
    }
}

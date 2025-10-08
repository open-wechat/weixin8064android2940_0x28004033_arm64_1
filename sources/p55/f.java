package p55;

import android.view.View;
import android.widget.AbsListView;
import android.widget.OverScroller;
import android.widget.ScrollView;
import com.tencent.mm.ui.widget.pulldown.HorizontalNestedBounceView;

/* loaded from: classes12.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final OverScroller f324474d;

    /* renamed from: e, reason: collision with root package name */
    public final View f324475e;

    /* renamed from: f, reason: collision with root package name */
    public int f324476f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ HorizontalNestedBounceView f324477g;

    public f(HorizontalNestedBounceView horizontalNestedBounceView, OverScroller mScroller, View target) {
        kotlin.jvm.internal.o.g(mScroller, "mScroller");
        kotlin.jvm.internal.o.g(target, "target");
        this.f324477g = horizontalNestedBounceView;
        this.f324474d = mScroller;
        this.f324475e = target;
        this.f324476f = mScroller.getCurrX();
    }

    @Override // java.lang.Runnable
    public void run() {
        OverScroller overScroller = this.f324474d;
        boolean zComputeScrollOffset = overScroller.computeScrollOffset();
        int currX = overScroller.getCurrX();
        int i16 = currX - this.f324476f;
        View view = this.f324475e;
        if ((view instanceof AbsListView) || (view instanceof ScrollView)) {
            if (x.f324510j) {
                overScroller.getCurrVelocity();
                b0.b(view);
                b0.a(view);
            }
            HorizontalNestedBounceView horizontalNestedBounceView = this.f324477g;
            if (!zComputeScrollOffset) {
                horizontalNestedBounceView.g(view, 1);
                return;
            }
            if (i16 < 0 && b0.b(view)) {
                horizontalNestedBounceView.f(view, i16, 1, new int[2]);
            } else if (i16 > 0 && b0.a(view)) {
                horizontalNestedBounceView.f(view, i16, 1, new int[2]);
            }
            this.f324476f = currX;
            horizontalNestedBounceView.postOnAnimation(this);
        }
    }
}

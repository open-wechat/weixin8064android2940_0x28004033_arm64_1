package p55;

import android.view.View;
import android.widget.AbsListView;
import android.widget.OverScroller;
import android.widget.ScrollView;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;

/* loaded from: classes12.dex */
public final class y implements Runnable {

    /* renamed from: d */
    public final OverScroller f324511d;

    /* renamed from: e */
    public final View f324512e;

    /* renamed from: f */
    public int f324513f;

    /* renamed from: g */
    public final /* synthetic */ NestedBounceView f324514g;

    public y(NestedBounceView nestedBounceView, OverScroller mScroller, View target) {
        kotlin.jvm.internal.o.g(mScroller, "mScroller");
        kotlin.jvm.internal.o.g(target, "target");
        this.f324514g = nestedBounceView;
        this.f324511d = mScroller;
        this.f324512e = target;
        this.f324513f = mScroller.getCurrY();
    }

    @Override // java.lang.Runnable
    public void run() {
        OverScroller overScroller = this.f324511d;
        boolean zComputeScrollOffset = overScroller.computeScrollOffset();
        int currY = overScroller.getCurrY();
        int i16 = currY - this.f324513f;
        View view = this.f324512e;
        if ((view instanceof AbsListView) || (view instanceof ScrollView)) {
            if (x.f324510j) {
                overScroller.getCurrVelocity();
                b0.b(view);
                b0.a(view);
            }
            NestedBounceView nestedBounceView = this.f324514g;
            if (!zComputeScrollOffset) {
                nestedBounceView.g(view, 1);
                return;
            }
            if (i16 < 0 && b0.b(view)) {
                nestedBounceView.l(view, i16, 1, new int[2]);
            } else if (i16 > 0 && b0.a(view)) {
                nestedBounceView.l(view, i16, 1, new int[2]);
            }
            this.f324513f = currY;
            nestedBounceView.postOnAnimation(this);
        }
    }
}

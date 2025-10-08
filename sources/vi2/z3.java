package vi2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class z3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f382457d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382458e;

    public z3(View view, PostMainUIC postMainUIC) {
        this.f382457d = view;
        this.f382458e = postMainUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("footer.height ");
        View view = this.f382457d;
        sb6.append(view.getHeight());
        sb6.append(", footer.oldHeight ");
        PostMainUIC postMainUIC = this.f382458e;
        sb6.append(postMainUIC.f4().f382409u);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostUI", sb6.toString(), null);
        int visibility = view.getVisibility();
        View.OnLayoutChangeListener onLayoutChangeListener = postMainUIC.X;
        View.OnLayoutChangeListener onLayoutChangeListener2 = postMainUIC.W;
        if (visibility == 0) {
            boolean zHasFocus = postMainUIC.f4().J3().hasFocus();
            boolean zHasFocus2 = postMainUIC.f4().P3().hasFocus();
            if ((zHasFocus || zHasFocus2) && view.getHeight() != postMainUIC.f4().f382409u) {
                postMainUIC.f4().f382409u = view.getHeight();
                postMainUIC.E3(null, false);
            }
            if (zHasFocus) {
                View view2 = postMainUIC.f115612i;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("edtContainer");
                    throw null;
                }
                view2.addOnLayoutChangeListener(onLayoutChangeListener2);
            }
            if (zHasFocus2) {
                View view3 = postMainUIC.f115613m;
                if (view3 != null) {
                    view3.addOnLayoutChangeListener(onLayoutChangeListener);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("shortTitleContainer");
                    throw null;
                }
            }
            return;
        }
        if (view.getVisibility() == 8 || view.getHeight() == 0) {
            postMainUIC.f4().f382409u = 0;
            ScrollView scrollView = postMainUIC.f115610g;
            if (scrollView == null) {
                kotlin.jvm.internal.o.o("scrollView");
                throw null;
            }
            scrollView.scrollTo(0, 0);
            View view4 = postMainUIC.f115611h;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("bottomSpace");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.height = 0;
            layoutParams2.weight = 1.0f;
            View view5 = postMainUIC.f115611h;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("bottomSpace");
                throw null;
            }
            view5.setLayoutParams(layoutParams2);
            View view6 = postMainUIC.f115611h;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("bottomSpace");
                throw null;
            }
            view6.requestLayout();
            View view7 = postMainUIC.f115612i;
            if (view7 == null) {
                kotlin.jvm.internal.o.o("edtContainer");
                throw null;
            }
            view7.removeOnLayoutChangeListener(onLayoutChangeListener2);
            View view8 = postMainUIC.f115613m;
            if (view8 != null) {
                view8.removeOnLayoutChangeListener(onLayoutChangeListener);
            } else {
                kotlin.jvm.internal.o.o("shortTitleContainer");
                throw null;
            }
        }
    }
}

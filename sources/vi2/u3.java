package vi2;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f382417d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382418e;

    public u3(View view, PostMainUIC postMainUIC) {
        this.f382417d = view;
        this.f382418e = postMainUIC;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        StringBuilder sb6 = new StringBuilder("after add view  widgetView:");
        View view = this.f382417d;
        sb6.append(view.getWidth());
        sb6.append(" height:");
        sb6.append(view.getHeight());
        sb6.append("  mediaViewContainer:");
        PostMainUIC postMainUIC = this.f382418e;
        ViewGroup viewGroup = postMainUIC.f115609f;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("mediaViewContainer");
            throw null;
        }
        sb6.append(viewGroup.getWidth());
        sb6.append(" height:");
        ViewGroup viewGroup2 = postMainUIC.f115609f;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("mediaViewContainer");
            throw null;
        }
        sb6.append(viewGroup2.getHeight());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostUI", sb6.toString(), null);
        ViewGroup viewGroup3 = postMainUIC.f115609f;
        if (viewGroup3 == null) {
            kotlin.jvm.internal.o.o("mediaViewContainer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            ViewGroup viewGroup4 = postMainUIC.f115609f;
            if (viewGroup4 == null) {
                kotlin.jvm.internal.o.o("mediaViewContainer");
                throw null;
            }
            float dimension = viewGroup4.getResources().getDimension(R.dimen.f36520d1);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostUI", "topMargin:" + dimension + " originMargin:" + layoutParams2.topMargin, null);
            if (Math.abs(layoutParams2.topMargin - dimension) > 5.0f) {
                layoutParams2.topMargin = (int) dimension;
                ViewGroup viewGroup5 = postMainUIC.f115609f;
                if (viewGroup5 != null) {
                    viewGroup5.setLayoutParams(layoutParams2);
                } else {
                    kotlin.jvm.internal.o.o("mediaViewContainer");
                    throw null;
                }
            }
        }
    }
}

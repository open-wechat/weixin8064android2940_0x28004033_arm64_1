package k83;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.multitalk.ui.widget.CollapseView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class r extends Animation {

    /* renamed from: d */
    public final /* synthetic */ View f287594d;

    /* renamed from: e */
    public final /* synthetic */ int f287595e;

    /* renamed from: f */
    public final /* synthetic */ CollapseView f287596f;

    public r(CollapseView collapseView, View view, int i16) {
        this.f287596f = collapseView;
        this.f287594d = view;
        this.f287595e = i16;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        View view;
        View view2 = this.f287594d;
        CollapseView collapseView = this.f287596f;
        if (f16 == 1.0f) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView$7", "applyTransformation", "(FLandroid/view/animation/Transformation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView$7", "applyTransformation", "(FLandroid/view/animation/Transformation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            collapseView.getClass();
        } else {
            if (f16 >= collapseView.f141509q && (view = collapseView.f141507o) != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView$7", "applyTransformation", "(FLandroid/view/animation/Transformation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView$7", "applyTransformation", "(FLandroid/view/animation/Transformation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = collapseView.f141507o;
            if (view3 != null) {
                float f17 = 1.0f - f16;
                float f18 = ((double) f17) * 2.5d < 1.0d ? 2.5f * f17 : 1.0f;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(Float.valueOf(f18));
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView$7", "applyTransformation", "(FLandroid/view/animation/Transformation;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView$7", "applyTransformation", "(FLandroid/view/animation/Transformation;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            ((LinearLayout.LayoutParams) view2.getLayoutParams()).topMargin = (int) (i1.f287438j * f16);
            ((LinearLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = (int) (i1.f287433e * f16);
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i16 = this.f287595e;
            layoutParams.height = i16 - ((int) (i16 * f16));
        }
        view2.requestLayout();
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}

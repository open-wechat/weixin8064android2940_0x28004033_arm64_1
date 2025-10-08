package p52;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.RingProgressView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a */
    public static final d f324422a = new d();

    public final void a(View itemView, BaseFinderFeed item, boolean z16, boolean z17) {
        int i16;
        int i17;
        RingProgressView ringProgressView;
        o.g(itemView, "itemView");
        o.g(item, "item");
        View viewFindViewById = itemView.findViewById(R.id.l0c);
        View viewFindViewById2 = itemView.findViewById(R.id.l1j);
        View viewFindViewById3 = itemView.findViewById(R.id.orn);
        ViewParent parent = viewFindViewById != null ? viewFindViewById.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewFindViewById == null) {
            i16 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            i16 = 0;
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic", "refresh", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic", "refresh", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById2 == null) {
            i17 = i16;
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            i17 = i16;
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic", "refresh", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(i17)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic", "refresh", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic", "refresh", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(i17)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic", "refresh", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewGroup != null) {
            viewGroup.setVisibility(i17);
        }
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(itemView.getContext().getResources().getColor(R.color.o7));
        }
        if (item.getFeedObject().isPostFailed()) {
            if (viewFindViewById != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(Integer.valueOf(i17));
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic", "refresh", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList4.get(i17)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic", "refresh", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView = viewFindViewById != null ? (TextView) viewFindViewById.findViewById(R.id.dpi) : null;
            if (textView != null) {
                textView.setTextSize(i17, is4.a.b(itemView.getContext(), 14));
            }
            if (item.getFeedObject().isPostFailedCanRetry()) {
                if (textView != null) {
                    textView.setText(R.string.exi);
                    return;
                }
                return;
            } else {
                if (textView != null) {
                    textView.setText(R.string.d13);
                    return;
                }
                return;
            }
        }
        if (!item.getFeedObject().isPostFinish()) {
            if (viewFindViewById2 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(Integer.valueOf(i17));
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic", "refresh", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList5.get(i17)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic", "refresh", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById2 == null || (ringProgressView = (RingProgressView) viewFindViewById2.findViewById(R.id.lc4)) == null) {
                return;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(ringProgressView.getProgress(), item.getFeedObject().getPostInfo().getInteger(4));
            valueAnimatorOfInt.addUpdateListener(new c(ringProgressView));
            ValueAnimator duration = valueAnimatorOfInt.setDuration(400L);
            if (duration != null) {
                duration.start();
                return;
            }
            return;
        }
        if (z16) {
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(8);
            return;
        }
        if (viewFindViewById3 != null) {
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(Integer.valueOf(i17));
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById3, arrayList6.toArray(), "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic", "refresh", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList6.get(i17)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic", "refresh", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (oj.C() || z17) {
            if (viewGroup != null) {
                viewGroup.setBackgroundColor(itemView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_0_5));
            }
        } else if (viewGroup != null) {
            viewGroup.setBackgroundColor(itemView.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
        }
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new b(itemView));
        }
    }
}

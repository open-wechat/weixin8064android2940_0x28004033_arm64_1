package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderEdgeTransparentView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class vk implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f128117d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f128118e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fl f128119f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f128120g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f128121h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f128122i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f128123m;

    public vk(View view, boolean z16, fl flVar, View view2, FrameLayout frameLayout, View view3, boolean z17) {
        this.f128117d = view;
        this.f128118e = z16;
        this.f128119f = flVar;
        this.f128120g = view2;
        this.f128121h = frameLayout;
        this.f128122i = view3;
        this.f128123m = z17;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        view.removeOnLayoutChangeListener(this);
        View view2 = this.f128117d;
        float width = view2.getWidth() - (view2.getContext().getResources().getDisplayMetrics().widthPixels / 4.0f);
        boolean z16 = this.f128118e;
        View view3 = this.f128122i;
        View view4 = this.f128120g;
        FrameLayout frameLayout = this.f128121h;
        fl flVar = this.f128119f;
        if (z16) {
            FinderEdgeTransparentView finderEdgeTransparentView = (FinderEdgeTransparentView) flVar.findViewById(R.id.nuq);
            if (finderEdgeTransparentView != null) {
                finderEdgeTransparentView.setEdgeWidth(2 * width);
                finderEdgeTransparentView.setEnable(width > 0.0f);
            }
            view4.animate().alpha(0.0f).setDuration(300L).setStartDelay(400L).start();
            frameLayout.animate().alpha(0.0f).setDuration(300L).setStartDelay(400L).start();
            view3.animate().alpha(0.0f).setDuration(300L).setStartDelay(400L).start();
            View view5 = this.f128117d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view5, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showRedDotBubble$$inlined$doOnLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showRedDotBubble$$inlined$doOnLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setTranslationX(view2.getWidth() + view2.getPaddingStart() + view2.getPaddingEnd());
            view2.animate().translationX(0.0f).setDuration(400L).setStartDelay(460L).start();
            view2.postDelayed(new wk(flVar), 15000L);
            return;
        }
        if (view2.getVisibility() == 0) {
            if (this.f128123m) {
                view4.animate().alpha(1.0f).setDuration(300L).start();
                frameLayout.animate().alpha(1.0f).setDuration(300L).start();
                view3.animate().alpha(1.0f).setDuration(300L).start();
                view2.animate().translationX(view2.getWidth() + view2.getPaddingStart() + view2.getPaddingEnd()).setDuration(300L).setListener(new xk(view2, flVar)).start();
                return;
            }
            FinderEdgeTransparentView finderEdgeTransparentView2 = (FinderEdgeTransparentView) flVar.findViewById(R.id.nuq);
            if (finderEdgeTransparentView2 != null) {
                finderEdgeTransparentView2.setEnable(false);
            }
            View view6 = this.f128120g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view6, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showRedDotBubble$$inlined$doOnLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view6.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showRedDotBubble$$inlined$doOnLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            frameLayout.setAlpha(1.0f);
            View view7 = this.f128122i;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view7, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showRedDotBubble$$inlined$doOnLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view7.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showRedDotBubble$$inlined$doOnLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view8 = this.f128117d;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view8, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showRedDotBubble$$inlined$doOnLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showRedDotBubble$$inlined$doOnLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}

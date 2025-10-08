package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderEdgeTransparentView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class cl implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f125988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f125989e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f125990f;

    public cl(fl flVar, View view, FrameLayout frameLayout) {
        this.f125988d = flVar;
        this.f125989e = view;
        this.f125990f = frameLayout;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        view.removeOnLayoutChangeListener(this);
        fl flVar = this.f125988d;
        WeImageView weImageView = (WeImageView) flVar.findViewById(R.id.nzl);
        if (weImageView != null) {
            weImageView.setIconColor(-1);
        }
        View viewFindViewById = flVar.findViewById(R.id.nzm);
        View view2 = this.f125989e;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.5f));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showTeenModeAnimLayout$lambda$31$$inlined$doOnLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showTeenModeAnimLayout$lambda$31$$inlined$doOnLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById.animate().translationX(-(view2.getWidth() + flVar.getActivity().getResources().getDimensionPixelOffset(R.dimen.f36462bl))).alpha(0.8f).setDuration(250L).start();
        }
        View viewFindViewById2 = flVar.findViewById(R.id.nfb);
        float width = 0.0f;
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showTeenModeAnimLayout$lambda$31$$inlined$doOnLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showTeenModeAnimLayout$lambda$31$$inlined$doOnLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        FinderEdgeTransparentView finderEdgeTransparentView = (FinderEdgeTransparentView) flVar.findViewById(R.id.nuq);
        if (finderEdgeTransparentView != null) {
            finderEdgeTransparentView.setEnable(true);
            width = finderEdgeTransparentView.getWidth() - ((finderEdgeTransparentView.getX() - view2.getX()) - flVar.getActivity().getResources().getDimensionPixelOffset(R.dimen.f36535df));
        }
        view2.animate().alpha(1.0f).setDuration(250L).setUpdateListener(new zk(flVar, width)).setListener(new bl(view2, flVar, this.f125990f)).start();
    }
}

package com.tencent.mm.plugin.appbrand.ui.recents;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class e1 extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84840d;

    public e1(AppBrandLauncherRecentsList appBrandLauncherRecentsList, b0 b0Var) {
        this.f84840d = appBrandLauncherRecentsList;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, e3 e3Var) {
        rect.left = 0;
        rect.right = 0;
        rect.bottom = 0;
        rect.top = 0;
        if (recyclerView instanceof MRecyclerView) {
            h3 h3VarV0 = recyclerView.v0(view);
            if (h3VarV0 instanceof c1) {
                View view2 = ((c1) h3VarV0).f84816d;
                int i16 = ((MRecyclerView) recyclerView).f1(h3VarV0) == this.f84840d.f84787y.getItemCount() + (-1) ? 8 : 0;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$ThisItemDecoration", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$ThisItemDecoration", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }
}

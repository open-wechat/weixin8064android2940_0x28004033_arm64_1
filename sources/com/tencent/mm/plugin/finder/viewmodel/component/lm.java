package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class lm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHorizontalVideoDrawerUIC f127027d;

    public lm(FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC) {
        this.f127027d = finderHorizontalVideoDrawerUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC$initRecommendDrawer$onClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onClick: isPeek=");
        FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC = this.f127027d;
        sb6.append(finderHorizontalVideoDrawerUIC.f125552f);
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoDrawerUIC", sb6.toString(), null);
        if (finderHorizontalVideoDrawerUIC.f125552f) {
            finderHorizontalVideoDrawerUIC.f125552f = false;
            FinderDraggableLayout.m(finderHorizontalVideoDrawerUIC.D3(), false, 1, null);
            AppCompatActivity activity = finderHorizontalVideoDrawerUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((pn) d05.z.f207384a.a(activity).a(pn.class)).f127428e = 3;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC$initRecommendDrawer$onClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

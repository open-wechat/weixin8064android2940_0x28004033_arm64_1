package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ch implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ eh f125984d;

    public ch(eh ehVar) {
        this.f125984d = ehVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderFriendsLeftSlideGuideUIC$refreshSlideLeftTipsLayout$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFriendsLeftSlideGuideUIC$refreshSlideLeftTipsLayout$1$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFriendsLeftSlideGuideUIC$refreshSlideLeftTipsLayout$1$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        eh ehVar = this.f125984d;
        boolean z16 = ehVar.f126244i;
        int i16 = ehVar.f126241f;
        if (z16) {
            to2.g0 g0VarA3 = ((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).A3(i16);
            g0VarA3.a(to2.i0.f366254g);
            g0VarA3.f366225h = System.currentTimeMillis();
            ehVar.f126244i = false;
        }
        AppCompatActivity activity = ehVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(FinderHomeUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        Bundle bundle = new Bundle();
        bundle.putInt("Source", 4);
        ((FinderHomeUIC) c1VarA).Q3(i16, bundle);
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        z8VarKe.o0("finder_tl_hot_tab", "onLeftSlide");
        z8VarKe.Q("finder_tl_hot_tab");
        ehVar.C3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFriendsLeftSlideGuideUIC$refreshSlideLeftTipsLayout$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

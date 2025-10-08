package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ah implements com.tencent.mm.plugin.finder.view.r9 {

    /* renamed from: d */
    public final /* synthetic */ eh f125755d;

    public ah(eh ehVar) {
        this.f125755d = ehVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void f2(int i16, int i17, int i18, int i19) {
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void i(int i16, int i17, int i18, int i19) {
        eh ehVar = this.f125755d;
        View viewB3 = ehVar.B3();
        if (viewB3 != null && viewB3.getVisibility() == 0 && ehVar.f126242g) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFriendsLeftSlideGuideUIC$onCreate$1", "onFragmentChange", "(IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFriendsLeftSlideGuideUIC$onCreate$1", "onFragmentChange", "(IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ehVar.C3();
            int i26 = ehVar.f126241f;
            if (i19 == i26 && ehVar.f126244i) {
                to2.g0 g0VarA3 = ((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).A3(i26);
                g0VarA3.a(to2.i0.f366254g);
                g0VarA3.f366225h = System.currentTimeMillis();
                ehVar.f126244i = false;
                pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
                z8VarKe.o0("finder_tl_hot_tab", "onLeftSlide");
                z8VarKe.Q("finder_tl_hot_tab");
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void l(boolean z16, int i16, FinderHomeTabFragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void onPageScrolled(int i16, float f16, int i17) {
    }
}

package ke2;

import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f288838d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(j jVar) {
        super(0);
        this.f288838d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f288838d;
        TabLayout tabLayout = jVar.K;
        if (tabLayout == null) {
            kotlin.jvm.internal.o.o("tabLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(tabLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongPanel", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        tabLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(tabLayout, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongPanel", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewPager viewPager = jVar.L;
        if (viewPager == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewPager, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongPanel", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewPager.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewPager, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongPanel", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}

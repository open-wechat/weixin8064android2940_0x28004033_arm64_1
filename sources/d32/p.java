package d32;

import android.view.View;
import com.tencent.mm.plugin.finder.biz.FinderBizProfileFragment;
import com.tencent.mm.plugin.finder.biz.FinderBizProfileLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import sf2.j5;

/* loaded from: classes2.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderBizProfileFragment f207774d;

    public p(FinderBizProfileFragment finderBizProfileFragment) {
        this.f207774d = finderBizProfileFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$initOnCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderBizProfileFragment.K;
        FinderBizProfileFragment finderBizProfileFragment = this.f207774d;
        finderBizProfileFragment.s0("channel_profile_recentviewed", 1, 2);
        View viewP0 = finderBizProfileFragment.p0();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewP0, arrayList2.toArray(), "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$initOnCreate$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i17 = 0;
        viewP0.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewP0, "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$initOnCreate$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewQ0 = finderBizProfileFragment.q0();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewQ0, arrayList3.toArray(), "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$initOnCreate$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewQ0.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewQ0, "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$initOnCreate$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        finderBizProfileFragment.f97270J = true;
        FinderBizProfileLoader finderBizProfileLoaderN0 = finderBizProfileFragment.n0();
        r rVar = new r(finderBizProfileFragment);
        if (finderBizProfileLoaderN0.f97280g != 0) {
            finderBizProfileLoaderN0.f97287q = rVar;
            Iterator it = finderBizProfileLoaderN0.getDataList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    finderBizProfileLoaderN0.d();
                    break;
                }
                Object next = it.next();
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                j5 j5Var = (j5) next;
                if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getId() == finderBizProfileLoaderN0.f97280g) {
                    rVar.invoke(Integer.valueOf(i17));
                    break;
                }
                i17 = i18;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$initOnCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

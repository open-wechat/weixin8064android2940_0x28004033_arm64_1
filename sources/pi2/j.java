package pi2;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.order.OrderTabFragment;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;
import com.tencent.mm.plugin.finder.order.ui.OrderTabView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import md2.j4;
import ph5.n0;

/* loaded from: classes10.dex */
public final class j implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOrderUI f327489d;

    public j(FinderLiveOrderUI finderLiveOrderUI) {
        this.f327489d = finderLiveOrderUI;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        WxRecyclerView wxRecyclerView;
        ArrayList arrayList;
        OrderTabView orderTabView = this.f327489d.f115331t;
        if (orderTabView == null) {
            kotlin.jvm.internal.o.o("tabView");
            throw null;
        }
        WxRecyclerView wxRecyclerView2 = orderTabView.recyclerView;
        RecyclerView.LayoutManager layoutManager = wxRecyclerView2 != null ? wxRecyclerView2.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iW = linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            z zVar = orderTabView.controller;
            int size = (zVar == null || (arrayList = ((h) zVar).f327485a.f115337z) == null) ? 0 : arrayList.size();
            if (j4.f304079a.E()) {
                m2.j(orderTabView.f115338d, "scroll firstVisibleItemPos:" + iW + ",lastVisibleItemPos:" + iY + ",dataSize:" + size + ",index:" + i16 + ",positionOffset:" + f16 + ",positionOffsetPixels:" + i17 + '!', null);
            }
            if (iW <= i16 && i16 <= iY) {
                return;
            }
            if (!(i16 >= 0 && i16 < size) || (wxRecyclerView = orderTabView.recyclerView) == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(wxRecyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/order/ui/OrderTabView", "scroll", "(IFI)V", "Undefined", "smoothScrollToPosition", "(I)V");
            wxRecyclerView.b1(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/order/ui/OrderTabView", "scroll", "(IFI)V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        ArrayList arrayList;
        c2 adapter;
        FinderLiveOrderUI finderLiveOrderUI = this.f327489d;
        OrderTabView orderTabView = finderLiveOrderUI.f115331t;
        if (orderTabView == null) {
            kotlin.jvm.internal.o.o("tabView");
            throw null;
        }
        z zVar = orderTabView.controller;
        if (zVar != null && (arrayList = ((h) zVar).f327485a.f115337z) != null && arrayList.size() > i16 && i16 >= 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((mi2.l) it.next()).f305497g = false;
            }
            mi2.l lVar = (mi2.l) n0.Y(arrayList, i16);
            if (lVar != null) {
                lVar.f305497g = true;
            }
            StringBuilder sb6 = new StringBuilder("select ");
            sb6.append(i16);
            sb6.append(", title:");
            mi2.l lVar2 = (mi2.l) n0.Y(arrayList, i16);
            sb6.append(lVar2 != null ? lVar2.f305495e : null);
            m2.j(orderTabView.f115338d, sb6.toString(), null);
            WxRecyclerView wxRecyclerView = orderTabView.recyclerView;
            if (wxRecyclerView != null && (adapter = wxRecyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        }
        OrderTabFragment orderTabFragment = (OrderTabFragment) n0.Y(finderLiveOrderUI.A, i16);
        if (orderTabFragment != null) {
            orderTabFragment.T();
        }
        if (orderTabFragment == null) {
            m2.e("Finder.FinderLiveOrderUI", "onPageSelected position:" + i16 + ", size:" + finderLiveOrderUI.A.size(), null);
        }
    }
}

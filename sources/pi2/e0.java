package pi2;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;
import com.tencent.mm.plugin.finder.order.ui.OrderTabView;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class e0 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f327474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OrderTabView f327475e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f327476f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f327477g;

    public e0(WxRecyclerAdapter wxRecyclerAdapter, OrderTabView orderTabView, ArrayList arrayList, z zVar) {
        this.f327474d = wxRecyclerAdapter;
        this.f327475e = orderTabView;
        this.f327476f = arrayList;
        this.f327477g = zVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws Resources.NotFoundException {
        Object obj;
        int i17;
        c2 adapter2;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = i16 - this.f327474d.X();
        OrderTabView orderTabView = this.f327475e;
        String str = orderTabView.f115338d;
        StringBuilder sb6 = new StringBuilder("click item ");
        ArrayList arrayList = this.f327476f;
        if (iX < 0 || iX >= arrayList.size()) {
            obj = "";
        } else {
            obj = arrayList.get(iX);
            kotlin.jvm.internal.o.f(obj, "get(...)");
        }
        sb6.append(obj);
        sb6.append(" pos:");
        sb6.append(iX);
        m2.j(str, sb6.toString(), null);
        mi2.l lVar = (mi2.l) holder.f20435i;
        if (lVar != null) {
            StringBuilder sb7 = new StringBuilder("select item hash:");
            sb7.append(lVar.hashCode());
            sb7.append(", title:");
            String str2 = lVar.f305495e;
            sb7.append(str2);
            sb7.append(", selected:");
            sb7.append(lVar.f305497g);
            String string = sb7.toString();
            String str3 = orderTabView.f115338d;
            m2.j(str3, string, null);
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                boolean z16 = true;
                i17 = lVar.f305494d;
                if (!zHasNext) {
                    break;
                }
                mi2.l lVar2 = (mi2.l) it.next();
                if (lVar2.f305494d != i17) {
                    z16 = false;
                }
                lVar2.f305497g = z16;
            }
            WxRecyclerView recyclerView = orderTabView.getRecyclerView();
            if (recyclerView != null && (adapter2 = recyclerView.getAdapter()) != null) {
                adapter2.notifyItemRangeChanged(0, adapter2.getItemCount(), 1);
                m2.j(str3, "refresh itemCount:" + adapter2.getItemCount(), null);
            }
            h hVar = (h) this.f327477g;
            hVar.getClass();
            FinderLiveOrderUI finderLiveOrderUI = hVar.f327485a;
            Iterator it5 = finderLiveOrderUI.f115337z.iterator();
            int i18 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i18 = -1;
                    break;
                } else {
                    if (((mi2.l) it5.next()).f305494d == i17) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            m2.j("Finder.FinderLiveOrderUI", "onSelectTab title:" + str2 + ", index:" + i18 + ", count:" + lVar.f305496f, null);
            FinderViewPager finderViewPager = finderLiveOrderUI.f115330s;
            if (finderViewPager == null) {
                kotlin.jvm.internal.o.o("viewPager");
                throw null;
            }
            if (finderViewPager.getCurrentItem() != i18) {
                FinderViewPager finderViewPager2 = finderLiveOrderUI.f115330s;
                if (finderViewPager2 != null) {
                    finderViewPager2.setCurrentItem(i18, false);
                } else {
                    kotlin.jvm.internal.o.o("viewPager");
                    throw null;
                }
            }
        }
    }
}

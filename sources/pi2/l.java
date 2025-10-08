package pi2;

import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;
import com.tencent.mm.plugin.finder.order.ui.OrderTabView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.n0;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOrderUI f327491d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(FinderLiveOrderUI finderLiveOrderUI) {
        super(1);
        this.f327491d = finderLiveOrderUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2 adapter;
        li2.a aVar = li2.b.f298277u;
        int i16 = xb5.r.f422306a;
        int i17 = 0;
        Iterator it = ((ArrayList) aVar.a(ph5.c0.i(0, 1, 2, 4, 3))).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            FinderLiveOrderUI finderLiveOrderUI = this.f327491d;
            if (!zHasNext) {
                OrderTabView orderTabView = finderLiveOrderUI.f115331t;
                if (orderTabView == null) {
                    kotlin.jvm.internal.o.o("tabView");
                    throw null;
                }
                m2.j(orderTabView.f115338d, "refresh", null);
                WxRecyclerView wxRecyclerView = orderTabView.recyclerView;
                if (wxRecyclerView != null && (adapter = wxRecyclerView.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
                return oh5.f0.f319900a;
            }
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            int iIntValue = ((Number) next).intValue();
            mi2.l lVar = (mi2.l) n0.Y(finderLiveOrderUI.f115337z, i17);
            if (lVar != null) {
                int i19 = xb5.r.f422306a;
                if (lVar.f305494d != 0) {
                    lVar.f305496f = iIntValue;
                }
            }
            i17 = i18;
        }
    }
}

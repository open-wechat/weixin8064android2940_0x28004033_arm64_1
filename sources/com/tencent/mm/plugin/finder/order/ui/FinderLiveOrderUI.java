package com.tencent.mm.plugin.finder.order.ui;

import ah0.v;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.order.OrderTabFragment;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import li2.b;
import mi2.a;
import mi2.f;
import ph5.o1;
import pi2.l;
import wq4.uc0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/order/ui/FinderLiveOrderUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-order_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FinderLiveOrderUI extends MMLiveFinderUI {
    public static final /* synthetic */ int C = 0;
    public int B;

    /* renamed from: s */
    public FinderViewPager f115330s;

    /* renamed from: t */
    public OrderTabView f115331t;

    /* renamed from: u */
    public ViewGroup f115332u;

    /* renamed from: v */
    public TextView f115333v;

    /* renamed from: w */
    public View f115334w;

    /* renamed from: x */
    public View f115335x;

    /* renamed from: y */
    public String f115336y = "";

    /* renamed from: z */
    public final ArrayList f115337z = new ArrayList();
    public final ArrayList A = new ArrayList();

    public static final void U6(FinderLiveOrderUI finderLiveOrderUI, String appId) {
        if (o.b(finderLiveOrderUI.f115336y, appId)) {
            return;
        }
        finderLiveOrderUI.f115336y = appId;
        Iterator it = finderLiveOrderUI.A.iterator();
        while (it.hasNext()) {
            OrderTabFragment orderTabFragment = (OrderTabFragment) it.next();
            orderTabFragment.getClass();
            o.g(appId, "appId");
            f fVar = orderTabFragment.f115316t;
            if (fVar == null) {
                o.o("feedLoader");
                throw null;
            }
            fVar.f305478i = appId;
            orderTabFragment.X();
        }
        finderLiveOrderUI.W6();
    }

    public final void V6(String orderId) {
        Object next;
        uc0 uc0Var;
        o.g(orderId, "orderId");
        for (OrderTabFragment orderTabFragment : this.A) {
            orderTabFragment.getClass();
            f fVar = orderTabFragment.f115316t;
            String string = null;
            if (fVar == null) {
                o.o("feedLoader");
                throw null;
            }
            Iterator it = fVar.f305477h.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (o.b(((a) next).f305446d.getString(0), orderId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            a aVar = (a) next;
            if (aVar != null && (uc0Var = aVar.f305446d) != null) {
                string = uc0Var.getString(11);
            }
            orderTabFragment.f115319w = string;
        }
    }

    public final void W6() {
        v.S(new b(this.f115336y).j(), new l(this)).m(this);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.awr;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return o1.a(ni2.a.class);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    /* renamed from: isHideStatusBar */
    public boolean getL() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x02c7  */
    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 808
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI.onCreate(android.os.Bundle):void");
    }
}

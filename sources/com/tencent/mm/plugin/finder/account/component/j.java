package com.tencent.mm.plugin.finder.account.component;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import fk2.x1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.n0;

/* loaded from: classes2.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f96000d;

    public j(l lVar) {
        this.f96000d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUIC$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        final l lVar = this.f96000d;
        lVar.getClass();
        m2.j("FinderAccountSwitchUIC", "[onClickSwitch]", null);
        ArrayList arrayList2 = new ArrayList();
        List list = lVar.f96003f;
        if (list != null) {
            for (q12.b bVar : n0.D0(list, new k())) {
                arrayList2.add(new n12.a(bVar, kotlin.jvm.internal.o.b(bVar.field_username, lVar.f96008n)));
            }
        }
        if (lVar.f96010p) {
            n12.a aVar = new n12.a(new q12.b(), false);
            aVar.f308195f = lVar.f96007m;
            arrayList2.add(aVar);
        }
        lVar.f96004g = arrayList2;
        if (lVar.f96002e == null) {
            l12.b bVar2 = FinderAccountSwitchDrawer.f95991y;
            Activity context = lVar.getContext();
            Window window = lVar.getContext().getWindow();
            kotlin.jvm.internal.o.f(window, "getWindow(...)");
            FinderAccountSwitchDrawer finderAccountSwitchDrawerA = bVar2.a(context, window, new l12.d());
            lVar.f96002e = finderAccountSwitchDrawerA;
            RecyclerView recyclerView = finderAccountSwitchDrawerA.getRecyclerView();
            recyclerView.setLayoutManager(new LinearLayoutManager(lVar.getContext()));
            ArrayList arrayList3 = lVar.f96004g;
            if (arrayList3 != null) {
                lVar.f96005h = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.account.component.FinderAccountSwitchUIC$buildConvert$1
                    @Override // c75.s
                    public c75.r getItemConvert(int type) {
                        l lVar2 = lVar;
                        m12.b bVar3 = new m12.b(new h(lVar2), true);
                        ArrayList arrayList4 = lVar2.f96004g;
                        bVar3.f301974u = arrayList4 != null ? arrayList4.size() : 0;
                        return bVar3;
                    }
                }, arrayList3, false);
            }
            recyclerView.setAdapter(lVar.f96005h);
            WxRecyclerAdapter wxRecyclerAdapter = lVar.f96005h;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.f20416o = new i(lVar, null);
            }
            x1.l(x1.f230685a, recyclerView, "account_panel", 32, 0, null, null, 56, null);
        } else {
            WxRecyclerAdapter wxRecyclerAdapter2 = lVar.f96005h;
            if (wxRecyclerAdapter2 != null) {
                List data = wxRecyclerAdapter2.getData();
                data.clear();
                ArrayList arrayList4 = lVar.f96004g;
                if (arrayList4 != null) {
                    Iterator it = arrayList4.iterator();
                    while (it.hasNext()) {
                        data.add((n12.a) it.next());
                    }
                }
                wxRecyclerAdapter2.notifyDataSetChanged();
            }
        }
        ArrayList arrayList5 = lVar.f96004g;
        int size = arrayList5 != null ? arrayList5.size() : 0;
        FinderAccountSwitchDrawer finderAccountSwitchDrawer = lVar.f96002e;
        if (finderAccountSwitchDrawer != null) {
            finderAccountSwitchDrawer.setTopPadding(size);
        }
        FinderAccountSwitchDrawer finderAccountSwitchDrawer2 = lVar.f96002e;
        if (finderAccountSwitchDrawer2 != null) {
            RecyclerViewDrawer.s(finderAccountSwitchDrawer2, false, false, 0, 7, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUIC$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

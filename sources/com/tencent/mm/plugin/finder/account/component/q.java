package com.tencent.mm.plugin.finder.account.component;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import lq1.v;
import ph5.c1;
import wk5.n0;

/* loaded from: classes2.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s f96017d;

    public q(s sVar) {
        this.f96017d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        final s sVar = this.f96017d;
        sVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        List list = sVar.f96021f;
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (kotlin.jvm.internal.o.b(((q12.b) obj).field_username, sVar.f96026n)) {
                    arrayList3.add(obj);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add(new n12.a((q12.b) it.next(), false));
            }
        }
        if (arrayList2.size() == 0) {
            n12.a aVar = new n12.a(new q12.b(), false);
            aVar.f308195f = sVar.f96025m;
            arrayList2.add(aVar);
        }
        sVar.f96022g = arrayList2;
        m2.j("MicroMsg.NewLife.FinderAccountSwitchUICForNewLife", "[doAccountSwitch] curUserName:" + sVar.f96026n, null);
        FinderAccountSwitchDrawer finderAccountSwitchDrawerA = sVar.f96020e;
        if (finderAccountSwitchDrawerA == null) {
            l12.b bVar = FinderAccountSwitchDrawer.f95991y;
            Activity context = sVar.getContext();
            Window window = sVar.getContext().getWindow();
            kotlin.jvm.internal.o.f(window, "getWindow(...)");
            String str = sVar.f96026n;
            finderAccountSwitchDrawerA = bVar.a(context, window, new e(str == null || n0.K(str)));
            sVar.f96020e = finderAccountSwitchDrawerA;
            RecyclerView recyclerView = finderAccountSwitchDrawerA.getRecyclerView();
            recyclerView.setLayoutManager(new LinearLayoutManager(sVar.getContext()));
            ArrayList arrayList4 = sVar.f96022g;
            if (arrayList4 != null) {
                sVar.f96023h = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.account.component.FinderAccountSwitchUICForNewLife$buildConvert$1
                    @Override // c75.s
                    public c75.r getItemConvert(int type) {
                        s12.a aVar2 = new s12.a(sVar.f96029q);
                        ArrayList arrayList5 = sVar.f96022g;
                        if (arrayList5 != null) {
                            arrayList5.size();
                        }
                        return aVar2;
                    }
                }, arrayList4, false);
            }
            recyclerView.setAdapter(sVar.f96023h);
            WxRecyclerAdapter wxRecyclerAdapter = sVar.f96023h;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.f20416o = new p(sVar);
            }
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
        } else {
            ViewParent parent = finderAccountSwitchDrawerA.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null && viewGroup.indexOfChild(finderAccountSwitchDrawerA) != viewGroup.getChildCount() - 1) {
                viewGroup.removeView(finderAccountSwitchDrawerA);
                viewGroup.addView(finderAccountSwitchDrawerA);
            }
            WxRecyclerAdapter wxRecyclerAdapter2 = sVar.f96023h;
            if (wxRecyclerAdapter2 != null) {
                List data = wxRecyclerAdapter2.getData();
                data.clear();
                ArrayList arrayList5 = sVar.f96022g;
                if (arrayList5 != null) {
                    Iterator it5 = arrayList5.iterator();
                    while (it5.hasNext()) {
                        data.add((n12.a) it5.next());
                    }
                }
                wxRecyclerAdapter2.notifyDataSetChanged();
            }
        }
        FinderAccountSwitchDrawer finderAccountSwitchDrawer = finderAccountSwitchDrawerA;
        finderAccountSwitchDrawer.h(new m(finderAccountSwitchDrawer, sVar));
        String str2 = sVar.f96026n;
        boolean z16 = str2 == null || n0.K(str2);
        View viewFindViewById = finderAccountSwitchDrawer.getFooterLayout().findViewById(R.id.b0n);
        View viewFindViewById2 = finderAccountSwitchDrawer.getFooterLayout().findViewById(R.id.av3);
        View viewFindViewById3 = finderAccountSwitchDrawer.getFooterLayout().findViewById(R.id.b5u);
        String str3 = sVar.f96026n;
        if (str3 == null || n0.K(str3)) {
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife", "initBottomLayout", "(Lcom/tencent/mm/plugin/finder/account/api/component/FinderAccountSwitchDrawer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife", "initBottomLayout", "(Lcom/tencent/mm/plugin/finder/account/api/component/FinderAccountSwitchDrawer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById, arrayList7.toArray(), "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife", "initBottomLayout", "(Lcom/tencent/mm/plugin/finder/account/api/component/FinderAccountSwitchDrawer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife", "initBottomLayout", "(Lcom/tencent/mm/plugin/finder/account/api/component/FinderAccountSwitchDrawer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(viewFindViewById2, arrayList8.toArray(), "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife", "initBottomLayout", "(Lcom/tencent/mm/plugin/finder/account/api/component/FinderAccountSwitchDrawer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife", "initBottomLayout", "(Lcom/tencent/mm/plugin/finder/account/api/component/FinderAccountSwitchDrawer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(viewFindViewById, arrayList9.toArray(), "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife", "initBottomLayout", "(Lcom/tencent/mm/plugin/finder/account/api/component/FinderAccountSwitchDrawer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife", "initBottomLayout", "(Lcom/tencent/mm/plugin/finder/account/api/component/FinderAccountSwitchDrawer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        kq1.a aVar2 = (kq1.a) ((v) bv4.n0.c(v.class));
        aVar2.xd(viewFindViewById, 40, 3, false);
        aVar2.pe(viewFindViewById, "newlife_select_profile_hint");
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("enter_source", Integer.valueOf(sVar.f96029q.getInteger(0)));
        lVarArr[1] = new oh5.l("source_feedid", ah0.v.t(sVar.f96029q.getLong(1)));
        String str4 = sVar.f96026n;
        if (str4 == null) {
            str4 = "";
        }
        lVarArr[2] = new oh5.l("my_finder_username", str4);
        aVar2.Xd(viewFindViewById, c1.j(lVarArr));
        viewFindViewById.setOnClickListener(new n(sVar));
        viewFindViewById3.setOnClickListener(new o(sVar));
        View viewFindViewById4 = finderAccountSwitchDrawer.getHeaderLayout().findViewById(R.id.gy5);
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(Integer.valueOf(i16));
        Collections.reverse(arrayList10);
        ie0.a.d(viewFindViewById4, arrayList10.toArray(), "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife", "initHeaderLayout", "(Lcom/tencent/mm/plugin/finder/account/api/component/FinderAccountSwitchDrawer;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList10.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife", "initHeaderLayout", "(Lcom/tencent/mm/plugin/finder/account/api/component/FinderAccountSwitchDrawer;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList11 = sVar.f96022g;
        int size = arrayList11 != null ? arrayList11.size() : 0;
        f fVar = finderAccountSwitchDrawer instanceof f ? (f) finderAccountSwitchDrawer : null;
        if (fVar != null) {
            fVar.setNeedCreateAccount(z16);
        }
        finderAccountSwitchDrawer.setTopPadding(size);
        RecyclerViewDrawer.s(finderAccountSwitchDrawer, false, false, 0, 7, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/account/component/FinderAccountSwitchUICForNewLife$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

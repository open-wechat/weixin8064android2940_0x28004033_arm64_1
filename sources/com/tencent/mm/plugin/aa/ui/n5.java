package com.tencent.mm.plugin.aa.ui;

import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.MaxHeightScrollView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;

/* loaded from: classes7.dex */
public class n5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68539d;

    public n5(LaunchAAUI launchAAUI) {
        this.f68539d = launchAAUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        List linkedList;
        boolean z16;
        View view;
        t20.k kVar = (t20.k) bv4.n0.c(t20.k.class);
        LaunchAAUI launchAAUI = this.f68539d;
        String str = launchAAUI.f68325n;
        String strS = nt0.w1.s();
        ((t20.i) kVar).getClass();
        hx2.c cVarFa = ((cx2.e) bv4.n0.c(cx2.e.class)).fa();
        cVarFa.getClass();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strS)) {
            linkedList = new LinkedList();
        } else {
            lt4.i0 i0Var = gl.w5.f253308p;
            lt4.a aVar = gl.w5.f253309q;
            lt4.a aVar2 = gl.w5.f253310r;
            lt4.a aVar3 = gl.w5.f253311s;
            lt4.a aVar4 = gl.w5.f253312t;
            long jE = kc.e();
            rj.j jVar = gx2.g.f256781a;
            long jLongValue = jE - (5 * hx2.c.f265590e.longValue());
            lt4.d0 d0VarI = i0Var.i();
            x8.n(str);
            lt4.u uVar = (lt4.u) aVar.j(str).d(aVar2.j(strS));
            uVar.f(aVar3.i(1));
            uVar.f(aVar4.n(Long.valueOf(jLongValue)));
            d0VarI.f300465d = uVar;
            d0VarI.e(aVar4.u());
            linkedList = d0VarI.a().k(cVarFa.f265594d, hx2.a.class);
            Iterator it = ((ArrayList) linkedList).iterator();
            while (it.hasNext()) {
                gx2.g.n((hx2.a) it.next());
            }
        }
        Collections.sort(linkedList, new j5(this));
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(launchAAUI);
        View viewInflate = View.inflate(launchAAUI.getContext(), R.layout.f43961a2, null);
        ((ImageView) viewInflate.findViewById(R.id.f39037am)).setOnClickListener(new k5(this, v1Var));
        oj.o0(((TextView) viewInflate.findViewById(R.id.f39038an)).getPaint(), 0.8f);
        View viewFindViewById = viewInflate.findViewById(R.id.f39033ai);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.f39031ag);
        MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) viewInflate.findViewById(R.id.f39032ah);
        maxHeightScrollView.setMaxHeight((nk.b(launchAAUI.getContext()).y * 2) / 3);
        if (linkedList.size() <= 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            z16 = false;
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/LaunchAAUI$56", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/aa/ui/LaunchAAUI$56", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            maxHeightScrollView.setVisibility(8);
            view = viewInflate;
        } else {
            z16 = false;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/aa/ui/LaunchAAUI$56", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/aa/ui/LaunchAAUI$56", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            maxHeightScrollView.setVisibility(0);
            ep1.f fVar = new ep1.f(launchAAUI.getContext());
            fVar.f222736e = linkedList;
            fVar.notifyDataSetChanged();
            recyclerView.setAdapter(fVar);
            recyclerView.setLayoutManager(new LinearLayoutManager(launchAAUI));
            fVar.f222738g = new l5(this, v1Var);
            fVar.f222737f = new m5(this);
            view = viewInflate;
        }
        v1Var.k(view);
        v1Var.f198618f.setFocusable(z16);
        v1Var.q();
        return true;
    }
}

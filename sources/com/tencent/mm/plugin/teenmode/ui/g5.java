package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.rq2;
import wq4.sq2;

/* loaded from: classes.dex */
public class g5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMainFinder f163110d;

    public g5(SettingsTeenModeMainFinder settingsTeenModeMainFinder) {
        this.f163110d = settingsTeenModeMainFinder;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppCompatActivity activity = this.f163110d.getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        final w2 w2Var = (w2) d05.z.f207384a.a(activity).a(w2.class);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(w2Var.getActivity(), 1, 2, true);
        o3Var.m(w2Var.getActivity().getResources().getString(R.string.sg), w2Var.getActivity().getResources().getString(R.string.x1));
        o3Var.u(w2Var.getActivity().getResources().getColor(R.color.a0c));
        o3Var.q(w2Var.getActivity().getString(R.string.jsa));
        TextView textView = o3Var.C;
        if (textView != null) {
            sj.a(textView);
        }
        int i16 = w2Var.f163271g;
        if (i16 < 0) {
            i16 = 10;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = w2Var.f163272h.getList(2).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            rq2 rq2Var = (rq2) it.next();
            if (i16 >= rq2Var.getInteger(0) && i16 <= rq2Var.getInteger(1)) {
                arrayList2.addAll(rq2Var.getList(2));
                break;
            }
        }
        if (arrayList2.isEmpty()) {
            LinkedList list = w2Var.f163272h.getList(2);
            kotlin.jvm.internal.o.f(list, "getVisible_info(...)");
            rq2 rq2Var2 = (rq2) ph5.n0.X(list);
            if (rq2Var2 != null) {
                arrayList2.addAll(rq2Var2.getList(2));
            }
        }
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            arrayList3.add(new p2(w2Var, (sq2) it5.next()));
        }
        ArrayList arrayList4 = new ArrayList(arrayList3);
        Iterator it6 = arrayList4.iterator();
        while (it6.hasNext()) {
            p2 p2Var = (p2) it6.next();
            if ((w2Var.f163270f & p2Var.f163195d.getLong(0)) > 0) {
                p2Var.f163196e = true;
            }
        }
        sq2 sq2Var = new sq2();
        sq2Var.set(0, 0L);
        sq2Var.set(1, w2Var.getActivity().getString(R.string.js6));
        p2 p2Var2 = new p2(w2Var, sq2Var);
        if (arrayList4.isEmpty()) {
            z16 = true;
        } else {
            Iterator it7 = arrayList4.iterator();
            while (it7.hasNext()) {
                if (((p2) it7.next()).f163196e) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        if (z16) {
            p2Var2.f163196e = true;
        }
        arrayList4.add(0, p2Var2);
        WxRecyclerView wxRecyclerView = new WxRecyclerView(w2Var.getActivity());
        final AppCompatActivity activity2 = w2Var.getActivity();
        wxRecyclerView.setLayoutManager(new GridLayoutManager(activity2) { // from class: com.tencent.mm.plugin.teenmode.ui.FinderTeenModeContentManageUIC$createContentRv$4
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: canScrollVertically */
            public boolean getF116385r() {
                return false;
            }
        });
        wxRecyclerView.setNestedScrollingEnabled(false);
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.teenmode.ui.FinderTeenModeContentManageUIC$createContentRv$adapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new r2(w2Var);
            }
        }, arrayList4, false);
        wxRecyclerAdapter.setHasStableIds(true);
        wxRecyclerView.N(new q2(w2Var, w2Var.getActivity().getResources().getDimensionPixelOffset(R.dimen.bn), arrayList4.size(), 0, 4, null));
        kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        g0Var.f292780d = w2Var.f163270f;
        wxRecyclerAdapter.f20416o = new s2(arrayList4, g0Var);
        wxRecyclerView.setAdapter(wxRecyclerAdapter);
        t2 t2Var = new t2(o3Var);
        u2 u2Var = new u2(w2Var, g0Var, o3Var);
        o3Var.D = t2Var;
        o3Var.E = u2Var;
        o3Var.j(wxRecyclerView);
        o3Var.A();
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

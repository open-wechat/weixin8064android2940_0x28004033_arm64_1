package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class zj extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.f45086dj5;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String string;
        ss0 ss0Var;
        ti2.a item = (ti2.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.cm cmVar = (com.tencent.mm.plugin.finder.viewmodel.component.cm) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.cm.class);
        cmVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalCollectionUIC", "onBindViewHolder " + i16, null);
        TextView textView = (TextView) holder.n(R.id.qlr);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        zd2 object_extend = cmVar.E3().getFeedObject().getFeedObject().getObject_extend();
        if (object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null || (string = ss0Var.getString(1)) == null) {
            string = "";
        }
        textView.setText(string);
        ti2.g gVar = ti2.h.f364760e;
        com.tencent.mm.plugin.finder.playlist.f2 f2Var = cmVar.f125993f;
        ArrayList arrayList = f2Var.f115399a;
        WxRecyclerAdapter wxRecyclerAdapter = cmVar.f126002r;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        ti2.g.a(gVar, arrayList, wxRecyclerAdapter, cmVar.f125996i, false, 8, null);
        ti2.d dVar = ti2.e.f364759e;
        ArrayList arrayList2 = f2Var.f115399a;
        WxRecyclerAdapter wxRecyclerAdapter2 = cmVar.f126002r;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        ti2.d.a(dVar, arrayList2, wxRecyclerAdapter2, cmVar.f125997m, false, 8, null);
        WxRecyclerAdapter wxRecyclerAdapter3 = cmVar.f126002r;
        if (wxRecyclerAdapter3 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter3.notifyDataSetChanged();
        Iterator it = arrayList2.iterator();
        int i18 = 0;
        while (true) {
            if (!it.hasNext()) {
                i18 = -1;
                break;
            }
            long itemId = ((sf2.j5) it.next()).getItemId();
            com.tencent.mm.plugin.finder.playlist.a2 a2Var = cmVar.f126000p;
            if (itemId == (a2Var != null ? a2Var.getItemId() : -1L)) {
                break;
            } else {
                i18++;
            }
        }
        cmVar.G3(i18);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        final com.tencent.mm.plugin.finder.viewmodel.component.cm cmVar = (com.tencent.mm.plugin.finder.viewmodel.component.cm) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.cm.class);
        cmVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalCollectionUIC", "onCreateViewHolder", null);
        com.tencent.mm.plugin.finder.feed.zk zkVar = cmVar.f125992e;
        if (zkVar == null) {
            kotlin.jvm.internal.o.o("longVideoShareContract");
            throw null;
        }
        View viewFindViewById = zkVar.g().f100708a.findViewById(R.id.f39971mf1);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalCollectionUIC", "onCreateViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalCollectionUIC", "onCreateViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN = holder.n(R.id.qks);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewN;
        cmVar.f126001q = recyclerView2;
        recyclerView2.setHasFixedSize(true);
        RecyclerView recyclerView3 = cmVar.f126001q;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView3.setItemViewCacheSize(4);
        RecyclerView recyclerView4 = cmVar.f126001q;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.k2 itemAnimator = recyclerView4.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        RecyclerView recyclerView5 = cmVar.f126001q;
        if (recyclerView5 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView5.setLayoutManager(new LinearLayoutManager(cmVar.getContext(), 0, false));
        RecyclerView recyclerView6 = cmVar.f126001q;
        if (recyclerView6 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderHorizontalCollectionUIC$getAdapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == com.tencent.mm.plugin.finder.playlist.a2.class.getName().hashCode()) {
                    return new ti2.c(false, cmVar.f126000p, 1, null);
                }
                if (type == ti2.i.class.getName().hashCode()) {
                    return new ti2.h();
                }
                if (type == ti2.f.class.getName().hashCode()) {
                    return new ti2.e();
                }
                j42.k.a("FinderHorizontalCollectionUIC", type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, cmVar.f125993f.f115399a, false);
        cmVar.f126002r = wxRecyclerAdapter;
        wxRecyclerAdapter.f20416o = new com.tencent.mm.plugin.finder.viewmodel.component.ul(cmVar);
        recyclerView6.setAdapter(wxRecyclerAdapter);
        RecyclerView recyclerView7 = cmVar.f126001q;
        if (recyclerView7 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView7.N(new com.tencent.mm.plugin.finder.viewmodel.component.xl());
        com.tencent.mm.plugin.finder.viewmodel.component.tl tlVar = new com.tencent.mm.plugin.finder.viewmodel.component.tl(cmVar);
        RecyclerView recyclerView8 = cmVar.f126001q;
        if (recyclerView8 != null) {
            recyclerView8.f(tlVar);
        } else {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.viewmodel.component.cm) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.cm.class)).getClass();
    }
}

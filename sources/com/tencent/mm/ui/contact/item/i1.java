package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.ui.contact.s8;
import com.tencent.mm.ui.contact.u8;
import com.tencent.mm.ui.contact.v8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class i1 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1 f193959a;

    public i1(q1 q1Var) {
        this.f193959a = q1Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.cci, viewGroup, false);
        h1 h1Var = (h1) ((oh5.n) this.f193959a.G).getValue();
        kotlin.jvm.internal.o.e(h1Var, "null cannot be cast to non-null type com.tencent.mm.ui.contact.item.RecentForwardListDataItem.RecentForwardListViewHolder");
        RecyclerView recyclerView = viewInflate != null ? (RecyclerView) viewInflate.findViewById(R.id.llt) : null;
        kotlin.jvm.internal.o.e(recyclerView, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        h1Var.f193952b = recyclerView;
        TextView textView = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.gze) : null;
        kotlin.jvm.internal.o.e(textView, "null cannot be cast to non-null type android.widget.TextView");
        h1Var.f193953c = textView;
        oj.p0(textView.getPaint());
        LinearLayout linearLayout = viewInflate != null ? (LinearLayout) viewInflate.findViewById(R.id.m7p) : null;
        kotlin.jvm.internal.o.e(linearLayout, "null cannot be cast to non-null type android.widget.LinearLayout");
        h1Var.f193951a = linearLayout;
        viewInflate.setTag(h1Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, b bVar, d dVar, boolean z16, boolean z17) {
        if ((bVar instanceof h1) && (dVar instanceof q1)) {
            q1 q1Var = this.f193959a;
            ArrayList arrayList = q1Var.B;
            h1 h1Var = (h1) bVar;
            q1Var.h(arrayList != null ? s8.a(arrayList) : false, h1Var);
            boolean z18 = q1Var.f193914e;
            ArrayList arrayList2 = q1Var.B;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    v8 v8Var = ((u8) it.next()).f194260d;
                    v8Var.f194273d = z18;
                    if (!z18) {
                        v8Var.f194272c = false;
                    }
                }
            }
            RecyclerView recyclerView = h1Var.f193952b;
            if (recyclerView != null) {
                if (recyclerView.getAdapter() == null) {
                    recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
                    recyclerView.setHasFixedSize(true);
                    recyclerView.setAdapter(q1Var.F);
                } else {
                    c2 adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                }
            }
            if (q1Var.f193914e) {
                q1Var.i(false);
            }
        }
    }
}

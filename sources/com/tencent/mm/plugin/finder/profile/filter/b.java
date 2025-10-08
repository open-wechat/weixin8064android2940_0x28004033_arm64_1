package com.tencent.mm.plugin.finder.profile.filter;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileTabUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d05.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import sf2.d0;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class b implements q {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f116432a;

    /* renamed from: b, reason: collision with root package name */
    public final p f116433b;

    /* renamed from: c, reason: collision with root package name */
    public final String f116434c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f116435d;

    /* renamed from: e, reason: collision with root package name */
    public FinderCollectionFilterView f116436e;

    public b(Activity context, p collectionInfoList, String username) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(collectionInfoList, "collectionInfoList");
        kotlin.jvm.internal.o.g(username, "username");
        this.f116432a = context;
        this.f116433b = collectionInfoList;
        this.f116434c = username;
        this.f116435d = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public View getView() {
        return this.f116436e;
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public void h(boolean z16) {
        FinderCollectionFilterView finderCollectionFilterView = this.f116436e;
        if (finderCollectionFilterView != null) {
            m2.j("Finder.FinderCollectionFilterView", "notifyCoverChange: " + z16, null);
            b bVar = finderCollectionFilterView.f116419d;
            if (bVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            Iterator it = bVar.f116435d.iterator();
            while (it.hasNext()) {
                ((d0) it.next()).getClass();
            }
            WxRecyclerView wxRecyclerView = finderCollectionFilterView.f116420e;
            if (wxRecyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            c2 adapter = wxRecyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            int color = z16 ? finderCollectionFilterView.getContext().getResources().getColor(R.color.f35955ql) : finderCollectionFilterView.getContext().getResources().getColor(R.color.FG_1);
            TextView textView = (TextView) finderCollectionFilterView.findViewById(R.id.e4c);
            if (textView != null) {
                textView.setTextColor(color);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public boolean hasData() {
        return !this.f116433b.d().isEmpty();
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public void i() {
        FinderCollectionFilterView finderCollectionFilterView = this.f116436e;
        if (finderCollectionFilterView != null) {
            m2.j("Finder.FinderCollectionFilterView", "refresh", null);
            WxRecyclerView wxRecyclerView = finderCollectionFilterView.f116420e;
            if (wxRecyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            c2 adapter = wxRecyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            WxRecyclerView wxRecyclerView2 = finderCollectionFilterView.f116420e;
            if (wxRecyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            wxRecyclerView2.post(new e(finderCollectionFilterView));
        }
        m2.j("Finder.FinderCollectionFilterContract", "refresh, dataList size:" + this.f116435d.size(), null);
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public View k(int i16) {
        ArrayList arrayList = this.f116435d;
        arrayList.clear();
        LinkedList linkedListD = this.f116433b.d();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedListD, 10));
        Iterator it = linkedListD.iterator();
        while (it.hasNext()) {
            arrayList2.add(new d0((ss0) it.next()));
        }
        arrayList.addAll(arrayList2);
        Activity context = this.f116432a;
        FinderCollectionFilterView finderCollectionFilterView = new FinderCollectionFilterView(context);
        finderCollectionFilterView.a(this);
        if (arrayList.isEmpty()) {
            FinderCollectionFilterView finderCollectionFilterView2 = this.f116436e;
            if (finderCollectionFilterView2 != null) {
                finderCollectionFilterView2.setVisibility(8);
            }
        } else {
            kotlin.jvm.internal.o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            FinderProfileTabUIC finderProfileTabUIC = (FinderProfileTabUIC) zVar.a((AppCompatActivity) context).e(FinderProfileTabUIC.class);
            if (finderProfileTabUIC != null) {
                finderProfileTabUIC.f116544y = true;
                finderProfileTabUIC.J3();
                FinderCollectionFilterView finderCollectionFilterView3 = this.f116436e;
                if (finderCollectionFilterView3 != null) {
                    finderCollectionFilterView3.setVisibility(0);
                }
            }
        }
        this.f116436e = finderCollectionFilterView;
        return finderCollectionFilterView;
    }
}

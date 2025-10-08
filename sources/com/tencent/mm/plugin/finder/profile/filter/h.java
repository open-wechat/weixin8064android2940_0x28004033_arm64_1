package com.tencent.mm.plugin.finder.profile.filter;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileTabUIC;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d05.z;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.d0;
import sf2.f5;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class h implements q {

    /* renamed from: a */
    public final Activity f116442a;

    /* renamed from: b */
    public final ArrayList f116443b;

    /* renamed from: c */
    public final String f116444c;

    /* renamed from: d */
    public final int f116445d;

    /* renamed from: e */
    public final ArrayList f116446e;

    /* renamed from: f */
    public di5.p f116447f;

    /* renamed from: g */
    public boolean f116448g;

    /* renamed from: h */
    public FinderTopicFilterView f116449h;

    public h(Activity context, ArrayList outerDataList, String username, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 8) != 0 ? 1 : i16;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(outerDataList, "outerDataList");
        kotlin.jvm.internal.o.g(username, "username");
        this.f116442a = context;
        this.f116443b = outerDataList;
        this.f116444c = username;
        this.f116445d = i16;
        this.f116446e = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public View getView() {
        return this.f116449h;
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public void h(boolean z16) {
        c2 adapter;
        ArrayList arrayList;
        FinderTopicFilterView finderTopicFilterView = this.f116449h;
        if (finderTopicFilterView != null) {
            h hVar = finderTopicFilterView.presenter;
            if (hVar != null) {
                hVar.f116448g = z16;
            }
            if (hVar != null && (arrayList = hVar.f116446e) != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((f5) it.next()).f355355g = z16;
                }
            }
            WxRecyclerView wxRecyclerView = finderTopicFilterView.recyclerView;
            if (wxRecyclerView != null && (adapter = wxRecyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
            int color = z16 ? finderTopicFilterView.getContext().getResources().getColor(R.color.ql) : finderTopicFilterView.getContext().getResources().getColor(R.color.FG_1);
            TextView textView = (TextView) finderTopicFilterView.findViewById(R.id.e4c);
            if (textView != null) {
                textView.setTextColor(color);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public boolean hasData() {
        return !this.f116443b.isEmpty();
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public void i() {
        ArrayList arrayList = this.f116446e;
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.clear();
        ArrayList arrayList2 = this.f116443b;
        ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            f5 f5Var = new f5((vr2) it.next(), this.f116445d);
            f5Var.f355355g = this.f116448g;
            arrayList3.add(f5Var);
        }
        arrayList.addAll(arrayList3);
        if (arrayList.isEmpty()) {
            FinderTopicFilterView finderTopicFilterView = this.f116449h;
            if (finderTopicFilterView != null) {
                finderTopicFilterView.setVisibility(8);
            }
        } else {
            FinderTopicFilterView finderTopicFilterView2 = this.f116449h;
            if (finderTopicFilterView2 != null) {
                finderTopicFilterView2.setVisibility(0);
            }
        }
        FinderTopicFilterView finderTopicFilterView3 = this.f116449h;
        if (finderTopicFilterView3 != null) {
            finderTopicFilterView3.d();
        }
        m2.j("Finder.FinderTopicFilterContract", "refresh, dataList size:" + arrayList.size(), null);
        if (zIsEmpty && (!arrayList.isEmpty())) {
            g0.INSTANCE.kvStat(21570, this.f116444c + ",1,");
        }
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public View k(int i16) {
        ArrayList arrayList = this.f116446e;
        arrayList.clear();
        ArrayList arrayList2 = this.f116443b;
        ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            f5 f5Var = new f5((vr2) it.next(), i16);
            f5Var.f355355g = this.f116448g;
            arrayList3.add(f5Var);
        }
        arrayList.addAll(arrayList3);
        Activity context = this.f116442a;
        FinderTopicFilterView finderTopicFilterView = new FinderTopicFilterView(context);
        finderTopicFilterView.c(this);
        finderTopicFilterView.d();
        if (arrayList.isEmpty()) {
            FinderTopicFilterView finderTopicFilterView2 = this.f116449h;
            if (finderTopicFilterView2 != null) {
                finderTopicFilterView2.setVisibility(8);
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
                FinderTopicFilterView finderTopicFilterView3 = this.f116449h;
                if (finderTopicFilterView3 != null) {
                    finderTopicFilterView3.setVisibility(0);
                }
            }
        }
        this.f116449h = finderTopicFilterView;
        return finderTopicFilterView;
    }
}

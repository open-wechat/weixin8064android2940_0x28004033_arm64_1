package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class y6 implements gj2.c, q35.v, q35.m {

    /* renamed from: d, reason: collision with root package name */
    public final MMFragmentActivity f104912d;

    /* renamed from: e, reason: collision with root package name */
    public final j6 f104913e;

    /* renamed from: f, reason: collision with root package name */
    public final y32.s f104914f;

    /* renamed from: g, reason: collision with root package name */
    public final int f104915g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f104916h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f104917i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f104918m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f104919n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f104920o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f104921p;

    /* renamed from: q, reason: collision with root package name */
    public FTSSearchView f104922q;

    /* renamed from: r, reason: collision with root package name */
    public WxRecyclerAdapter f104923r;

    /* renamed from: s, reason: collision with root package name */
    public final l6 f104924s;

    /* renamed from: t, reason: collision with root package name */
    public final int f104925t;

    public y6(MMFragmentActivity context, j6 presenter, y32.s uiBinding, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(uiBinding, "uiBinding");
        this.f104912d = context;
        this.f104913e = presenter;
        this.f104914f = uiBinding;
        this.f104915g = i16;
        this.f104916h = oh5.h.a(new x6(this));
        this.f104917i = oh5.h.a(new v6(this));
        this.f104918m = oh5.h.a(new t6(this));
        this.f104919n = oh5.h.a(new s6(this));
        this.f104920o = oh5.h.a(new r6(this));
        this.f104921p = oh5.h.a(new w6(this));
        this.f104924s = new l6(this);
        this.f104925t = -1;
    }

    @Override // q35.m
    public boolean G0() {
        this.f104912d.hideVKB();
        FTSSearchView fTSSearchView = this.f104922q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        String inEditTextQuery = fTSSearchView.getFtsEditText().getInEditTextQuery();
        if (inEditTextQuery == null) {
            inEditTextQuery = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(inEditTextQuery)) {
            FTSSearchView fTSSearchView2 = this.f104922q;
            if (fTSSearchView2 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            if (com.tencent.mm.sdk.platformtools.x8.L0(fTSSearchView2.getFtsEditText().getTagList())) {
                return true;
            }
        }
        LinkedList linkedList = new LinkedList();
        FTSSearchView fTSSearchView3 = this.f104922q;
        if (fTSSearchView3 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        List<q35.w> tagList = fTSSearchView3.getFtsEditText().getTagList();
        kotlin.jvm.internal.o.f(tagList, "getTagList(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(tagList, 10));
        for (q35.w wVar : tagList) {
            kotlin.jvm.internal.o.e(wVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderInteractionSearchUIContract.TagModel");
            arrayList.add((k6) wVar);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String string = ((k6) it.next()).f104472d.f355352d.getString(0);
            if (string == null) {
                string = "";
            }
            linkedList.add(string);
        }
        this.f104913e.i(inEditTextQuery, linkedList);
        return true;
    }

    @Override // q35.m
    public void R1(boolean z16) {
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    public final FinderRefreshLayout a() {
        return (FinderRefreshLayout) ((oh5.n) this.f104917i).getValue();
    }

    public final LinearLayout e() {
        return (LinearLayout) ((oh5.n) this.f104921p).getValue();
    }

    public final boolean f() {
        return !com.tencent.mm.sdk.platformtools.x8.L0(this.f104913e.f104430e) && this.f104915g == 2;
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f104912d;
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) ((oh5.n) this.f104918m).getValue();
    }

    @Override // q35.v
    public void onClickBackBtn(View view) {
        MMFragmentActivity mMFragmentActivity = this.f104912d;
        mMFragmentActivity.hideVKB();
        mMFragmentActivity.finish();
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        FTSSearchView fTSSearchView = this.f104922q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().m();
        this.f104912d.showVKB();
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        boolean zL0 = com.tencent.mm.sdk.platformtools.x8.L0(list);
        MMFragmentActivity mMFragmentActivity = this.f104912d;
        if (zL0) {
            FTSSearchView fTSSearchView = this.f104922q;
            if (fTSSearchView == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView.getFtsEditText().setHint(mMFragmentActivity.getString(R.string.f47323d10));
        } else {
            FTSSearchView fTSSearchView2 = this.f104922q;
            if (fTSSearchView2 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView2.getFtsEditText().setHint(mMFragmentActivity.getString(R.string.f47324d11));
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2) && com.tencent.mm.sdk.platformtools.x8.L0(list)) {
            if (f()) {
                e().setVisibility(0);
            }
            ((LinearLayout) ((oh5.n) this.f104920o).getValue()).setVisibility(8);
            ((TextView) ((oh5.n) this.f104919n).getValue()).setVisibility(8);
            a().setVisibility(8);
        }
    }
}

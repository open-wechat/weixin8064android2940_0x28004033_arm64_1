package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderPoiManageUI;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class pm implements gj2.c {

    /* renamed from: d, reason: collision with root package name */
    public final FinderPoiManageUI f102889d;

    /* renamed from: e, reason: collision with root package name */
    public final fm f102890e;

    /* renamed from: f, reason: collision with root package name */
    public RefreshLoadMoreLayout f102891f;

    /* renamed from: g, reason: collision with root package name */
    public o55.r f102892g;

    /* renamed from: h, reason: collision with root package name */
    public WxRecyclerAdapter f102893h;

    public pm(FinderPoiManageUI activity, fm presenter) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f102889d = activity;
        this.f102890e = presenter;
    }

    public static final void a(pm pmVar, boolean z16) {
        View viewFindViewById = pmVar.f102889d.findViewById(R.id.f40819dg3);
        if (viewFindViewById != null) {
            WeImageView weImageView = (WeImageView) viewFindViewById.findViewById(R.id.m2c);
            if (!z16) {
                if (weImageView == null) {
                    return;
                }
                weImageView.setVisibility(8);
            } else if (weImageView != null) {
                weImageView.setVisibility(0);
                weImageView.setOnClickListener(new lm(viewFindViewById));
            }
        }
    }

    public final void e(boolean z16, int i16, int i17) {
        if (i16 < 0 || i17 <= 0) {
            WxRecyclerAdapter wxRecyclerAdapter = this.f102893h;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter.notifyDataSetChanged();
        } else {
            WxRecyclerAdapter wxRecyclerAdapter2 = this.f102893h;
            if (wxRecyclerAdapter2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter2.notifyItemRangeInserted(i16, i17);
        }
        fm fmVar = this.f102890e;
        if (z16) {
            s65.q3 q3Var = new s65.q3(0);
            q3Var.f352593f = fmVar.f100894o;
            q3Var.f352595h = i17;
            if (i17 > 0) {
                q3Var.f352594g = false;
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f102891f;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.onPreFinishLoadMoreSmooth(q3Var);
                return;
            } else {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f102891f;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout2.P(0);
        if (fmVar.f100894o) {
            return;
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f102891f;
        if (refreshLoadMoreLayout3 != null) {
            RefreshLoadMoreLayout.I(refreshLoadMoreLayout3, null, 1, null);
        } else {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f102889d;
    }
}

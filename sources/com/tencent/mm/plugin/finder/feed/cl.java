package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import wq4.al2;
import wq4.n94;

/* loaded from: classes2.dex */
public final class cl extends j1 {
    public final int A;
    public final int B;
    public final n94 C;
    public View D;
    public com.tencent.mm.plugin.finder.profile.filter.q E;
    public final int F;

    /* renamed from: v */
    public final String f100624v;

    /* renamed from: w */
    public final String f100625w;

    /* renamed from: x */
    public final int f100626x;

    /* renamed from: y */
    public final int f100627y;

    /* renamed from: z */
    public final String f100628z;

    /* JADX WARN: Illegal instructions before constructor call */
    public cl(MMActivity context, int i16, int i17, boolean z16, String finderAuthorUsername, String finderMemberTicket, int i18, int i19, String memberTitle, int i26, int i27, n94 n94Var, int i28, kotlin.jvm.internal.i iVar) {
        boolean z17 = (i28 & 8) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(finderAuthorUsername, "finderAuthorUsername");
        kotlin.jvm.internal.o.g(finderMemberTicket, "finderMemberTicket");
        kotlin.jvm.internal.o.g(memberTitle, "memberTitle");
        super(context, i16, i17, z17, 0, false, 48, null);
        this.f100624v = finderAuthorUsername;
        this.f100625w = finderMemberTicket;
        this.f100626x = i18;
        this.f100627y = i19;
        this.f100628z = memberTitle;
        this.A = i26;
        this.B = i27;
        this.C = n94Var;
        this.F = 10000002;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void C(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            return;
        }
        ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = holder.getItemViewType() == this.F;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(androidx.recyclerview.widget.c2 adapter, View view, int i16) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX < 0 || iX >= u().f103191e.getSize()) {
            return;
        }
        sf2.j5 j5Var = (sf2.j5) u().f103191e.getDataListJustForAdapter().get(iX);
        if (j5Var instanceof BaseFinderFeed) {
            Intent intent = new Intent();
            BaseFeedLoader.saveCache$default(u().f103191e, intent, iX, null, 4, null);
            z22.x.e(intent, view, 0L, false, false, z22.u.ya(z22.u.f441242d, getRecyclerView(), ((BaseFinderFeed) j5Var).getFeedObject().getId(), u().f103191e.getDataListJustForAdapter(), null, 8, null), 14, null);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j0Var.Ad(context, intent, this.f100624v, this.f100625w, this.f100626x, this.f100627y, this.f100628z, Integer.valueOf(this.A), Integer.valueOf(this.B), 0, 0);
            MMActivity activity = this.f101159d;
            kotlin.jvm.internal.o.g(activity, "activity");
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            long itemId = j5Var.getItemId();
            RecyclerView recyclerView = this.f101166n.getRecyclerView();
            String string = ((BaseFinderFeed) j5Var).getUdfKv().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            fk2.f3.vb((fk2.f3) mVarC, al2VarJ3, itemId, recyclerView, 0, wk5.i0.r(string, ",", ";", false), i16, null, 72, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void n(ArrayList data) {
        View viewJ;
        kotlin.jvm.internal.o.g(data, "data");
        super.n(data);
        n94 n94Var = this.C;
        if (n94Var != null) {
            this.E = new com.tencent.mm.plugin.finder.profile.filter.b(this.f101159d, new com.tencent.mm.plugin.finder.profile.filter.g(n94Var), this.f100624v);
        }
        com.tencent.mm.plugin.finder.profile.filter.q qVar = this.E;
        if ((qVar != null ? qVar.getView() : null) == null) {
            com.tencent.mm.plugin.finder.profile.filter.q qVar2 = this.E;
            if (qVar2 != null && qVar2.hasData()) {
                androidx.recyclerview.widget.c2 adapter = getRecyclerView().getAdapter();
                WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                if (wxRecyclerAdapter == null || ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
                    return;
                }
                com.tencent.mm.plugin.finder.profile.filter.q qVar3 = this.E;
                if (qVar3 != null && (viewJ = com.tencent.mm.plugin.finder.profile.filter.q.j(qVar3, 0, 1, null)) != null) {
                    c75.n0.Q(wxRecyclerAdapter, viewJ, this.F, false, 4, null);
                }
                com.tencent.mm.plugin.finder.profile.filter.q qVar4 = this.E;
                if (qVar4 != null) {
                    qVar4.i();
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        View view = this.D;
        return view == null ? this.f101159d.findViewById(R.id.dg3) : view;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        ((xc0) this.f101170r).getClass();
        return new wc0();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f101170r.d(context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}

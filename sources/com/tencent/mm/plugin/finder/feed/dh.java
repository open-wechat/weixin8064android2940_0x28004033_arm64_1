package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.c30;

/* loaded from: classes2.dex */
public final class dh implements h10, c75.x, c75.y {

    /* renamed from: d, reason: collision with root package name */
    public final Context f100697d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f100698e;

    /* renamed from: f, reason: collision with root package name */
    public tn2.f f100699f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f100700g;

    /* renamed from: h, reason: collision with root package name */
    public int f100701h;

    /* renamed from: i, reason: collision with root package name */
    public FinderItem f100702i;

    /* renamed from: m, reason: collision with root package name */
    public final sf2.m6 f100703m;

    /* renamed from: n, reason: collision with root package name */
    public String f100704n;

    public dh(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f100697d = context;
        this.f100698e = new ArrayList();
        this.f100703m = new sf2.m6();
        this.f100704n = "";
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public WxRecyclerAdapter a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderLiveLikeDrawerPresenter$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new com.tencent.mm.plugin.finder.convert.xk();
            }
        }, this.f100698e, true);
        wxRecyclerAdapter.setHasStableIds(false);
        wxRecyclerAdapter.f20416o = this;
        wxRecyclerAdapter.f20415n = this;
        return wxRecyclerAdapter;
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public androidx.recyclerview.widget.m2 b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new ch();
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public void c(tn2.f builder, FinderItem finderItem, com.tencent.mm.protobuf.g gVar, LinkedList linkedList) throws Resources.NotFoundException {
        FinderObject feedObject;
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f100699f = builder;
        this.f100702i = finderItem;
        if (finderItem != null) {
            jm2.g1 g1Var = jm2.m1.f281150g;
            jm2.m1 m1Var = jm2.m1.f281151h;
            LinkedList<FinderCommentInfo> linkedListH = m1Var.h(finderItem.getFeedObject());
            this.f100701h = m1Var.g(finderItem.getFeedObject());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLikeDrawerPresenter", "onAttach " + finderItem.getId(), null);
            ArrayList arrayList = this.f100698e;
            arrayList.clear();
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedListH, 10));
            for (FinderCommentInfo finderCommentInfo : linkedListH) {
                c30 c30Var = new c30();
                c30Var.set(0, finderCommentInfo.getUsername());
                sf2.h0 h0Var = new sf2.h0(c30Var);
                h0Var.f355381e = kotlin.jvm.internal.o.b(this.f100704n, h0Var.f355380d.getString(0));
                arrayList2.add(h0Var);
            }
            arrayList.addAll(arrayList2);
        }
        tn2.f fVar = this.f100699f;
        if (fVar != null) {
            TextView textViewH = fVar.h();
            pp2.w5 w5Var = (pp2.w5) bv4.n0.c(pp2.w5.class);
            pp2.p5 p5Var = new pp2.p5();
            FinderItem finderItem2 = this.f100702i;
            p5Var.f329543b = finderItem2 != null ? finderItem2.getFeedObject() : null;
            p5Var.f329544c = this.f100701h;
            p5Var.f329546e = this.f100703m;
            p5Var.f329545d = false;
            dl2.c0 c0Var = dl2.c0.f214813a;
            FinderItem finderItem3 = this.f100702i;
            p5Var.f329542a = c0Var.e((finderItem3 == null || (feedObject = finderItem3.getFeedObject()) == null) ? 0 : feedObject.getObjectType());
            ((jk2.m0) w5Var).ma(textViewH, p5Var);
        }
        builder.g(false);
        tn2.f fVar2 = this.f100699f;
        if (fVar2 != null) {
            fVar2.k().l(true);
        }
        builder.o().getRecyclerView().setLayoutFrozen(false);
        tn2.f fVar3 = this.f100699f;
        if (fVar3 != null) {
            RefreshLoadMoreLayout.I(fVar3.o(), null, 1, null);
        }
        androidx.recyclerview.widget.c2 adapter = builder.o().getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        this.f100700g = true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public void d(Context context, FrameLayout headerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(headerLayout, "headerLayout");
        View viewFindViewById = headerLayout.findViewById(R.id.d4y);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLiveLikeDrawerPresenter", "doExtraTitleChange", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderLiveLikeDrawerPresenter", "doExtraTitleChange", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        headerLayout.findViewById(R.id.d4y).setOnClickListener(new bh(context));
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public int f() {
        return this.f100698e.size();
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public void g(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public int getScene() {
        com.tencent.mm.plugin.finder.view.pb pbVar = FinderLikeDrawer.D;
        return 4;
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public RecyclerView.LayoutManager h(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new LinearLayoutManager(context, 1, false);
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public void onDetach() {
        if (!this.f100700g) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLikeDrawerPresenter", "onDetach: cannot detach when have not attached", null);
            return;
        }
        this.f100700g = false;
        tn2.f fVar = this.f100699f;
        RecyclerView recyclerView = fVar != null ? fVar.o().getRecyclerView() : null;
        if (recyclerView != null) {
            recyclerView.setLayoutFrozen(true);
        }
        this.f100699f = null;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f100698e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        sf2.h0 h0Var = (sf2.h0) obj;
        Intent intent = new Intent();
        intent.putExtra("Nickname", ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(h0Var.f355380d.getString(0), true).S0());
        intent.putExtra("showInteraction", true);
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        com.tencent.mm.plugin.finder.assist.j0.Gh((com.tencent.mm.plugin.finder.assist.j0) mVarC, this.f100697d, h0Var.f355380d.getString(0), intent, 0, null, 16, null);
    }
}

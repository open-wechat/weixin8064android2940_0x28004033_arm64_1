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
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.c30;

/* loaded from: classes2.dex */
public final class e7 implements h10, c75.x, c75.y {

    /* renamed from: d, reason: collision with root package name */
    public final Context f100765d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f100766e;

    /* renamed from: f, reason: collision with root package name */
    public tn2.f f100767f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f100768g;

    public e7(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f100765d = context;
        this.f100766e = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public WxRecyclerAdapter a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderCommentRecommendDrawerPresenter$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new com.tencent.mm.plugin.finder.convert.m1();
            }
        }, this.f100766e, true);
        wxRecyclerAdapter.setHasStableIds(false);
        wxRecyclerAdapter.f20416o = this;
        wxRecyclerAdapter.f20415n = this;
        return wxRecyclerAdapter;
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public androidx.recyclerview.widget.m2 b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new d7();
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public void c(tn2.f builder, FinderItem finderItem, com.tencent.mm.protobuf.g gVar, LinkedList linkedList) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f100767f = builder;
        StringBuilder sb6 = new StringBuilder("onAttach ");
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentRecommendDrawerPresenter", sb6.toString(), null);
        ArrayList arrayList = this.f100766e;
        arrayList.clear();
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(new sf2.h0((c30) it.next()));
            }
        }
        tn2.f fVar = this.f100767f;
        if (fVar != null) {
            TextView textViewH = fVar.h();
            int dimension = (int) textViewH.getResources().getDimension(R.dimen.f36506cn);
            if (arrayList.size() == 0) {
                String string = textViewH.getResources().getString(R.string.d1r);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                Context context = textViewH.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                textViewH.setText(j42.q0.i(string, context, '#', R.raw.icons_filled_channels_like_bold, R.color.FG_0, dimension, dimension));
            } else {
                String string2 = textViewH.getContext().getString(R.string.f47331d20, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1(com.tencent.mm.plugin.finder.assist.w2.h(arrayList.size()), 0)));
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                Context context2 = textViewH.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                textViewH.setText(j42.q0.i(string2, context2, '#', R.raw.icons_filled_channels_like_bold, R.color.FG_0, dimension, dimension));
            }
        }
        builder.g(false);
        tn2.f fVar2 = this.f100767f;
        if (fVar2 != null) {
            fVar2.k().l(true);
        }
        builder.o().getRecyclerView().setLayoutFrozen(false);
        tn2.f fVar3 = this.f100767f;
        if (fVar3 != null) {
            RefreshLoadMoreLayout.I(fVar3.o(), null, 1, null);
        }
        androidx.recyclerview.widget.c2 adapter = builder.o().getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        this.f100768g = true;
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
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCommentRecommendDrawerPresenter", "doExtraTitleChange", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderCommentRecommendDrawerPresenter", "doExtraTitleChange", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        headerLayout.findViewById(R.id.d4y).setOnClickListener(new c7(context));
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
        return this.f100766e.size();
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public void g(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public int getScene() {
        com.tencent.mm.plugin.finder.view.pb pbVar = FinderLikeDrawer.D;
        return 3;
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public RecyclerView.LayoutManager h(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new LinearLayoutManager(context, 1, false);
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public void onDetach() {
        if (!this.f100768g) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentRecommendDrawerPresenter", "onDetach: cannot detach when have not attached", null);
            return;
        }
        this.f100768g = false;
        tn2.f fVar = this.f100767f;
        RecyclerView recyclerView = fVar != null ? fVar.o().getRecyclerView() : null;
        if (recyclerView != null) {
            recyclerView.setLayoutFrozen(true);
        }
        this.f100767f = null;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f100766e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        sf2.h0 h0Var = (sf2.h0) obj;
        Intent intent = new Intent();
        intent.putExtra("Nickname", ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(h0Var.f355380d.getString(0), true).S0());
        intent.putExtra("showInteraction", true);
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        com.tencent.mm.plugin.finder.assist.j0.Gh((com.tencent.mm.plugin.finder.assist.j0) mVarC, this.f100765d, h0Var.f355380d.getString(0), intent, 0, null, 16, null);
    }
}

package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class td extends c75.r {

    /* renamed from: g */
    public static final long f98901g = System.nanoTime();

    /* renamed from: h */
    public static final /* synthetic */ int f98902h = 0;

    /* renamed from: e */
    public final com.tencent.mm.plugin.finder.feed.nr f98903e;

    /* renamed from: f */
    public final qd f98904f;

    public td(com.tencent.mm.plugin.finder.feed.nr presenter) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f98903e = presenter;
        this.f98904f = new qd(this);
    }

    @Override // c75.r
    public int e() {
        return R.layout.ajb;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.s1 item = (sf2.s1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        throw null;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), 2);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) holder.n(R.id.ggu);
        wxRecyclerView.setLayoutManager(gridLayoutManager);
        wxRecyclerView.N(new rd());
        ArrayList arrayList = new ArrayList();
        wxRecyclerView.setTag(arrayList);
        wxRecyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.convert.FinderFeedFullFoldedConvert$onCreateViewHolder$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new rj(this.this$0.f98904f);
            }
        }, arrayList, true));
        Context context = holder.f20431e;
        int iH = com.tencent.mm.ui.nk.h(context);
        int iA = com.tencent.mm.ui.nk.a(context);
        float dimension = context.getResources().getDimension(R.dimen.cn);
        ViewGroup.LayoutParams layoutParams = holder.n(R.id.ocp).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = iH + iA + ((int) dimension);
        s65.a1.h(wxRecyclerView, new sd(arrayList));
    }
}

package com.tencent.mm.plugin.finder.profile.filter;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.m2;
import c75.r;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.x;
import com.tencent.mm.plugin.finder.feed.flow.FlowLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import fk2.x1;
import kotlin.Metadata;
import ph5.b1;
import sf2.d0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB#\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\r\u0010\u0011J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0006\u0010\b\u001a\u00020\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/filter/FinderCollectionFilterView;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerAdapter;", "Lsf2/d0;", "adapter", "Loh5/f0;", "setOnItemClickListener", "Landroidx/recyclerview/widget/m2;", "getItemDecoration", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderCollectionFilterView extends FrameLayout {

    /* renamed from: h */
    public static final /* synthetic */ int f116418h = 0;

    /* renamed from: d */
    public b f116419d;

    /* renamed from: e */
    public WxRecyclerView f116420e;

    /* renamed from: f */
    public FlowLayoutManager f116421f;

    /* renamed from: g */
    public TextView f116422g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCollectionFilterView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    private final void setOnItemClickListener(WxRecyclerAdapter<d0> wxRecyclerAdapter) {
        wxRecyclerAdapter.f20416o = new f(wxRecyclerAdapter, this);
    }

    public final void a(b contract) {
        Intent intent;
        kotlin.jvm.internal.o.g(contract, "contract");
        this.f116419d = contract;
        LayoutInflater.from(getContext()).inflate(R.layout.b6h, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.e4q);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewFindViewById;
        this.f116420e = wxRecyclerView;
        wxRecyclerView.N(getItemDecoration());
        FlowLayoutManager flowLayoutManager = new FlowLayoutManager();
        this.f116421f = flowLayoutManager;
        flowLayoutManager.f100883o = 2;
        WxRecyclerView wxRecyclerView2 = this.f116420e;
        if (wxRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        wxRecyclerView2.setLayoutManager(flowLayoutManager);
        WxRecyclerAdapter<d0> wxRecyclerAdapter = new WxRecyclerAdapter<>(new s() { // from class: com.tencent.mm.plugin.finder.profile.filter.FinderCollectionFilterView$buildItemCoverts$1
            @Override // c75.s
            public r getItemConvert(int type) {
                if (type != d0.class.getName().hashCode()) {
                    j42.k.a("Finder.FinderCollectionFilterView", type);
                    return new l2();
                }
                b bVar = this.this$0.f116419d;
                if (bVar == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                if (bVar != null) {
                    return new x(bVar.f116434c, bVar.f116433b.c());
                }
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
        }, contract.f116435d, false);
        setOnItemClickListener(wxRecyclerAdapter);
        WxRecyclerView wxRecyclerView3 = this.f116420e;
        if (wxRecyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        wxRecyclerView3.setAdapter(wxRecyclerAdapter);
        WxRecyclerView wxRecyclerView4 = this.f116420e;
        if (wxRecyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        wxRecyclerView4.setItemAnimator(new kr.k());
        View viewFindViewById2 = findViewById(R.id.e4c);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f116422g = textView;
        textView.setOnClickListener(new d(this));
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        long longExtra = -1;
        if (activity != null && (intent = activity.getIntent()) != null) {
            longExtra = intent.getLongExtra("finder_read_feed_id", -1L);
        }
        x1 x1Var = x1.f230685a;
        TextView textView2 = this.f116422g;
        if (textView2 != null) {
            x1.l(x1Var, textView2, "more_collection", 0, 0, b1.d(new oh5.l("feed_id", v.t(longExtra))), null, 44, null);
        } else {
            kotlin.jvm.internal.o.o("moreArrow");
            throw null;
        }
    }

    public final m2 getItemDecoration() {
        return new c();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCollectionFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCollectionFilterView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}

package com.tencent.mm.plugin.profile.ui.tab.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.c2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.FlowLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import dz0.w6;
import hg3.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ng3.s;
import ng3.t;
import ng3.u;
import ng3.x;
import ng3.z;
import pp2.f5;
import pp2.pa;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010?\u001a\u00020>\u0012\b\u0010A\u001a\u0004\u0018\u00010@\u00a2\u0006\u0004\bB\u0010CB#\b\u0016\u0012\u0006\u0010?\u001a\u00020>\u0012\b\u0010A\u001a\u0004\u0018\u00010@\u0012\u0006\u0010D\u001a\u00020/\u00a2\u0006\u0004\bB\u0010EJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0006\u0010\b\u001a\u00020\u0007R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010.\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010\u0013\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010:\u001a\u0002078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=\u00a8\u0006F"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/view/BizProfileTopicFlowView;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerAdapter;", "Lhg3/y;", "adapter", "Loh5/f0;", "setOnItemClickListener", "Landroidx/recyclerview/widget/m2;", "getItemDecoration", "Lng3/s;", "d", "Lng3/s;", "getPresenter", "()Lng3/s;", "setPresenter", "(Lng3/s;)V", "presenter", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "e", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "getRecyclerView", "()Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "setRecyclerView", "(Lcom/tencent/mm/view/recyclerview/WxRecyclerView;)V", "recyclerView", "f", "Lcom/tencent/mm/view/recyclerview/WxRecyclerAdapter;", "getAdapter", "()Lcom/tencent/mm/view/recyclerview/WxRecyclerAdapter;", "setAdapter", "(Lcom/tencent/mm/view/recyclerview/WxRecyclerAdapter;)V", "g", "getFoldAdapter", "setFoldAdapter", "foldAdapter", "Lpp2/pa;", "h", "Lpp2/pa;", "getLayoutManager", "()Lpp2/pa;", "setLayoutManager", "(Lpp2/pa;)V", "layoutManager", "i", "getFoldRecyclerView", "setFoldRecyclerView", "foldRecyclerView", "", "m", "I", "getFoldHeight", "()I", "setFoldHeight", "(I)V", "foldHeight", "", "n", "Z", "isFold", "()Z", "setFold", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class BizProfileTopicFlowView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public s presenter;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public WxRecyclerView recyclerView;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public WxRecyclerAdapter adapter;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public WxRecyclerAdapter foldAdapter;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public pa layoutManager;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public WxRecyclerView foldRecyclerView;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int foldHeight;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public boolean isFold;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BizProfileTopicFlowView(Context context) {
        super(context);
        o.g(context, "context");
    }

    public static final void a(BizProfileTopicFlowView bizProfileTopicFlowView, boolean z16) {
        ArrayList arrayList;
        bizProfileTopicFlowView.getClass();
        ((w6) ((f5) n0.c(f5.class))).getClass();
        FlowLayoutManager flowLayoutManager = new FlowLayoutManager();
        flowLayoutManager.f116385r = true;
        if (bizProfileTopicFlowView.foldRecyclerView == null) {
            WxRecyclerView wxRecyclerView = (WxRecyclerView) bizProfileTopicFlowView.findViewById(R.id.e4s);
            bizProfileTopicFlowView.foldRecyclerView = wxRecyclerView;
            if (wxRecyclerView != null) {
                wxRecyclerView.N(bizProfileTopicFlowView.getItemDecoration());
            }
            WxRecyclerView wxRecyclerView2 = bizProfileTopicFlowView.foldRecyclerView;
            if (wxRecyclerView2 != null) {
                wxRecyclerView2.setLayoutManager(flowLayoutManager);
            }
            WxRecyclerView wxRecyclerView3 = bizProfileTopicFlowView.foldRecyclerView;
            if (wxRecyclerView3 != null) {
                wxRecyclerView3.setNestedScrollingEnabled(false);
            }
            pa paVar = bizProfileTopicFlowView.layoutManager;
            int iO = paVar != null ? ((FlowLayoutManager) paVar).o(0) : 0;
            ArrayList arrayList2 = new ArrayList();
            s sVar = bizProfileTopicFlowView.presenter;
            if (sVar != null && (arrayList = sVar.f311179d) != null) {
                List listSubList = arrayList.subList(iO, arrayList.size());
                o.f(listSubList, "subList(...)");
                arrayList2.addAll(listSubList);
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            WxRecyclerAdapter<y> wxRecyclerAdapter = new WxRecyclerAdapter<>(new BizProfileTopicFlowView$buildItemCoverts$1(), arrayList2, false);
            bizProfileTopicFlowView.setOnItemClickListener(wxRecyclerAdapter);
            bizProfileTopicFlowView.foldAdapter = wxRecyclerAdapter;
            WxRecyclerView wxRecyclerView4 = bizProfileTopicFlowView.foldRecyclerView;
            if (wxRecyclerView4 != null) {
                wxRecyclerView4.setAdapter(wxRecyclerAdapter);
            }
            WxRecyclerView wxRecyclerView5 = bizProfileTopicFlowView.foldRecyclerView;
            if (wxRecyclerView5 != null) {
                wxRecyclerView5.setVisibility(0);
            }
        }
        int i16 = bizProfileTopicFlowView.foldHeight;
        if (i16 > 0) {
            if (z16) {
                bizProfileTopicFlowView.d(0, i16, 0.0f, 1.0f);
                return;
            } else {
                bizProfileTopicFlowView.d(i16, 0, 1.0f, 0.0f);
                return;
            }
        }
        WxRecyclerView wxRecyclerView6 = bizProfileTopicFlowView.foldRecyclerView;
        if (wxRecyclerView6 != null) {
            wxRecyclerView6.post(new ng3.y(bizProfileTopicFlowView, flowLayoutManager, z16));
        }
    }

    private final void setOnItemClickListener(WxRecyclerAdapter<y> wxRecyclerAdapter) {
        wxRecyclerAdapter.f20416o = new x(this);
    }

    public final void b(s presenter) {
        o.g(presenter, "presenter");
        this.presenter = presenter;
        LayoutInflater.from(getContext()).inflate(R.layout.f44784a11, (ViewGroup) this, true);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.e4q);
        this.recyclerView = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.N(getItemDecoration());
        }
        WxRecyclerView wxRecyclerView2 = this.recyclerView;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setNestedScrollingEnabled(false);
        }
        ((w6) ((f5) n0.c(f5.class))).getClass();
        FlowLayoutManager flowLayoutManager = new FlowLayoutManager();
        flowLayoutManager.f116385r = true;
        this.layoutManager = flowLayoutManager;
        WxRecyclerView wxRecyclerView3 = this.recyclerView;
        if (wxRecyclerView3 != null) {
            wxRecyclerView3.setLayoutManager(flowLayoutManager);
        }
        WxRecyclerAdapter<y> wxRecyclerAdapter = new WxRecyclerAdapter<>(new BizProfileTopicFlowView$buildItemCoverts$1(), presenter.f311179d, false);
        setOnItemClickListener(wxRecyclerAdapter);
        this.adapter = wxRecyclerAdapter;
        WxRecyclerView wxRecyclerView4 = this.recyclerView;
        if (wxRecyclerView4 == null) {
            return;
        }
        wxRecyclerView4.setAdapter(wxRecyclerAdapter);
    }

    public final void c() {
        c2 adapter;
        m2.j("BizProfileTopicFlowView", "refresh", null);
        pa paVar = this.layoutManager;
        if (paVar != null) {
            ((FlowLayoutManager) paVar).f116384q = true;
        }
        WxRecyclerView wxRecyclerView = this.recyclerView;
        if (wxRecyclerView != null && (adapter = wxRecyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        WxRecyclerView wxRecyclerView2 = this.recyclerView;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.post(new u(this));
        }
    }

    public final void d(int i16, int i17, float f16, float f17) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, i17);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new z(this));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.foldRecyclerView, "alpha", f16, f17);
        objectAnimatorOfFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfInt).with(objectAnimatorOfFloat);
        animatorSet.start();
    }

    public final WxRecyclerAdapter<y> getAdapter() {
        return this.adapter;
    }

    public final WxRecyclerAdapter<y> getFoldAdapter() {
        return this.foldAdapter;
    }

    public final int getFoldHeight() {
        return this.foldHeight;
    }

    public final WxRecyclerView getFoldRecyclerView() {
        return this.foldRecyclerView;
    }

    public final androidx.recyclerview.widget.m2 getItemDecoration() {
        return new t();
    }

    public final pa getLayoutManager() {
        return this.layoutManager;
    }

    public final s getPresenter() {
        return this.presenter;
    }

    public final WxRecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final void setAdapter(WxRecyclerAdapter<y> wxRecyclerAdapter) {
        this.adapter = wxRecyclerAdapter;
    }

    public final void setFold(boolean z16) {
        this.isFold = z16;
    }

    public final void setFoldAdapter(WxRecyclerAdapter<y> wxRecyclerAdapter) {
        this.foldAdapter = wxRecyclerAdapter;
    }

    public final void setFoldHeight(int i16) {
        this.foldHeight = i16;
    }

    public final void setFoldRecyclerView(WxRecyclerView wxRecyclerView) {
        this.foldRecyclerView = wxRecyclerView;
    }

    public final void setLayoutManager(pa paVar) {
        this.layoutManager = paVar;
    }

    public final void setPresenter(s sVar) {
        this.presenter = sVar;
    }

    public final void setRecyclerView(WxRecyclerView wxRecyclerView) {
        this.recyclerView = wxRecyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BizProfileTopicFlowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BizProfileTopicFlowView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}

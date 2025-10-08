package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u00042\u00020\u0005B\u0019\b\u0016\u0012\u0006\u00103\u001a\u00020+\u0012\u0006\u00105\u001a\u000204\u00a2\u0006\u0004\b6\u00107B!\b\u0016\u0012\u0006\u00103\u001a\u00020+\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00109\u001a\u000208\u00a2\u0006\u0004\b6\u0010:J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0014\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\u001c8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101\u00a8\u0006;"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveLoopBannerView;", "Data", "Landroidx/recyclerview/widget/h3;", "ViewHolder", "Landroid/widget/FrameLayout;", "Ls65/k3;", "", "getLoopDuration", "Ljava/util/LinkedList;", "taskInfo", "Loh5/f0;", "setBannerDataList", "Lcom/tencent/mm/view/RecyclerHorizontalViewPager;", "d", "Lcom/tencent/mm/view/RecyclerHorizontalViewPager;", "getPagerView", "()Lcom/tencent/mm/view/RecyclerHorizontalViewPager;", "setPagerView", "(Lcom/tencent/mm/view/RecyclerHorizontalViewPager;)V", "pagerView", "Landroid/view/View;", "e", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "setRoot", "(Landroid/view/View;)V", "root", "Landroidx/recyclerview/widget/c2;", "f", "Landroidx/recyclerview/widget/c2;", "getAdapter", "()Landroidx/recyclerview/widget/c2;", "setAdapter", "(Landroidx/recyclerview/widget/c2;)V", "adapter", "g", "Ljava/util/LinkedList;", "getDataList", "()Ljava/util/LinkedList;", "setDataList", "(Ljava/util/LinkedList;)V", "dataList", "Landroid/content/Context;", "h", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mContext", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class FinderLiveLoopBannerView<Data, ViewHolder extends androidx.recyclerview.widget.h3> extends FrameLayout implements s65.k3 {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public RecyclerHorizontalViewPager pagerView;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public View root;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public androidx.recyclerview.widget.c2 adapter;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public LinkedList dataList;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public Context mContext;

    /* renamed from: i, reason: collision with root package name */
    public volatile int f111155i;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f111156m;

    /* renamed from: n, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f111157n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLoopBannerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.dataList = new LinkedList();
        this.f111156m = true;
        this.f111157n = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new am(this));
        c(context);
    }

    public static final void b(FinderLiveLoopBannerView finderLiveLoopBannerView) {
        if (finderLiveLoopBannerView.getVisibility() != 0) {
            return;
        }
        if (finderLiveLoopBannerView.dataList.size() == 0) {
            finderLiveLoopBannerView.f111157n.removeMessages(1);
            finderLiveLoopBannerView.setVisibility(8);
            return;
        }
        if (finderLiveLoopBannerView.dataList.size() == 1) {
            finderLiveLoopBannerView.f111157n.removeMessages(1);
            return;
        }
        finderLiveLoopBannerView.f111157n.removeMessages(1);
        int i16 = finderLiveLoopBannerView.f111155i + 1;
        if (i16 >= finderLiveLoopBannerView.dataList.size()) {
            i16 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTaskBannerView", "[startLoop] targetPosition:" + i16, null);
        finderLiveLoopBannerView.getPagerView().post(new cm(finderLiveLoopBannerView, finderLiveLoopBannerView.f111157n.obtainMessage(1, i16, 0)));
    }

    @Override // s65.k3
    public void a(int i16, boolean z16, boolean z17) {
    }

    public final void c(Context context) {
        setMContext(context);
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.b06, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        setRoot(viewInflate);
        View viewFindViewById = getRoot().findViewById(R.id.fn6);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        setPagerView((RecyclerHorizontalViewPager) viewFindViewById);
        getPagerView().setPageChangeListener(this);
        getPagerView().setFrozeTouch(true);
        getPagerView().setHasFixedSize(false);
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(context);
        finderLinearLayoutManager.f124614x = 80.0f;
        finderLinearLayoutManager.f7557u = 3;
        finderLinearLayoutManager.setItemPrefetchEnabled(true);
        finderLinearLayoutManager.Q(0);
        getPagerView().setLayoutManager(finderLinearLayoutManager);
        setAdapter(new bm(this));
        getPagerView().setAdapter(getAdapter());
    }

    public abstract void d(androidx.recyclerview.widget.h3 h3Var, int i16);

    public abstract androidx.recyclerview.widget.h3 e(ViewGroup viewGroup, int i16);

    public final androidx.recyclerview.widget.c2 getAdapter() {
        androidx.recyclerview.widget.c2 c2Var = this.adapter;
        if (c2Var != null) {
            return c2Var;
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }

    public final LinkedList<Data> getDataList() {
        return this.dataList;
    }

    public long getLoopDuration() {
        return 5000L;
    }

    public final Context getMContext() {
        Context context = this.mContext;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.o.o("mContext");
        throw null;
    }

    public final RecyclerHorizontalViewPager getPagerView() {
        RecyclerHorizontalViewPager recyclerHorizontalViewPager = this.pagerView;
        if (recyclerHorizontalViewPager != null) {
            return recyclerHorizontalViewPager;
        }
        kotlin.jvm.internal.o.o("pagerView");
        throw null;
    }

    public final View getRoot() {
        View view = this.root;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f111157n.removeMessages(1);
    }

    public final void setAdapter(androidx.recyclerview.widget.c2 c2Var) {
        kotlin.jvm.internal.o.g(c2Var, "<set-?>");
        this.adapter = c2Var;
    }

    public final void setBannerDataList(LinkedList<Data> taskInfo) {
        kotlin.jvm.internal.o.g(taskInfo, "taskInfo");
        this.dataList.clear();
        this.dataList.addAll(taskInfo);
        if (this.dataList.size() > 1) {
            LinkedList linkedList = this.dataList;
            linkedList.add(linkedList.size(), this.dataList.get(0));
        }
        getAdapter().notifyDataSetChanged();
    }

    public final void setDataList(LinkedList<Data> linkedList) {
        kotlin.jvm.internal.o.g(linkedList, "<set-?>");
        this.dataList = linkedList;
    }

    public final void setMContext(Context context) {
        kotlin.jvm.internal.o.g(context, "<set-?>");
        this.mContext = context;
    }

    public final void setPagerView(RecyclerHorizontalViewPager recyclerHorizontalViewPager) {
        kotlin.jvm.internal.o.g(recyclerHorizontalViewPager, "<set-?>");
        this.pagerView = recyclerHorizontalViewPager;
    }

    public final void setRoot(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.root = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLoopBannerView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.dataList = new LinkedList();
        this.f111156m = true;
        this.f111157n = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new am(this));
        c(context);
    }
}

package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u00049:\u0004\u0019B\u0019\b\u0016\u0012\u0006\u00101\u001a\u00020!\u0012\u0006\u00103\u001a\u000202\u00a2\u0006\u0004\b4\u00105B!\b\u0016\u0012\u0006\u00101\u001a\u00020!\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00107\u001a\u000206\u00a2\u0006\u0004\b4\u00108J\u0014\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R,\u0010 \u001a\f\u0012\b\u0012\u00060\u0019R\u00020\u00000\u00188\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u00100\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/\u00a8\u0006;"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveTaskBannerView;", "Landroid/widget/FrameLayout;", "Ls65/k3;", "", "Lcom/tencent/mm/plugin/finder/live/widget/jx;", "taskInfo", "Loh5/f0;", "setTaskInfoList", "Lcom/tencent/mm/view/RecyclerHorizontalViewPager;", "d", "Lcom/tencent/mm/view/RecyclerHorizontalViewPager;", "getPagerView", "()Lcom/tencent/mm/view/RecyclerHorizontalViewPager;", "setPagerView", "(Lcom/tencent/mm/view/RecyclerHorizontalViewPager;)V", "pagerView", "Landroid/view/View;", "e", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "setRoot", "(Landroid/view/View;)V", "root", "Landroidx/recyclerview/widget/c2;", "Lcom/tencent/mm/plugin/finder/live/widget/kx;", "f", "Landroidx/recyclerview/widget/c2;", "getAdapter", "()Landroidx/recyclerview/widget/c2;", "setAdapter", "(Landroidx/recyclerview/widget/c2;)V", "adapter", "Landroid/content/Context;", "h", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mContext", "", "i", "Ljava/lang/String;", "getGameAppId", "()Ljava/lang/String;", "setGameAppId", "(Ljava/lang/String;)V", "gameAppId", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/live/widget/hx", "com/tencent/mm/plugin/finder/live/widget/ix", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLiveTaskBannerView extends FrameLayout implements s65.k3 {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public RecyclerHorizontalViewPager pagerView;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public View root;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public androidx.recyclerview.widget.c2 adapter;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f111167g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public Context mContext;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public String gameAppId;

    /* renamed from: m, reason: collision with root package name */
    public final int f111170m;

    /* renamed from: n, reason: collision with root package name */
    public final long f111171n;

    /* renamed from: o, reason: collision with root package name */
    public final String f111172o;

    /* renamed from: p, reason: collision with root package name */
    public volatile boolean f111173p;

    /* renamed from: q, reason: collision with root package name */
    public volatile boolean f111174q;

    /* renamed from: r, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f111175r;

    /* renamed from: s, reason: collision with root package name */
    public volatile int f111176s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveTaskBannerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f111170m = 1;
        this.f111171n = 5000L;
        this.f111172o = "FinderLiveTaskBannerView";
        this.f111173p = true;
        this.f111174q = true;
        this.f111175r = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new mx(this));
        b(context);
    }

    @Override // s65.k3
    public void a(int i16, boolean z16, boolean z17) {
        LinkedList linkedList = this.f111167g;
        int size = linkedList != null ? linkedList.size() : 0;
        if (size > 0) {
            this.f111176s = i16 % size;
            com.tencent.mm.sdk.platformtools.m2.j(this.f111172o, "[pageChange] currentPosition:" + this.f111176s, null);
        }
        d();
    }

    public final void b(Context context) {
        setMContext(context);
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.b06, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        setRoot(viewInflate);
        View viewFindViewById = getRoot().findViewById(R.id.fn6);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        setPagerView((RecyclerHorizontalViewPager) viewFindViewById);
        getPagerView().setPageChangeListener(this);
        getPagerView().setHasFixedSize(false);
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(context);
        finderLinearLayoutManager.f124614x = 80.0f;
        finderLinearLayoutManager.f7557u = 3;
        finderLinearLayoutManager.setItemPrefetchEnabled(true);
        finderLinearLayoutManager.Q(0);
        getPagerView().setLayoutManager(finderLinearLayoutManager);
        setAdapter(new px(this, context));
        getPagerView().setAdapter(getAdapter());
        getPagerView().setOnTouchListener(new qx(this));
    }

    public final void c(jx jxVar) {
        if (jxVar == null) {
            return;
        }
        if (!(jxVar instanceof hx)) {
            com.tencent.mm.plugin.finder.assist.x2.f97169a.f(11, jxVar.Q(), this.gameAppId);
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Long lValueOf = Long.valueOf(nt0.kc.c());
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        g0Var.c(22748, 4, 1, lValueOf, np2.c.e(context), "", ((hx) jxVar).Q());
    }

    public final void d() {
        jx jxVar;
        if (getVisibility() == 0 && this.f111174q) {
            LinkedList linkedList = this.f111167g;
            if (linkedList != null && linkedList.size() == 0) {
                this.f111175r.removeMessages(this.f111170m);
                setVisibility(8);
                return;
            }
            LinkedList linkedList2 = this.f111167g;
            if (linkedList2 != null && linkedList2.size() == 1) {
                this.f111175r.removeMessages(this.f111170m);
                return;
            }
            this.f111175r.removeMessages(this.f111170m);
            int i16 = this.f111176s + 1;
            LinkedList linkedList3 = this.f111167g;
            if (i16 >= (linkedList3 != null ? linkedList3.size() : 0)) {
                i16 = 0;
            }
            Message messageObtainMessage = this.f111175r.obtainMessage(this.f111170m, i16, 0);
            kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
            LinkedList linkedList4 = this.f111167g;
            long jF = (linkedList4 == null || (jxVar = (jx) linkedList4.get(this.f111176s)) == null) ? 0L : jxVar.f();
            g0Var.f292780d = jF;
            if (jF == 0) {
                g0Var.f292780d = this.f111171n;
            }
            getPagerView().post(new rx(this, messageObtainMessage, g0Var));
        }
    }

    public final androidx.recyclerview.widget.c2 getAdapter() {
        androidx.recyclerview.widget.c2 c2Var = this.adapter;
        if (c2Var != null) {
            return c2Var;
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }

    public final String getGameAppId() {
        return this.gameAppId;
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
        this.f111175r.removeMessages(this.f111170m);
    }

    public final void setAdapter(androidx.recyclerview.widget.c2 c2Var) {
        kotlin.jvm.internal.o.g(c2Var, "<set-?>");
        this.adapter = c2Var;
    }

    public final void setGameAppId(String str) {
        this.gameAppId = str;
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

    public final void setTaskInfoList(List<? extends jx> taskInfo) {
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(taskInfo, "taskInfo");
        LinkedList linkedList2 = this.f111167g;
        if (linkedList2 != null) {
            linkedList2.clear();
        }
        LinkedList linkedList3 = new LinkedList();
        this.f111167g = linkedList3;
        linkedList3.addAll(taskInfo);
        LinkedList linkedList4 = this.f111167g;
        kotlin.jvm.internal.o.d(linkedList4);
        if (linkedList4.size() > 1 && (linkedList = this.f111167g) != null) {
            kotlin.jvm.internal.o.d(linkedList);
            int size = linkedList.size();
            LinkedList linkedList5 = this.f111167g;
            kotlin.jvm.internal.o.d(linkedList5);
            linkedList.add(size, linkedList5.get(0));
        }
        kotlin.jvm.internal.o.d(this.f111167g);
        if (!r5.isEmpty()) {
            LinkedList linkedList6 = this.f111167g;
            kotlin.jvm.internal.o.d(linkedList6);
            c((jx) linkedList6.get(0));
        }
        RecyclerHorizontalViewPager pagerView = getPagerView();
        LinkedList linkedList7 = this.f111167g;
        kotlin.jvm.internal.o.d(linkedList7);
        pagerView.setItemViewCacheSize(linkedList7.size());
        getAdapter().notifyDataSetChanged();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveTaskBannerView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f111170m = 1;
        this.f111171n = 5000L;
        this.f111172o = "FinderLiveTaskBannerView";
        this.f111173p = true;
        this.f111174q = true;
        this.f111175r = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new mx(this));
        b(context);
    }
}

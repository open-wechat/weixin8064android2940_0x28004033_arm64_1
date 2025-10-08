package com.tencent.mm.view.drawer;

import a4.a;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import di5.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s65.l1;
import w65.b;
import w65.c;
import w65.d;
import w65.e;
import w65.f;
import w65.g;
import w65.h;
import w65.k;
import w65.m;
import w65.n;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002[FB\u001d\b\u0016\u0012\b\u0010T\u001a\u0004\u0018\u00010S\u0012\b\u0010V\u001a\u0004\u0018\u00010U\u00a2\u0006\u0004\bW\u0010XB%\b\u0016\u0012\b\u0010T\u001a\u0004\u0018\u00010S\u0012\b\u0010V\u001a\u0004\u0018\u00010U\u0012\u0006\u0010Y\u001a\u00020\u0004\u00a2\u0006\u0004\bW\u0010ZJ\b\u0010\u0005\u001a\u00020\u0004H\u0014J\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016R$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010&\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R(\u0010/\u001a\b\u0012\u0004\u0012\u00020(0'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00103\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b0\u0010\u001d\u001a\u0004\b1\u0010\u001f\"\u0004\b2\u0010!R\"\u00107\u001a\u0002048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u0002048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b;\u00106\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R$\u0010E\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010M\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR*\u0010R\u001a\u0002042\u0006\u0010N\u001a\u0002048\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\bO\u00106\u001a\u0004\bP\u00108\"\u0004\bQ\u0010:\u00a8\u0006\\"}, d2 = {"Lcom/tencent/mm/view/drawer/RecyclerViewDrawerSquares;", "Landroid/widget/LinearLayout;", "Ls65/l1;", "Lcom/tencent/mm/ui/tools/w3;", "", "getDrawerLayoutId", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "", "translationY", "Loh5/f0;", "setTranslationY", "d", "Lcom/tencent/mm/ui/tools/w3;", "getKeyboardHeightObserver", "()Lcom/tencent/mm/ui/tools/w3;", "setKeyboardHeightObserver", "(Lcom/tencent/mm/ui/tools/w3;)V", "keyboardHeightObserver", "Lcom/tencent/mm/view/RefreshLoadMoreLayout;", "e", "Lcom/tencent/mm/view/RefreshLoadMoreLayout;", "getCenterLayout", "()Lcom/tencent/mm/view/RefreshLoadMoreLayout;", "setCenterLayout", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout;)V", "centerLayout", "Landroid/widget/FrameLayout;", "f", "Landroid/widget/FrameLayout;", "getDrawerFooterLayout", "()Landroid/widget/FrameLayout;", "setDrawerFooterLayout", "(Landroid/widget/FrameLayout;)V", "drawerFooterLayout", "g", "getDrawerHeaderLayout", "setDrawerHeaderLayout", "drawerHeaderLayout", "", "Landroid/view/View;", "h", "Ljava/util/List;", "getIgnoreInterceptViewList", "()Ljava/util/List;", "setIgnoreInterceptViewList", "(Ljava/util/List;)V", "ignoreInterceptViewList", "i", "getLoadingLayout", "setLoadingLayout", "loadingLayout", "", "m", "Z", "isClosing", "()Z", "setClosing", "(Z)V", "n", "isOpening", "setOpening", "Lcom/tencent/mm/ui/tools/z3;", "o", "Lcom/tencent/mm/ui/tools/z3;", "getKeyboardHeightProvider", "()Lcom/tencent/mm/ui/tools/z3;", "setKeyboardHeightProvider", "(Lcom/tencent/mm/ui/tools/z3;)V", "keyboardHeightProvider", "Lw65/d;", "p", "Lw65/d;", "getOnOpenDrawerListener", "()Lw65/d;", "setOnOpenDrawerListener", "(Lw65/d;)V", "onOpenDrawerListener", "value", "t", "getCanCloseDrawerWhenStop", "setCanCloseDrawerWhenStop", "canCloseDrawerWhenStop", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w65/c", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class RecyclerViewDrawerSquares extends LinearLayout implements l1, w3 {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f200195u = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public w3 keyboardHeightObserver;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public RefreshLoadMoreLayout centerLayout;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public FrameLayout drawerFooterLayout;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public FrameLayout drawerHeaderLayout;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public List ignoreInterceptViewList;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public FrameLayout loadingLayout;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public boolean isClosing;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public boolean isOpening;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public z3 keyboardHeightProvider;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public d onOpenDrawerListener;

    /* renamed from: q, reason: collision with root package name */
    public c f200206q;

    /* renamed from: r, reason: collision with root package name */
    public final l f200207r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f200208s;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public boolean canCloseDrawerWhenStop;

    public RecyclerViewDrawerSquares(Context context) {
        super(context);
        this.ignoreInterceptViewList = new ArrayList();
        Context context2 = getContext();
        o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        this.keyboardHeightProvider = new z3((Activity) context2);
        this.f200207r = new k(this);
        setOrientation(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(getDrawerLayoutId(), this);
        View viewFindViewById = viewInflate.findViewById(R.id.lr9);
        o.f(viewFindViewById, "findViewById(...)");
        this.centerLayout = (RefreshLoadMoreLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.kwe);
        o.f(viewFindViewById2, "findViewById(...)");
        this.drawerHeaderLayout = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.kwd);
        o.f(viewFindViewById3, "findViewById(...)");
        this.drawerFooterLayout = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.kwf);
        o.f(viewFindViewById4, "findViewById(...)");
        this.loadingLayout = (FrameLayout) viewFindViewById4;
        this.centerLayout.setOverCallback(this);
        setVisibility(8);
        z3 z3Var = this.keyboardHeightProvider;
        if (z3Var != null) {
            z3Var.f197543b = this;
        }
        setOnClickListener(b.f389457d);
    }

    @Override // s65.l1
    public boolean a(int i16, int i17, int i18, boolean z16, boolean z17) {
        if (this.isClosing || this.isOpening) {
            return true;
        }
        if (i18 == 1 && !z16) {
            return false;
        }
        if ((!z16 && (z16 || i17 >= 0)) || !this.canCloseDrawerWhenStop) {
            return false;
        }
        setTranslationY(a.a(getTranslationY() - i17, 0.0f, getHeight()));
        return true;
    }

    public final void b(boolean z16) {
        m2.j("DrawerSquares", "closeDrawer isClosing " + this.isClosing + ", isWithAnim " + z16, null);
        if (this.isClosing) {
            return;
        }
        Context context = getContext();
        MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
        if (mMFragmentActivity != null) {
            mMFragmentActivity.hideVKB();
        }
        this.isClosing = true;
        this.isOpening = false;
        d dVar = this.onOpenDrawerListener;
        if (dVar != null) {
            dVar.c(false, true, 0);
        }
        if (z16) {
            clearAnimation();
            animate().cancel();
            animate().setInterpolator(new DecelerateInterpolator(1.5f)).translationY(getHeight()).setDuration(300L).withEndAction(new e(this)).setUpdateListener(new f(this)).setStartDelay(this.f200208s ? 200L : 0L).start();
        } else {
            clearAnimation();
            animate().cancel();
            animate().alpha(0.0f).setDuration(300L).withEndAction(new g(this));
        }
    }

    @Override // s65.l1
    public void e(int i16) {
        if (getTranslationY() < getHeight() * 0.25f) {
            ((k) this.f200207r).invoke(new h(this));
        } else if (this.canCloseDrawerWhenStop) {
            b(true);
        }
    }

    @Override // s65.l1
    public boolean f(int i16, int i17, int i18, boolean z16, boolean z17) {
        return false;
    }

    public final boolean getCanCloseDrawerWhenStop() {
        return this.canCloseDrawerWhenStop;
    }

    public final RefreshLoadMoreLayout getCenterLayout() {
        return this.centerLayout;
    }

    public final FrameLayout getDrawerFooterLayout() {
        return this.drawerFooterLayout;
    }

    public final FrameLayout getDrawerHeaderLayout() {
        return this.drawerHeaderLayout;
    }

    public int getDrawerLayoutId() {
        return R.layout.cdh;
    }

    public final List<View> getIgnoreInterceptViewList() {
        return this.ignoreInterceptViewList;
    }

    public final w3 getKeyboardHeightObserver() {
        return this.keyboardHeightObserver;
    }

    public final z3 getKeyboardHeightProvider() {
        return this.keyboardHeightProvider;
    }

    public final FrameLayout getLoadingLayout() {
        return this.loadingLayout;
    }

    public final d getOnOpenDrawerListener() {
        return this.onOpenDrawerListener;
    }

    public final RecyclerView getRecyclerView() {
        return this.centerLayout.getRecyclerView();
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        this.f200208s = i16 > 0;
        w3 w3Var = this.keyboardHeightObserver;
        if (w3Var != null) {
            w3Var.n2(i16, z16);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        m2.j("DrawerSquares", "onAttachedToWindow: ", null);
        super.onAttachedToWindow();
        if (getContext() instanceof Activity) {
            Context context = getContext();
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).getWindow().setSoftInputMode(48);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        m2.j("DrawerSquares", "onDetachedFromWindow: ", null);
        super.onDetachedFromWindow();
        z3 z3Var = this.keyboardHeightProvider;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        c cVar;
        super.onLayout(z16, i16, i17, i18, i19);
        if (!z16 || (cVar = this.f200206q) == null) {
            return;
        }
        n nVar = (n) cVar;
        StringBuilder sb6 = new StringBuilder("[openDrawer] onLayoutChange height:");
        RecyclerViewDrawerSquares recyclerViewDrawerSquares = nVar.f389472a;
        sb6.append(recyclerViewDrawerSquares.getHeight());
        m2.j("DrawerSquares", sb6.toString(), null);
        recyclerViewDrawerSquares.f200206q = null;
        recyclerViewDrawerSquares.setTranslationY(recyclerViewDrawerSquares.getHeight());
        recyclerViewDrawerSquares.post(new m(recyclerViewDrawerSquares, nVar.f389473b));
    }

    public final void setCanCloseDrawerWhenStop(boolean z16) {
        this.canCloseDrawerWhenStop = z16;
        m2.j("DrawerSquares", "lxl set canCloseDrawerWhenStop " + z16 + ' ', null);
    }

    public final void setCenterLayout(RefreshLoadMoreLayout refreshLoadMoreLayout) {
        o.g(refreshLoadMoreLayout, "<set-?>");
        this.centerLayout = refreshLoadMoreLayout;
    }

    public final void setClosing(boolean z16) {
        this.isClosing = z16;
    }

    public final void setDrawerFooterLayout(FrameLayout frameLayout) {
        o.g(frameLayout, "<set-?>");
        this.drawerFooterLayout = frameLayout;
    }

    public final void setDrawerHeaderLayout(FrameLayout frameLayout) {
        o.g(frameLayout, "<set-?>");
        this.drawerHeaderLayout = frameLayout;
    }

    public final void setIgnoreInterceptViewList(List<View> list) {
        o.g(list, "<set-?>");
        this.ignoreInterceptViewList = list;
    }

    public final void setKeyboardHeightObserver(w3 w3Var) {
        this.keyboardHeightObserver = w3Var;
    }

    public final void setKeyboardHeightProvider(z3 z3Var) {
        this.keyboardHeightProvider = z3Var;
    }

    public final void setLoadingLayout(FrameLayout frameLayout) {
        o.g(frameLayout, "<set-?>");
        this.loadingLayout = frameLayout;
    }

    public final void setOnOpenDrawerListener(d dVar) {
        this.onOpenDrawerListener = dVar;
    }

    public final void setOpening(boolean z16) {
        this.isOpening = z16;
    }

    @Override // android.view.View
    public void setTranslationY(float f16) {
        super.setTranslationY(f16);
        d dVar = this.onOpenDrawerListener;
        if (dVar != null) {
            dVar.a((f16 * 1.0f) / getHeight());
        }
    }

    public RecyclerViewDrawerSquares(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ignoreInterceptViewList = new ArrayList();
        Context context2 = getContext();
        o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        this.keyboardHeightProvider = new z3((Activity) context2);
        this.f200207r = new k(this);
        setOrientation(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(getDrawerLayoutId(), this);
        View viewFindViewById = viewInflate.findViewById(R.id.lr9);
        o.f(viewFindViewById, "findViewById(...)");
        this.centerLayout = (RefreshLoadMoreLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.kwe);
        o.f(viewFindViewById2, "findViewById(...)");
        this.drawerHeaderLayout = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.kwd);
        o.f(viewFindViewById3, "findViewById(...)");
        this.drawerFooterLayout = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.kwf);
        o.f(viewFindViewById4, "findViewById(...)");
        this.loadingLayout = (FrameLayout) viewFindViewById4;
        this.centerLayout.setOverCallback(this);
        setVisibility(8);
        z3 z3Var = this.keyboardHeightProvider;
        if (z3Var != null) {
            z3Var.f197543b = this;
        }
        setOnClickListener(b.f389457d);
    }

    public RecyclerViewDrawerSquares(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.ignoreInterceptViewList = new ArrayList();
        Context context2 = getContext();
        o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        this.keyboardHeightProvider = new z3((Activity) context2);
        this.f200207r = new k(this);
        setOrientation(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(getDrawerLayoutId(), this);
        View viewFindViewById = viewInflate.findViewById(R.id.lr9);
        o.f(viewFindViewById, "findViewById(...)");
        this.centerLayout = (RefreshLoadMoreLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.kwe);
        o.f(viewFindViewById2, "findViewById(...)");
        this.drawerHeaderLayout = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.kwd);
        o.f(viewFindViewById3, "findViewById(...)");
        this.drawerFooterLayout = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.kwf);
        o.f(viewFindViewById4, "findViewById(...)");
        this.loadingLayout = (FrameLayout) viewFindViewById4;
        this.centerLayout.setOverCallback(this);
        setVisibility(8);
        z3 z3Var = this.keyboardHeightProvider;
        if (z3Var != null) {
            z3Var.f197543b = this;
        }
        setOnClickListener(b.f389457d);
    }
}

package ep2;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.plugin.finder.webview.ad.CenterScrollFrameLayout;
import com.tencent.mm.plugin.finder.webview.ad.ExpandableScrollFrameLayout;
import com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;

/* loaded from: classes6.dex */
public final class l extends FrameLayout implements m {
    public int A;
    public int B;
    public int C;
    public int D;
    public w65.d E;
    public n F;

    /* renamed from: d, reason: collision with root package name */
    public final p f222973d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f222974e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f222975f;

    /* renamed from: g, reason: collision with root package name */
    public ScrollFrameLayout f222976g;

    /* renamed from: h, reason: collision with root package name */
    public final int f222977h;

    /* renamed from: i, reason: collision with root package name */
    public final int f222978i;

    /* renamed from: m, reason: collision with root package name */
    public final int f222979m;

    /* renamed from: n, reason: collision with root package name */
    public final int f222980n;

    /* renamed from: o, reason: collision with root package name */
    public final int f222981o;

    /* renamed from: p, reason: collision with root package name */
    public DialogInterface.OnDismissListener f222982p;

    /* renamed from: q, reason: collision with root package name */
    public final int f222983q;

    /* renamed from: r, reason: collision with root package name */
    public int f222984r;

    /* renamed from: s, reason: collision with root package name */
    public int f222985s;

    /* renamed from: t, reason: collision with root package name */
    public float f222986t;

    /* renamed from: u, reason: collision with root package name */
    public int f222987u;

    /* renamed from: v, reason: collision with root package name */
    public int f222988v;

    /* renamed from: w, reason: collision with root package name */
    public int f222989w;

    /* renamed from: x, reason: collision with root package name */
    public int f222990x;

    /* renamed from: y, reason: collision with root package name */
    public int f222991y;

    /* renamed from: z, reason: collision with root package name */
    public int f222992z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, p scConfig) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(scConfig, "scConfig");
        this.f222973d = scConfig;
        this.f222974e = context;
        j8 j8Var = j8.f96799a;
        int iA = j8Var.a();
        this.f222977h = iA;
        int iC = j8Var.c();
        this.f222978i = iC;
        int iC2 = nk.c(context);
        this.f222979m = iC2;
        this.f222980n = nk.h(context);
        int dimension = (int) context.getResources().getDimension(R.dimen.f36539dj);
        this.f222981o = dimension;
        int i16 = scConfig.f222993a;
        this.f222983q = i16;
        this.f222986t = scConfig.f222994b;
        this.D = 80;
        View viewInflate = ad.b(context).inflate(R.layout.f44877ae2, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f222975f = viewGroup;
        viewGroup.setOnClickListener(new j(this));
        if (i16 == 1) {
            this.f222984r = iC;
            this.f222989w = iC;
            int i17 = (int) (iA * this.f222986t);
            this.f222987u = i17;
            this.f222985s = scConfig.f222995c ? iA - dimension : i17;
            m2.j("Finder.FinderScrollDialog", "screenH=" + iA + ", navH=" + iC2, null);
            int i18 = this.f222985s;
            this.f222988v = i18;
            int i19 = i18 - this.f222987u;
            this.f222992z = i19;
            this.B = i19;
            this.C = i19;
            this.D = 80;
        } else if (i16 == 2) {
            this.f222984r = j8Var.c();
            int dimension2 = (int) getContext().getResources().getDimension(R.dimen.f36506cn);
            this.f222990x = dimension2;
            this.f222991y = dimension2;
            this.f222989w = this.f222984r - (dimension2 + dimension2);
            int iA2 = j8Var.a() - nk.h(context);
            this.f222985s = iA2;
            int i26 = (int) (this.f222989w * 1.6666666666666667d);
            this.f222988v = i26;
            if (i26 > iA2) {
                this.f222988v = iA2 - ((int) getContext().getResources().getDimension(R.dimen.f36526d7));
            }
            int i27 = this.f222988v;
            int i28 = (this.f222985s - i27) - ((iA - i27) / 2);
            this.f222992z = i28;
            if (i28 < 0) {
                this.f222992z = 0;
            }
            this.B = (int) getContext().getResources().getDimension(R.dimen.f36466bo);
            this.D = 80;
        }
        if (i16 == 1) {
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.aeq, (ViewGroup) null);
            kotlin.jvm.internal.o.e(viewInflate2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.webview.ad.ExpandableScrollFrameLayout");
            setMContentView((ExpandableScrollFrameLayout) viewInflate2);
            getMContentView().setScrollDownLimit(this.B);
            getMContentView().setScrollUpLimit(this.C);
            ScrollFrameLayout mContentView = getMContentView();
            kotlin.jvm.internal.o.e(mContentView, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.webview.ad.ExpandableScrollFrameLayout");
            ((ExpandableScrollFrameLayout) mContentView).setPeekHeight(this.f222987u);
        } else if (i16 == 2) {
            View viewInflate3 = LayoutInflater.from(context).inflate(R.layout.f44878ae3, (ViewGroup) null);
            kotlin.jvm.internal.o.e(viewInflate3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.webview.ad.CenterScrollFrameLayout");
            setMContentView((CenterScrollFrameLayout) viewInflate3);
            getMContentView().setScrollDownLimit(this.B);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f222988v);
        layoutParams.leftMargin = this.f222990x;
        layoutParams.rightMargin = this.f222991y;
        layoutParams.topMargin = this.f222992z;
        layoutParams.bottomMargin = this.A;
        ViewGroup viewGroup2 = this.f222975f;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        viewGroup2.addView(getMContentView(), layoutParams);
        setCanceledOnTouchOutside(true);
    }

    private final void setCanceledOnTouchOutside(boolean z16) {
        if (z16) {
            setOnClickListener(new k(this));
        }
    }

    public void b() {
        m2.j("Finder.FinderScrollDialog", "animateDismiss", null);
        if (this.f222983q != 1) {
            m2.j("Finder.FinderScrollDialog", "tobe full_fill", null);
            return;
        }
        ScrollFrameLayout mContentView = getMContentView();
        kotlin.jvm.internal.o.e(mContentView, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.webview.ad.ExpandableScrollFrameLayout");
        ((ExpandableScrollFrameLayout) mContentView).m();
    }

    @Override // android.content.DialogInterface
    public void cancel() {
        ScrollFrameLayout mContentView = getMContentView();
        kotlin.jvm.internal.o.e(mContentView, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout");
        if (mContentView.isAnimating) {
            m2.s("Finder.FinderScrollDialog", "cancel return isAnimating.", null);
        }
    }

    @Override // ep2.m
    public Context context() {
        return this.f222974e;
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        Window window;
        m2.j("Finder.FinderScrollDialog", "dismiss", null);
        Context context = getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        KeyEvent.Callback decorView = (mMActivity == null || (window = mMActivity.getWindow()) == null) ? null : window.getDecorView();
        FrameLayout frameLayout = decorView instanceof FrameLayout ? (FrameLayout) decorView : null;
        if (frameLayout != null) {
            frameLayout.removeView(this);
        }
        DialogInterface.OnDismissListener onDismissListener = this.f222982p;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
    }

    public final int getBottomMargin() {
        return this.A;
    }

    public final n getCurScrollHeightListener() {
        return this.F;
    }

    public final int getDialogHeight() {
        return this.f222985s;
    }

    public final int getDialogTopMargin() {
        return this.f222981o;
    }

    public final int getDialogWidth() {
        return this.f222984r;
    }

    public final DialogInterface.OnDismissListener getDismissListener() {
        return this.f222982p;
    }

    public final int getGravity() {
        return this.D;
    }

    public final int getLeftMargin() {
        return this.f222990x;
    }

    public final w65.d getListener() {
        return this.E;
    }

    public final ScrollFrameLayout getMContentView() {
        ScrollFrameLayout scrollFrameLayout = this.f222976g;
        if (scrollFrameLayout != null) {
            return scrollFrameLayout;
        }
        kotlin.jvm.internal.o.o("mContentView");
        throw null;
    }

    public final int getNavigationBarHeight() {
        return this.f222979m;
    }

    public final int getPeekHeight() {
        return this.f222987u;
    }

    public final float getPeekRatio() {
        return this.f222986t;
    }

    public final int getRightMargin() {
        return this.f222991y;
    }

    public final p getScConfig() {
        return this.f222973d;
    }

    public final int getScreenHeight() {
        return this.f222977h;
    }

    public final int getScreenWidth() {
        return this.f222978i;
    }

    public final int getScrollContainerHeight() {
        return this.f222988v;
    }

    public final int getScrollContainerWidth() {
        return this.f222989w;
    }

    public final int getScrollDownLimit() {
        return this.B;
    }

    public final int getScrollUpLimit() {
        return this.C;
    }

    public final int getStatusBarHeight() {
        return this.f222980n;
    }

    public final int getStyle() {
        return this.f222983q;
    }

    public final int getTopMargin() {
        return this.f222992z;
    }

    public final Window getWindow() {
        Context context = getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            return mMActivity.getWindow();
        }
        return null;
    }

    @Override // ep2.m
    public ScrollFrameLayout i() {
        return getMContentView();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setBackgroundColor(getResources().getColor(R.color.a9e));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f222985s);
        layoutParams.gravity = 80;
        layoutParams.bottomMargin = nk.g(getContext());
        View view = this.f222975f;
        if (view != null) {
            addView(view, layoutParams);
        } else {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
    }

    public final void setBottomMargin(int i16) {
        this.A = i16;
    }

    public final void setCurScrollHeightListener(n nVar) {
        if (this.f222983q == 1) {
            ScrollFrameLayout mContentView = getMContentView();
            ExpandableScrollFrameLayout expandableScrollFrameLayout = mContentView instanceof ExpandableScrollFrameLayout ? (ExpandableScrollFrameLayout) mContentView : null;
            if (expandableScrollFrameLayout != null) {
                expandableScrollFrameLayout.setCurScrollHeightListener(nVar);
            }
        }
        this.F = nVar;
    }

    public final void setDialogHeight(int i16) {
        this.f222985s = i16;
    }

    public final void setDialogWidth(int i16) {
        this.f222984r = i16;
    }

    public final void setDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.f222982p = onDismissListener;
    }

    public final void setGravity(int i16) {
        this.D = i16;
    }

    public final void setLeftMargin(int i16) {
        this.f222990x = i16;
    }

    public final void setListener(w65.d dVar) {
        if (this.f222983q == 1) {
            ScrollFrameLayout mContentView = getMContentView();
            kotlin.jvm.internal.o.e(mContentView, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.webview.ad.ExpandableScrollFrameLayout");
            ((ExpandableScrollFrameLayout) mContentView).setDrawerListener(dVar);
        }
        this.E = dVar;
    }

    public final void setMContentView(ScrollFrameLayout scrollFrameLayout) {
        kotlin.jvm.internal.o.g(scrollFrameLayout, "<set-?>");
        this.f222976g = scrollFrameLayout;
    }

    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.f222982p = onDismissListener;
    }

    public final void setPeekHeight(int i16) {
        this.f222987u = i16;
    }

    public final void setPeekRatio(float f16) {
        this.f222986t = f16;
    }

    public final void setRightMargin(int i16) {
        this.f222991y = i16;
    }

    public final void setScrollContainerHeight(int i16) {
        this.f222988v = i16;
    }

    public final void setScrollContainerWidth(int i16) {
        this.f222989w = i16;
    }

    public final void setScrollDownLimit(int i16) {
        this.B = i16;
    }

    public final void setScrollUpLimit(int i16) {
        this.C = i16;
    }

    public final void setTopMargin(int i16) {
        this.f222992z = i16;
    }
}

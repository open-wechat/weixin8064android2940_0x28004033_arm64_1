package ep2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.plugin.finder.webview.ad.CenterScrollFrameLayout;
import com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.dialog.h2;

/* loaded from: classes6.dex */
public abstract class i extends h2 implements m {

    /* renamed from: d, reason: collision with root package name */
    public final Context f222957d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f222958e;

    /* renamed from: f, reason: collision with root package name */
    public ScrollFrameLayout f222959f;

    /* renamed from: g, reason: collision with root package name */
    public final int f222960g;

    /* renamed from: h, reason: collision with root package name */
    public final int f222961h;

    /* renamed from: i, reason: collision with root package name */
    public final int f222962i;

    /* renamed from: m, reason: collision with root package name */
    public final int f222963m;

    /* renamed from: n, reason: collision with root package name */
    public int f222964n;

    /* renamed from: o, reason: collision with root package name */
    public int f222965o;

    /* renamed from: p, reason: collision with root package name */
    public int f222966p;

    /* renamed from: q, reason: collision with root package name */
    public int f222967q;

    /* renamed from: r, reason: collision with root package name */
    public int f222968r;

    /* renamed from: s, reason: collision with root package name */
    public int f222969s;

    /* renamed from: t, reason: collision with root package name */
    public int f222970t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, int i16) {
        super(context, R.style.f49629e7);
        kotlin.jvm.internal.o.g(context, "context");
        this.f222957d = context;
        j8 j8Var = j8.f96799a;
        this.f222960g = j8Var.b(context);
        this.f222961h = j8Var.c();
        this.f222962i = nk.c(context);
        nk.h(context);
        this.f222963m = (int) context.getResources().getDimension(R.dimen.f36539dj);
        this.f222970t = 80;
        View viewInflate = ad.b(context).inflate(R.layout.f44877ae2, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f222958e = viewGroup;
        viewGroup.setOnClickListener(new h(this));
        g gVar = (g) this;
        gVar.f222964n = gVar.f222961h;
        int i17 = gVar.f222960g;
        int i18 = (i17 - gVar.f222962i) - gVar.f222963m;
        gVar.f222965o = i18;
        int i19 = (int) (i17 * 0.75d);
        gVar.f222966p = i19;
        gVar.f222967q = i19;
        gVar.f222968r = i18 - i19;
        gVar.f222969s = (int) (i18 * 0.3d);
        gVar.f222970t = 80;
        View viewInflate2 = LayoutInflater.from(gVar.getContext()).inflate(R.layout.b5x, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.webview.ad.CenterScrollFrameLayout");
        gVar.f222959f = (CenterScrollFrameLayout) viewInflate2;
        gVar.e().setScrollDownLimit(gVar.f222969s);
        gVar.e().setScrollUpLimit(0);
        ((CenterScrollFrameLayout) gVar.e()).setPeekHeight(gVar.f222966p);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f222967q);
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.topMargin = this.f222968r;
        layoutParams.bottomMargin = 0;
        ViewGroup viewGroup2 = this.f222958e;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        viewGroup2.addView(e(), layoutParams);
        setCanceledOnTouchOutside(true);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (e().isAnimating) {
            m2.s("Finder.FinderScrollDialog", "cancel return isAnimating.", null);
        } else {
            super.cancel();
        }
    }

    @Override // ep2.m
    public Context context() {
        return this.f222957d;
    }

    public abstract void d();

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    public final ScrollFrameLayout e() {
        ScrollFrameLayout scrollFrameLayout = this.f222959f;
        if (scrollFrameLayout != null) {
            return scrollFrameLayout;
        }
        kotlin.jvm.internal.o.o("mContentView");
        throw null;
    }

    @Override // ep2.m
    public ScrollFrameLayout i() {
        return e();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        d();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = this.f222958e;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        setContentView(viewGroup);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = this.f222964n;
            attributes.height = this.f222965o;
            attributes.gravity = this.f222970t;
            window.setAttributes(attributes);
            window.setWindowAnimations(0);
        }
    }
}

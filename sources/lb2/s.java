package lb2;

import ah0.v;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.a1;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.ok;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import v72.i0;

/* loaded from: classes3.dex */
public final class s extends a1 {

    /* renamed from: f, reason: collision with root package name */
    public final View f297377f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f297378g;

    /* renamed from: h, reason: collision with root package name */
    public final i0 f297379h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f297380i;

    /* renamed from: m, reason: collision with root package name */
    public final int f297381m;

    /* renamed from: n, reason: collision with root package name */
    public final int f297382n;

    /* renamed from: o, reason: collision with root package name */
    public long f297383o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f297384p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f297385q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f297386r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(View root, Context context, y owner) {
        super(owner);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(owner, "owner");
        this.f297377f = root;
        this.f297378g = context;
        View viewInflate = ad.b(context).inflate(R.layout.auu, (ViewGroup) null, false);
        int i16 = R.id.f41484g50;
        View viewA = q5.b.a(viewInflate, R.id.f41484g50);
        if (viewA != null) {
            i16 = R.id.f41485g51;
            FrameLayout frameLayout = (FrameLayout) q5.b.a(viewInflate, R.id.f41485g51);
            if (frameLayout != null) {
                i16 = R.id.f41486g52;
                FrameLayout frameLayout2 = (FrameLayout) q5.b.a(viewInflate, R.id.f41486g52);
                if (frameLayout2 != null) {
                    i16 = R.id.im7;
                    RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(viewInflate, R.id.im7);
                    if (relativeLayout != null) {
                        i16 = R.id.jm_;
                        ProgressBar progressBar = (ProgressBar) q5.b.a(viewInflate, R.id.jm_);
                        if (progressBar != null) {
                            i16 = R.id.k_d;
                            WeImageView weImageView = (WeImageView) q5.b.a(viewInflate, R.id.k_d);
                            if (weImageView != null) {
                                i16 = R.id.k_e;
                                View viewA2 = q5.b.a(viewInflate, R.id.k_e);
                                if (viewA2 != null) {
                                    i16 = R.id.nyf;
                                    RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(viewInflate, R.id.nyf);
                                    if (relativeLayout2 != null) {
                                        i16 = R.id.p5g;
                                        WeImageView weImageView2 = (WeImageView) q5.b.a(viewInflate, R.id.p5g);
                                        if (weImageView2 != null) {
                                            this.f297379h = new i0((ConstraintLayout) viewInflate, viewA, frameLayout, frameLayout2, relativeLayout, progressBar, weImageView, viewA2, relativeLayout2, weImageView2);
                                            this.f297380i = oh5.h.a(new r(this));
                                            this.f297384p = true;
                                            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                                            int i17 = layoutParams.height;
                                            this.f297382n = i17;
                                            int iE = ok.e(context) + i17;
                                            layoutParams.height = iE;
                                            this.f297381m = iE;
                                            frameLayout2.getLayoutParams().height = (i17 * 2) + ok.e(context);
                                            viewA.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#003B3B3B"), Color.parseColor("#80383838"), Color.parseColor("#CC3B3B3B"), Color.parseColor("#E63B3B3B"), Color.parseColor("#3B3B3B"), Color.parseColor("#3B3B3B"), Color.parseColor("#3B3B3B"), Color.parseColor("#3B3B3B")}));
                                            c();
                                            relativeLayout.setVisibility(0);
                                            relativeLayout2.setVisibility(8);
                                            weImageView.setVisibility(0);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    public final void b() {
        this.f297386r = false;
        n nVar = new n(this);
        if (System.currentTimeMillis() - this.f297383o > 300) {
            nVar.invoke();
        } else {
            v.T(300L, new l(nVar));
        }
    }

    public final void c() {
        this.f297384p = true;
        this.f297385q = false;
        i0 i0Var = this.f297379h;
        i0Var.f379759c.setTranslationY(this.f297381m);
        i0Var.f379760d.setTranslationY(this.f297382n + r2);
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean zB = kotlin.jvm.internal.o.b((Boolean) obj, Boolean.TRUE);
        i0 i0Var = this.f297379h;
        if (zB) {
            i0Var.f379761e.setVisibility(8);
            i0Var.f379764h.setVisibility(0);
            i0Var.f379762f.setVisibility(8);
        } else {
            i0Var.f379761e.setVisibility(0);
            i0Var.f379764h.setVisibility(8);
            i0Var.f379762f.setVisibility(0);
        }
    }
}

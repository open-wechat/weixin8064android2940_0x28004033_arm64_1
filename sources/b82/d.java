package b82;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import kotlin.jvm.internal.o;
import pp2.d7;
import y72.g;
import y72.j;
import y72.n;

/* loaded from: classes13.dex */
public abstract class d extends a implements a82.b {

    /* renamed from: p, reason: collision with root package name */
    public n f13034p;

    /* renamed from: q, reason: collision with root package name */
    public View f13035q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f13036r;

    /* renamed from: s, reason: collision with root package name */
    public FrameLayout f13037s;

    /* renamed from: t, reason: collision with root package name */
    public RoundedCornerFrameLayout f13038t;

    /* renamed from: u, reason: collision with root package name */
    public ViewGroup f13039u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(context);
        o.g(context, "context");
    }

    public g a() {
        return (g) z();
    }

    @Override // up2.b
    public void b(di5.a onAnimationEndCallback) {
        o.g(onAnimationEndCallback, "onAnimationEndCallback");
        u(onAnimationEndCallback);
    }

    @Override // up2.b
    public void g() {
        AnimatorSet animatorSet = this.f13029o;
        if (animatorSet != null) {
            animatorSet.pause();
        }
        p();
    }

    @Override // a82.b
    public void h(n switchLiveParams) {
        o.g(switchLiveParams, "switchLiveParams");
        this.f13034p = switchLiveParams;
        this.f13035q = switchLiveParams.f432757d;
        l();
    }

    @Override // a82.b
    public boolean i() {
        return this.f13036r;
    }

    @Override // b82.a
    public void k() {
        View view = this.f13035q;
        View rootView = view != null ? view.getRootView() : null;
        this.f13039u = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f13023f, this.f13024g);
        ViewGroup viewGroup = this.f13039u;
        if (viewGroup != null) {
            viewGroup.addView(this.f13037s, layoutParams);
        }
        this.f13036r = false;
    }

    @Override // b82.a
    public Rect n() {
        return g82.a.c(g82.a.f236748a, z(), null, 2, null);
    }

    @Override // b82.a
    public View o() {
        Context context = this.f13021d;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f13037s = frameLayout;
        frameLayout.setTag("fluent_view_tag");
        FrameLayout frameLayout2 = this.f13037s;
        if (frameLayout2 != null) {
            ((d7) n0.c(d7.class)).getClass();
            frameLayout2.setTag(R.id.fo8, Long.valueOf(z().f432755b));
        }
        FrameLayout frameLayout3 = this.f13037s;
        if (frameLayout3 != null) {
            frameLayout3.setBackground(context.getResources().getDrawable(w()));
        }
        FrameLayout frameLayout4 = this.f13037s;
        if (frameLayout4 != null) {
            frameLayout4.setOnTouchListener(new c(this));
        }
        this.f13038t = new RoundedCornerFrameLayout(context);
        v();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(q().width(), q().height());
        layoutParams.leftMargin = q().left;
        layoutParams.topMargin = q().top;
        FrameLayout frameLayout5 = this.f13037s;
        if (frameLayout5 != null) {
            frameLayout5.addView(this.f13038t, layoutParams);
        }
        RoundedCornerFrameLayout roundedCornerFrameLayout = this.f13038t;
        o.d(roundedCornerFrameLayout);
        return roundedCornerFrameLayout;
    }

    public abstract void v();

    public int w() {
        return g12.g.f235098a.b() ? R.color.UN_BW_0_Alpha_0_3 : R.color.BW_100_Alpha_0_3;
    }

    public final n z() {
        n nVar = this.f13034p;
        if (nVar != null) {
            return nVar;
        }
        o.o("transitionParams");
        throw null;
    }

    public j b() {
        return (j) z();
    }
}

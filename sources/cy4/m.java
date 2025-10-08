package cy4;

import android.animation.Animator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class m extends FrameLayout {
    public Animator A;

    /* renamed from: d, reason: collision with root package name */
    public final float f206874d;

    /* renamed from: e, reason: collision with root package name */
    public final float f206875e;

    /* renamed from: f, reason: collision with root package name */
    public final y f206876f;

    /* renamed from: g, reason: collision with root package name */
    public int f206877g;

    /* renamed from: h, reason: collision with root package name */
    public final int f206878h;

    /* renamed from: i, reason: collision with root package name */
    public int f206879i;

    /* renamed from: m, reason: collision with root package name */
    public int f206880m;

    /* renamed from: n, reason: collision with root package name */
    public final di5.l f206881n;

    /* renamed from: o, reason: collision with root package name */
    public final di5.l f206882o;

    /* renamed from: p, reason: collision with root package name */
    public final n f206883p;

    /* renamed from: q, reason: collision with root package name */
    public final androidx.customview.widget.l f206884q;

    /* renamed from: r, reason: collision with root package name */
    public View f206885r;

    /* renamed from: s, reason: collision with root package name */
    public View f206886s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f206887t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f206888u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f206889v;

    /* renamed from: w, reason: collision with root package name */
    public final AccelerateInterpolator f206890w;

    /* renamed from: x, reason: collision with root package name */
    public final AccelerateInterpolator f206891x;

    /* renamed from: y, reason: collision with root package name */
    public final di5.l f206892y;

    /* renamed from: z, reason: collision with root package name */
    public final di5.l f206893z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(y uic, int i16, float f16, float f17, di5.l enableDragProbe, di5.l isBoucingProbe, n nVar) {
        super(uic.getActivity());
        kotlin.jvm.internal.o.g(uic, "uic");
        kotlin.jvm.internal.o.g(enableDragProbe, "enableDragProbe");
        kotlin.jvm.internal.o.g(isBoucingProbe, "isBoucingProbe");
        this.f206874d = f16;
        this.f206875e = f17;
        this.f206876f = uic;
        this.f206877g = i16;
        this.f206878h = i16 - is4.a.h(getContext(), R.dimen.f36539dj);
        int i17 = (int) (this.f206877g * f16);
        this.f206879i = i17;
        this.f206880m = (int) (i17 * f17);
        this.f206881n = enableDragProbe;
        this.f206882o = isBoucingProbe;
        this.f206883p = nVar;
        this.f206884q = new androidx.customview.widget.l(getContext(), this, new e(this));
        this.f206888u = uic.m4();
        this.f206890w = new AccelerateInterpolator(0.8f);
        this.f206891x = new AccelerateInterpolator(0.2f);
        new DecelerateInterpolator(0.8f);
        new DecelerateInterpolator(0.2f);
        this.f206892y = new k(this);
        this.f206893z = new l(this);
    }

    public final void a() {
        if (this.f206888u) {
            View view = this.f206886s;
            if (view == null) {
                kotlin.jvm.internal.o.o("mActionBarContainer");
                throw null;
            }
            view.setClipToOutline(false);
            view.setOutlineProvider(null);
            return;
        }
        yi1.e eVar = yi1.e.f437041a;
        View view2 = this.f206886s;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("mActionBarContainer");
            throw null;
        }
        oh5.g gVar = y.E;
        eVar.g(view2, ((Number) ((oh5.n) y.E).getValue()).floatValue(), true, false);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f206884q.h(true)) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (!((Boolean) this.f206881n.invoke(event)).booleanValue() || ((Boolean) this.f206882o.invoke(event)).booleanValue() || this.f206889v) {
            return false;
        }
        return this.f206884q.t(event);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        this.f206884q.m(event);
        return true;
    }
}

package ji4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import g4.u1;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class j0 extends di4.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final View f280279d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f280280e;

    /* renamed from: f, reason: collision with root package name */
    public final int f280281f;

    /* renamed from: g, reason: collision with root package name */
    public int f280282g;

    /* renamed from: h, reason: collision with root package name */
    public final int f280283h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f280284i;

    /* renamed from: m, reason: collision with root package name */
    public di5.l f280285m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f280286n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(View v16) {
        super(v16);
        kotlin.jvm.internal.o.g(v16, "v");
        this.f280279d = v16;
        this.f280280e = oh5.h.a(new b0(this));
        this.f280281f = ah0.v.R(16);
        this.f280282g = ah0.v.R(16);
        this.f280283h = ah0.v.R(8);
        this.f280284i = oh5.h.a(new i0(this));
        this.f280286n = oh5.h.a(g0.f280270d);
    }

    public static final ji5.k h(j0 j0Var) {
        int i16;
        Iterator it = j0Var.i().iterator();
        int i17 = 0;
        while (true) {
            i16 = -1;
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            if (((View) it.next()).getRight() - j0Var.l().getScrollX() <= j0Var.l().getWidth()) {
                break;
            }
            i17++;
        }
        Iterator it5 = j0Var.i().iterator();
        int i18 = 0;
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            if (((View) it5.next()).getRight() - j0Var.l().getScrollX() > j0Var.l().getWidth()) {
                i16 = i18;
                break;
            }
            i18++;
        }
        return ji5.p.l(i17, i16);
    }

    public final List i() {
        LinearLayout linearLayoutJ = j();
        kotlin.jvm.internal.o.f(linearLayoutJ, "<get-lineContainer>(...)");
        return vk5.d0.v(new u1(linearLayoutJ));
    }

    public final LinearLayout j() {
        return (LinearLayout) ((oh5.n) this.f280280e).getValue();
    }

    public final float k() {
        return ((Number) ((oh5.n) this.f280286n).getValue()).floatValue();
    }

    public final HorizontalScrollView l() {
        return (HorizontalScrollView) ((oh5.n) this.f280284i).getValue();
    }

    public final void n(boolean z16) {
        List listI = i();
        int i16 = 0;
        for (Object obj : listI) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            View view = (View) obj;
            if (z16) {
                view.setPadding(i16 == 0 ? 0 : ah0.v.R(3), 0, i16 == listI.size() + (-1) ? 0 : ah0.v.R(3), 0);
            } else if (i16 != listI.size() - 1) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.rightMargin = this.f280282g + this.f280283h;
                }
            }
            i16 = i17;
        }
        j().requestLayout();
        j().post(new h0(this));
    }
}

package wx4;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.chatting.gallery.n0;

/* loaded from: classes3.dex */
public final class s extends wh1.a {

    /* renamed from: m, reason: collision with root package name */
    public final n0 f418067m;

    /* renamed from: n, reason: collision with root package name */
    public final MMViewPager f418068n;

    /* renamed from: o, reason: collision with root package name */
    public final View f418069o;

    /* renamed from: p, reason: collision with root package name */
    public final View f418070p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Activity activity, n0 n0Var, MMViewPager mMViewPager, View view, View view2) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f418067m = n0Var;
        this.f418068n = mMViewPager;
        this.f418069o = view;
        this.f418070p = view2;
    }

    @Override // wh1.t, wh1.w
    public int o() {
        View viewZ = z();
        return viewZ != null ? viewZ.getHeight() : super.o();
    }

    @Override // wh1.t, wh1.w
    public View s() {
        return this.f418069o;
    }

    @Override // wh1.t, wh1.w
    public boolean t() {
        return false;
    }

    @Override // wh1.t, wh1.w
    public View u() {
        return z();
    }

    @Override // wh1.t, wh1.w
    public int v() {
        View viewZ = z();
        return viewZ != null ? viewZ.getWidth() : super.v();
    }

    public final View z() {
        MMViewPager mMViewPager = this.f418068n;
        if (mMViewPager != null) {
            return mMViewPager;
        }
        n0 n0Var = this.f418067m;
        View viewC = null;
        if (n0Var == null || mMViewPager == null) {
            m2.s("MicroMsg.ImageFloatBallPageAdapter", "%d get current view but adapter or gallery is null", Integer.valueOf(hashCode()));
        } else if (n0Var.w() != null) {
            if (n0Var.w().L2() || n0Var.w().r2()) {
                viewC = n0Var.c(mMViewPager.getCurrentItem(), true);
                if (viewC == null) {
                    viewC = n0Var.f(mMViewPager.getCurrentItem(), true);
                }
            } else if (n0Var.w().isVideo() || n0Var.w().X2() || n0Var.w().P2()) {
                viewC = n0Var.D(mMViewPager.getCurrentItem());
            }
        }
        return viewC;
    }
}

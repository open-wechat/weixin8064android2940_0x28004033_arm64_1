package q03;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import bv4.n0;
import com.tencent.mm.ext.ui.SwipeBackActivity;
import com.tencent.mm.ext.ui.SwipeBackLayout;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.ui.base.MultiTaskViewPager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import y45.v2;

/* loaded from: classes6.dex */
public final class r extends s83.i {

    /* renamed from: q */
    public Activity f332075q;

    public r(Activity activity) {
        super(activity);
        this.f332075q = activity;
    }

    @Override // s83.i, s83.c
    public boolean g() {
        return true;
    }

    @Override // s83.i, s83.c
    public Activity getActivity() {
        return this.f332075q;
    }

    @Override // s83.i, s83.c
    public Bitmap getBitmap() {
        View maskView = getMaskView();
        if (maskView != null) {
            return w.b(w.f332088a, maskView, Integer.valueOf(maskView.getWidth()), Integer.valueOf(maskView.getHeight()), null, 8, null);
        }
        return null;
    }

    @Override // s83.i, s83.c
    public View getContentView() {
        Activity activity = this.f332075q;
        SwipeBackActivity swipeBackActivity = activity instanceof SwipeBackActivity ? (SwipeBackActivity) activity : null;
        if (swipeBackActivity != null) {
            return swipeBackActivity.f61854e;
        }
        return null;
    }

    @Override // s83.i, s83.c
    public View getMaskView() {
        Window window;
        Activity activity = this.f332075q;
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.getDecorView();
    }

    @Override // s83.i, s83.c
    public void h(s83.a aVar) {
        SwipeBackLayout swipeBackLayout;
        f0 f0Var;
        super.h(aVar);
        s83.d dVar = this.f353837f;
        q qVar = null;
        if (dVar != null) {
            Boolean boolValueOf = Boolean.valueOf(((j93.i) dVar).f278685b != null);
            if (boolValueOf != null) {
                boolValueOf.booleanValue();
                s83.d dVar2 = this.f353837f;
                if (dVar2 != null) {
                    v2 v2Var = this.f353838g;
                    MultiTaskViewPager multiTaskViewPager = ((j93.i) dVar2).f278685b;
                    if (multiTaskViewPager != null) {
                        multiTaskViewPager.setSwipeBackListener(v2Var);
                    }
                    f0Var = f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var != null) {
                    return;
                }
            }
        }
        Activity activity = this.f332075q;
        SwipeBackActivity swipeBackActivity = activity instanceof SwipeBackActivity ? (SwipeBackActivity) activity : null;
        if (swipeBackActivity == null || (swipeBackLayout = swipeBackActivity.f61854e) == null) {
            return;
        }
        if (this.f353838g == null) {
            m2.s("MicroMsg.MultiTaskPageAdapter", "swipeBackListener is null", null);
        } else {
            qVar = new q(this);
        }
        swipeBackLayout.setSwipeBackListener(qVar);
    }

    @Override // s83.i, s83.c
    public void i(boolean z16) {
        SwipeBackLayout swipeBackLayout;
        Activity activity = this.f332075q;
        q qVar = null;
        SwipeBackActivity swipeBackActivity = activity instanceof SwipeBackActivity ? (SwipeBackActivity) activity : null;
        if (swipeBackActivity == null || (swipeBackLayout = swipeBackActivity.f61854e) == null) {
            return;
        }
        swipeBackLayout.setEnableGesture(z16);
        if (z16) {
            if (this.f353838g == null) {
                m2.s("MicroMsg.MultiTaskPageAdapter", "swipeBackListener is null", null);
            } else {
                qVar = new q(this);
            }
        }
        swipeBackLayout.setSwipeBackListener(qVar);
    }

    @Override // s83.i, s83.c
    public void j(b93.e eVar) {
        if (this.f353837f == null) {
            l0 l0Var = (l0) n0.c(l0.class);
            Activity activity = this.f332075q;
            ((p1) l0Var).getClass();
            this.f353837f = new j93.i(activity);
        }
        s83.d dVar = this.f353837f;
        if (dVar != null) {
            ((j93.i) dVar).a(this, eVar);
        }
    }

    @Override // s83.i, s83.c
    public void k(boolean z16, b93.e helper) {
        kotlin.jvm.internal.o.g(helper, "helper");
        super.k(z16, helper);
        Activity activity = this.f332075q;
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // s83.i, s83.c
    public void l() {
        SwipeBackLayout swipeBackLayout;
        Resources resources;
        DisplayMetrics displayMetrics;
        Activity activity = this.f332075q;
        SwipeBackActivity swipeBackActivity = activity instanceof SwipeBackActivity ? (SwipeBackActivity) activity : null;
        if (swipeBackActivity == null || (swipeBackLayout = swipeBackActivity.f61854e) == null) {
            return;
        }
        float f16 = (activity == null || (resources = activity.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 0.0f : displayMetrics.density;
        float f17 = 20 * f16;
        float fB = (is4.a.B(a3.f181960a) / 5) - f17;
        float f18 = (100 * f16) + 0.5f;
        if (fB > 0.0f) {
            f17 = fB;
        }
        swipeBackLayout.setEdgeSizeAndInitEdgeTouched((int) Math.min(f18, f17));
    }

    @Override // s83.i
    public void r(Activity activity) {
        this.f332075q = activity;
    }
}

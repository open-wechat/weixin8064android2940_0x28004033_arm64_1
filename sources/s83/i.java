package s83;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.ui.base.MultiTaskViewPager;
import com.tencent.mm.repairer.config.multitask.RepairerConfigSwipeToMultiTask;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.base.CustomViewPager;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.o;
import q03.r;
import y45.e2;
import y45.v2;

/* loaded from: classes6.dex */
public class i implements c, e2 {

    /* renamed from: d */
    public Activity f353835d;

    /* renamed from: e */
    public CustomViewPager f353836e;

    /* renamed from: f */
    public d f353837f;

    /* renamed from: g */
    public v2 f353838g;

    /* renamed from: h */
    public a f353839h;

    /* renamed from: i */
    public Rect f353840i;

    /* renamed from: m */
    public Bitmap f353841m;

    /* renamed from: n */
    public int f353842n = -1;

    /* renamed from: o */
    public int f353843o;

    /* renamed from: p */
    public boolean f353844p;

    static {
        new e(null);
    }

    public i(Activity activity) {
        r(activity);
        o();
    }

    @Override // s83.c
    public ViewGroup a() {
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        View decorView = activity.getWindow().getDecorView();
        o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) decorView;
    }

    @Override // s83.c
    public int b() {
        return -1;
    }

    @Override // s83.c
    public boolean c() {
        return true;
    }

    @Override // y45.e2
    public void d(int i16, int i17, int i18, int i19, View view) {
    }

    @Override // y45.e2
    public void e(int i16, int i17, boolean z16, boolean z17, View view) {
    }

    @Override // s83.c
    public void f(b bVar) {
        m2.j("MicroMsg.MultiTaskPageAdapter", "convertToTranslucent", null);
        tw4.f.c(getActivity(), new g(new AtomicInteger(0), this, bVar));
        m2.j("MicroMsg.MultiTaskPageAdapter", "multiTask page convertActivityToTranslucent", null);
    }

    @Override // s83.c
    public boolean g() {
        ((p1) ((l0) n0.c(l0.class))).getClass();
        ((i1) n0.c(i1.class)).getClass();
        if ((qy1.d.g().c(new RepairerConfigSwipeToMultiTask()) == 1) && (getActivity() instanceof MMActivity)) {
            Activity activity = getActivity();
            o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            if (((MMActivity) activity).getSwipeBackLayout() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // s83.c
    public Activity getActivity() {
        return this.f353835d;
    }

    @Override // s83.c
    public Bitmap getBitmap() {
        if (s93.a.f354095a.a(this.f353842n)) {
            return null;
        }
        try {
            boolean z16 = getActivity() instanceof MMActivity;
            if (getMaskView() != null) {
                return r35.g.d(getMaskView(), (int) (r0.getWidth() / 1.0f), (int) (r0.getHeight() / 1.0f), true, Bitmap.Config.ARGB_8888);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.MultiTaskPageAdapter", "get bitmap failed", th6);
        }
        return null;
    }

    @Override // s83.c
    public View getContentView() {
        if (getActivity() instanceof MMActivity) {
            Activity activity = getActivity();
            o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            if (((MMActivity) activity).getSwipeBackLayout() != null) {
                Activity activity2 = getActivity();
                o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                return ((MMActivity) activity2).getSwipeBackLayout();
            }
        }
        if (getActivity() instanceof MMFragmentActivity) {
            Activity activity3 = getActivity();
            o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            if (((MMFragmentActivity) activity3).getSwipeBackLayout() != null) {
                Activity activity4 = getActivity();
                o.e(activity4, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
                return ((MMFragmentActivity) activity4).getSwipeBackLayout();
            }
        }
        return null;
    }

    @Override // s83.c
    public Intent getIntent() {
        Activity activity = getActivity();
        if (activity != null) {
            return activity.getIntent();
        }
        return null;
    }

    @Override // s83.c
    public View getMaskView() {
        CustomViewPager customViewPager;
        Window window;
        Window window2;
        View decorView = null;
        if (getActivity() instanceof MMActivity) {
            Activity activity = getActivity();
            if (activity == null || (window2 = activity.getWindow()) == null) {
                return null;
            }
            return window2.getDecorView();
        }
        if (!(getActivity() instanceof MMFragmentActivity) || (customViewPager = this.f353836e) == null) {
            return null;
        }
        if (customViewPager != null) {
            return customViewPager;
        }
        Activity activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null) {
            decorView = window.getDecorView();
        }
        return decorView;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0044  */
    @Override // s83.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(s83.a r3) {
        /*
            r2 = this;
            r2.f353839h = r3
            android.app.Activity r3 = r2.getActivity()
            boolean r3 = r3 instanceof com.tencent.mm.ui.MMActivity
            if (r3 == 0) goto L5a
            android.app.Activity r3 = r2.getActivity()
            java.lang.String r0 = "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity"
            kotlin.jvm.internal.o.e(r3, r0)
            com.tencent.mm.ui.MMActivity r3 = (com.tencent.mm.ui.MMActivity) r3
            com.tencent.mm.ui.widget.SwipeBackLayout r3 = r3.getSwipeBackLayout()
            if (r3 == 0) goto L5a
            s83.d r3 = r2.f353837f
            if (r3 == 0) goto L44
            j93.i r3 = (j93.i) r3
            com.tencent.mm.plugin.multitask.ui.base.MultiTaskViewPager r3 = r3.f278685b
            if (r3 == 0) goto L28
            r3 = 1
            goto L29
        L28:
            r3 = 0
        L29:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            if (r3 == 0) goto L44
            r3.booleanValue()
            s83.d r3 = r2.f353837f
            if (r3 == 0) goto L44
            y45.v2 r1 = r2.f353838g
            j93.i r3 = (j93.i) r3
            com.tencent.mm.plugin.multitask.ui.base.MultiTaskViewPager r3 = r3.f278685b
            if (r3 == 0) goto L41
            r3.setSwipeBackListener(r1)
        L41:
            oh5.f0 r3 = oh5.f0.f319900a
            goto L45
        L44:
            r3 = 0
        L45:
            if (r3 != 0) goto L6b
            android.app.Activity r3 = r2.getActivity()
            kotlin.jvm.internal.o.e(r3, r0)
            com.tencent.mm.ui.MMActivity r3 = (com.tencent.mm.ui.MMActivity) r3
            com.tencent.mm.ui.widget.SwipeBackLayout r3 = r3.getSwipeBackLayout()
            y45.v2 r0 = r2.f353838g
            r3.setSwipeBackListener(r0)
            goto L6b
        L5a:
            android.app.Activity r3 = r2.getActivity()
            boolean r3 = r3 instanceof com.tencent.mm.ui.MMFragmentActivity
            if (r3 == 0) goto L6b
            com.tencent.mm.ui.base.CustomViewPager r3 = r2.f353836e
            if (r3 == 0) goto L6b
            y45.v2 r0 = r2.f353838g
            r3.setSwipeBackListener(r0)
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s83.i.h(s83.a):void");
    }

    @Override // s83.c
    public void i(boolean z16) {
        CustomViewPager customViewPager;
        CustomViewPager customViewPager2;
        if (z16) {
            if (getActivity() instanceof MMActivity) {
                Activity activity = getActivity();
                o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                if (((MMActivity) activity).getSwipeBackLayout() != null) {
                    Activity activity2 = getActivity();
                    o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                    ((MMActivity) activity2).getSwipeBackLayout().setSwipeBackListener(this.f353838g);
                    return;
                }
            }
            if (!(getActivity() instanceof MMFragmentActivity) || (customViewPager2 = this.f353836e) == null || customViewPager2 == null) {
                return;
            }
            customViewPager2.setSwipeBackListener(this.f353838g);
            return;
        }
        if (getActivity() instanceof MMActivity) {
            Activity activity3 = getActivity();
            o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            if (((MMActivity) activity3).getSwipeBackLayout() != null) {
                Activity activity4 = getActivity();
                o.e(activity4, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((MMActivity) activity4).getSwipeBackLayout().setSwipeBackListener(null);
                return;
            }
        }
        if (!(getActivity() instanceof MMFragmentActivity) || (customViewPager = this.f353836e) == null || customViewPager == null) {
            return;
        }
        customViewPager.setSwipeBackListener(null);
    }

    @Override // s83.c
    public void j(b93.e eVar) {
        if (getActivity() instanceof MMFragmentActivity) {
            if (this.f353837f == null) {
                l0 l0Var = (l0) n0.c(l0.class);
                Activity activity = getActivity();
                ((p1) l0Var).getClass();
                this.f353837f = new j93.i(activity);
            }
            d dVar = this.f353837f;
            if (dVar != null) {
                ((j93.i) dVar).a(this, eVar);
            }
        }
    }

    @Override // s83.c
    public void k(boolean z16, b93.e helper) {
        MultiTaskInfo multiTaskInfo;
        o.g(helper, "helper");
        m2.j("MicroMsg.MultiTaskPageAdapter", "finish, withAnimation:%s", Boolean.valueOf(z16));
        if (helper.a() && (multiTaskInfo = ((b93.b) helper).f13397a) != null) {
            m mVarC = n0.c(l0.class);
            o.f(mVarC, "getService(...)");
            String field_id = multiTaskInfo.field_id;
            o.f(field_id, "field_id");
            l0.ec((l0) mVarC, 0, field_id, multiTaskInfo.field_type, null, 8, null);
        }
        if (getActivity() instanceof MMActivity) {
            Intent intent = getIntent();
            if (intent != null) {
                if (z16) {
                    intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.d6);
                    intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.p);
                } else {
                    intent.putExtra("MMActivity.OverrideExitAnimation", 0);
                    intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, 0);
                }
            }
            Activity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Override // s83.c
    public void l() {
        SwipeBackLayout swipeBackLayout;
        if (this.f353844p) {
            Activity activity = getActivity();
            MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
            if (mMActivity == null || (swipeBackLayout = mMActivity.getSwipeBackLayout()) == null) {
                return;
            }
            swipeBackLayout.setEdgeSizeAndInitEdgeTouched(this.f353843o);
        }
    }

    @Override // y45.e2
    public boolean m(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16) {
        if (!q()) {
            return false;
        }
        if (((i18 != 0 || i16 >= 0) && (Math.abs(i18 - i26) >= 160 || i16 >= 0)) || i17 != 0) {
            return false;
        }
        l();
        return false;
    }

    public boolean n(int i16, ViewGroup parent, float f16, float f17) {
        o.g(parent, "parent");
        return false;
    }

    public final void o() {
        Resources resources;
        DisplayMetrics displayMetrics;
        this.f353838g = new h(this);
        Activity activity = getActivity();
        float f16 = (activity == null || (resources = activity.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 0.0f : displayMetrics.density;
        float f17 = 20 * f16;
        float fB = (is4.a.B(a3.f181960a) / 5) - f17;
        float f18 = (100 * f16) + 0.5f;
        if (fB > 0.0f) {
            f17 = fB;
        }
        this.f353843o = (int) Math.min(f18, f17);
        if (p()) {
            l();
        }
    }

    public boolean p() {
        return this instanceof r;
    }

    public boolean q() {
        return this instanceof r;
    }

    public void r(Activity activity) {
        this.f353835d = activity;
    }

    public void s(Rect rect, Bitmap bitmap) {
        this.f353840i = rect;
        this.f353841m = bitmap;
        m2.j("MicroMsg.MultiTaskPageAdapter", "setItemInfo", null);
    }

    public void t(boolean z16) {
        d dVar = this.f353837f;
        if (dVar != null) {
            MultiTaskViewPager multiTaskViewPager = ((j93.i) dVar).f278685b;
            if (multiTaskViewPager != null) {
                multiTaskViewPager.setCanSlide(z16);
            }
            m2.j("MicroMsg.MultiTaskWrapper", "canSlide:%b", Boolean.valueOf(z16));
        }
    }

    public i(Activity activity, CustomViewPager customViewPager) {
        r(activity);
        this.f353836e = customViewPager;
        o();
    }
}

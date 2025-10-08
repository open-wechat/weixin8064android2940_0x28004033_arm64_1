package wh1;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.multitask.RepairerConfigExpandSwipeSize;
import com.tencent.mm.repairer.config.multitask.RepairerConfigGlobalExpandEdgeSize;
import com.tencent.mm.repairer.config.multitask.RepairerConfigSwipeToMultiTask;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import l52.a0;
import vt.p0;
import wt.k0;
import y45.v2;

/* loaded from: classes6.dex */
public class t implements w {

    /* renamed from: d */
    public WeakReference f392057d;

    /* renamed from: f */
    public u f392059f;

    /* renamed from: i */
    public int f392062i;

    /* renamed from: g */
    public Boolean f392060g = Boolean.FALSE;

    /* renamed from: h */
    public boolean f392061h = false;

    /* renamed from: e */
    public v2 f392058e = new q(this);

    public t(Activity activity) {
        Resources resources;
        DisplayMetrics displayMetrics;
        this.f392062i = 0;
        this.f392057d = new WeakReference(activity);
        k0 k0Var = (k0) n0.c(k0.class);
        Activity activity2 = getActivity();
        ((p0) k0Var).getClass();
        int iC = qy1.d.g().c(new RepairerConfigExpandSwipeSize());
        float f16 = (activity2 == null || (resources = activity2.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 0.0f : displayMetrics.density;
        float f17 = ((iC <= 0 || iC >= 100) ? 20 : iC) * f16;
        float fB = (is4.a.B(a3.f181960a) / 5) - f17;
        this.f392062i = (int) Math.min((100 * f16) + 0.5f, fB > 0.0f ? fB : f17);
        if (w()) {
            y();
        }
    }

    @Override // wh1.w
    public ViewGroup a() {
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        return (ViewGroup) activity.getWindow().getDecorView();
    }

    @Override // wh1.w
    public int b() {
        return -1;
    }

    @Override // wh1.w
    public boolean c() {
        return true;
    }

    @Override // wh1.w
    public boolean f() {
        return false;
    }

    @Override // wh1.w
    public void g(u uVar) {
        Activity activity = getActivity();
        boolean z16 = activity instanceof MMActivity;
        if (z16) {
            ((MMActivity) activity).getSwipeBackLayout();
        }
        if (z16) {
            MMActivity mMActivity = (MMActivity) activity;
            if (mMActivity.getSwipeBackLayout() != null) {
                mMActivity.getSwipeBackLayout().setSwipeBackListener(this.f392058e);
                this.f392059f = uVar;
            }
        }
    }

    @Override // wh1.w
    public Activity getActivity() {
        if (this.f392057d.get() == null) {
            return null;
        }
        return (Activity) this.f392057d.get();
    }

    @Override // wh1.w
    public Bitmap getBitmap() {
        return r35.g.c(getMaskView());
    }

    @Override // wh1.w
    public View getContentView() {
        Activity activity = getActivity();
        if (!(activity instanceof MMActivity)) {
            return null;
        }
        MMActivity mMActivity = (MMActivity) activity;
        if (mMActivity.getSwipeBackLayout() != null) {
            return mMActivity.getSwipeBackLayout().getTargetContentView();
        }
        return null;
    }

    @Override // wh1.w
    public Intent getIntent() {
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        return activity.getIntent();
    }

    @Override // wh1.w
    public View getMaskView() {
        Activity activity = getActivity();
        if (activity instanceof MMActivity) {
            return ((MMActivity) activity).getBodyView();
        }
        return null;
    }

    @Override // wh1.w
    public void h(v vVar) {
        m2.j("MicroMsg.FloatBallPageAdapter", "convertToTranslucent", null);
        tw4.f.c(getActivity(), new s(this, new AtomicInteger(0), vVar));
        m2.j("MicroMsg.FloatBallPageAdapter", "float ball page convertActivityToTranslucent", null);
    }

    @Override // wh1.w
    public boolean i() {
        return this instanceof a0;
    }

    @Override // wh1.w
    public boolean j() {
        return this instanceof a0;
    }

    @Override // wh1.w
    public boolean k() {
        return this.f392061h;
    }

    @Override // wh1.w
    public void l(int i16) {
        String strF;
        try {
            ((p0) ((k0) n0.c(k0.class))).getClass();
            strF = qy1.d.g().f(new RepairerConfigGlobalExpandEdgeSize());
            kotlin.jvm.internal.o.f(strF, "getExptString(...)");
        } catch (Exception unused) {
            strF = null;
        }
        boolean z16 = false;
        if (strF != null && !strF.isEmpty()) {
            if (NetstatsParserPatterns.TYPE_BOTH_PATTERN.equals(strF)) {
                z16 = true;
                break;
            }
            for (String str : strF.split(",")) {
                if (!str.trim().isEmpty()) {
                    if (String.valueOf(i16).equals(str.trim())) {
                        m2.j("MicroMsg.FloatBallPageAdapter", "enable expand edgeSize. type: " + i16, null);
                        z16 = true;
                        break;
                    }
                    m2.j("MicroMsg.FloatBallPageAdapter", "disable expand edgeSize. type: " + i16, null);
                }
            }
        }
        this.f392060g = Boolean.valueOf(z16);
    }

    @Override // wh1.w
    public Bitmap n() {
        return null;
    }

    @Override // wh1.w
    public int o() {
        if (a() != null) {
            return a().getHeight();
        }
        return 0;
    }

    @Override // wh1.w
    public boolean p() {
        return this instanceof a0;
    }

    @Override // wh1.w
    public void q(boolean z16) {
        m2.j("MicroMsg.FloatBallPageAdapter", "finish, withAnimation:%s", Boolean.valueOf(z16));
        if (getIntent() != null) {
            if (z16) {
                getIntent().putExtra("MMActivity.OverrideExitAnimation", R.anim.d6);
                getIntent().putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.p);
            } else {
                getIntent().putExtra("MMActivity.OverrideExitAnimation", 0);
                getIntent().putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, 0);
            }
        }
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override // wh1.w
    public boolean r() {
        return true;
    }

    @Override // wh1.w
    public View s() {
        return null;
    }

    @Override // wh1.w
    public boolean t() {
        ((p0) ((k0) n0.c(k0.class))).getClass();
        return (qy1.d.g().c(new RepairerConfigSwipeToMultiTask()) == 0) && (getActivity() instanceof MMActivity) && ((MMActivity) getActivity()).getSwipeBackLayout() != null;
    }

    @Override // wh1.w
    public View u() {
        ViewGroup viewGroupA = a();
        if (viewGroupA == null || viewGroupA.getChildCount() <= 0) {
            return null;
        }
        return viewGroupA.getChildAt(0);
    }

    @Override // wh1.w
    public int v() {
        if (a() != null) {
            return a().getWidth();
        }
        return 0;
    }

    public boolean w() {
        return false;
    }

    public boolean x() {
        return false;
    }

    public void y() {
        m2.j("MicroMsg.FloatBallPageAdapter", "float ball onOverScrolled", null);
        if (!this.f392060g.booleanValue() || getActivity() == null || !(getActivity() instanceof MMActivity) || ((MMActivity) getActivity()).getSwipeBackLayout() == null) {
            return;
        }
        ((MMActivity) getActivity()).getSwipeBackLayout().setEdgeSizeAndInitEdgeTouched(this.f392062i);
    }
}

package g11;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.ui.wc;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandOptionButton;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class q extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandRuntime f235068d;

    /* renamed from: e, reason: collision with root package name */
    public final FrameLayout f235069e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayout f235070f;

    /* renamed from: g, reason: collision with root package name */
    public b f235071g;

    /* renamed from: h, reason: collision with root package name */
    public p f235072h;

    public q(Context context, AppBrandRuntime appBrandRuntime) {
        super(context);
        this.f235068d = appBrandRuntime;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f235069e = frameLayout;
        addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f235070f = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            nb1.f statusBar = appBrandRuntime.k0().getStatusBar();
            int i16 = statusBar == null ? 0 : statusBar.f309620a;
            ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin = i16;
            m2.j("MicroMsg.AppBrandRuntimeAdViewContainer[AppBrandSplashAd]", "fakeActionBarLayout topMargin=%d", Integer.valueOf(i16));
        }
    }

    public final void a(boolean z16, String str, wc wcVar) {
        AppBrandOptionButton optionBtn;
        int i16;
        int i17;
        int i18;
        cb1.v vVar;
        m2.j("MicroMsg.AppBrandRuntimeAdViewContainer[AppBrandSplashAd]", "hideOnMainThread, animation:%s, source:%s", Boolean.valueOf(z16), str);
        if (!z16) {
            p pVar = this.f235072h;
            if (pVar != null) {
                pVar.a(str);
            }
            setVisibility(8);
            return;
        }
        if (wcVar != null) {
            i16 = (int) wcVar.f85085a;
            i18 = (int) wcVar.f85086b;
            i17 = ((int) wcVar.f85087c) / 2;
        } else {
            AppBrandRuntime appBrandRuntime = this.f235068d;
            if (appBrandRuntime == null || (vVar = appBrandRuntime.f70493y) == null) {
                b bVar = this.f235071g;
                optionBtn = bVar != null ? bVar.f234987f.getOptionBtn() : null;
            } else {
                optionBtn = vVar.d();
            }
            i16 = 0;
            if (optionBtn != null) {
                int width = optionBtn.getWidth();
                int height = optionBtn.getHeight();
                int[] iArr = new int[2];
                optionBtn.getLocationInWindow(iArr);
                i16 = iArr[0] + (width / 2);
                int i19 = height / 2;
                i18 = iArr[1] + i19;
                i17 = i19;
            } else {
                i17 = 0;
                i18 = 0;
            }
        }
        if (i16 <= 0 || i18 <= 0 || !isAttachedToWindow()) {
            p pVar2 = this.f235072h;
            if (pVar2 != null) {
                pVar2.a(str);
            }
            setVisibility(8);
            return;
        }
        m mVar = new m(this, str);
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(this, i16, i18, (float) Math.hypot(i16, i18), i17);
        animatorCreateCircularReveal.addListener(new o(this, mVar));
        animatorCreateCircularReveal.setDuration(300L).setInterpolator(new DecelerateInterpolator());
        animatorCreateCircularReveal.start();
    }

    public void b() {
        LinearLayout linearLayout = this.f235070f;
        linearLayout.removeAllViews();
        b bVar = new b(getContext(), this.f235068d);
        this.f235071g = bVar;
        linearLayout.addView(bVar.getActionView());
        this.f235071g.f234985d.setFullscreenMode(true);
        this.f235071g.f234985d.m(false);
        rd1.b bVar2 = this.f235071g.f234985d;
        bVar2.f344372o.setVisibility(8);
        bVar2.requestLayout();
        this.f235071g.a(false, rd1.h0.PageConfig);
        this.f235071g.f234985d.setBackgroundColor(0);
    }

    public ViewGroup getContentContainer() {
        return this.f235069e;
    }

    public b getFakeActionBar() {
        return this.f235071g;
    }

    public AppBrandRuntime getRuntime() {
        return this.f235068d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        m2.j("MicroMsg.AppBrandRuntimeAdViewContainer[AppBrandSplashAd]", "onDetachedFromWindow", null);
        super.onDetachedFromWindow();
        p pVar = this.f235072h;
        if (pVar != null) {
            pVar.onDetach();
        }
    }

    public void setActionBarFullscreenMode(boolean z16) {
        b bVar = this.f235071g;
        if (bVar != null) {
            bVar.f234985d.setFullscreenMode(z16);
        }
    }

    public void setBackButtonClickListener(View.OnClickListener onClickListener) {
        b bVar = this.f235071g;
        if (bVar != null) {
            bVar.setBackButtonClickListener(onClickListener);
        }
    }

    public void setBarTopMargin(int i16) {
        if (this.f235071g != null) {
            ((ViewGroup.MarginLayoutParams) this.f235070f.getLayoutParams()).topMargin = i16;
        }
    }

    public void setCloseButtonClickListener(View.OnClickListener onClickListener) {
        b bVar = this.f235071g;
        if (bVar != null) {
            bVar.setCloseButtonClickListener(onClickListener);
        }
    }

    public void setForegroundStyle(boolean z16) {
        b bVar = this.f235071g;
        if (bVar != null) {
            bVar.f234985d.setForegroundStyle(z16);
        }
    }

    public void setOnHideListener(p pVar) {
        this.f235072h = pVar;
    }

    public void setOptionButtonClickListener(View.OnClickListener onClickListener) {
        b bVar = this.f235071g;
        if (bVar != null) {
            bVar.f234985d.setOptionButtonClickListener(onClickListener);
        }
    }

    public void setTitle(String str) {
        b bVar = this.f235071g;
        if (bVar != null) {
            bVar.setMainTitle(str);
        }
    }
}

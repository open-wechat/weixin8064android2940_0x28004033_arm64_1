package com.tencent.mm.plugin.appbrand.widget.input;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.ui.ck;

/* loaded from: classes12.dex */
public class p5 {

    /* renamed from: a, reason: collision with root package name */
    public m5 f86354a;

    /* renamed from: b, reason: collision with root package name */
    public View f86355b;

    /* renamed from: e, reason: collision with root package name */
    public final View f86358e;

    /* renamed from: f, reason: collision with root package name */
    public final Activity f86359f;

    /* renamed from: g, reason: collision with root package name */
    public androidx.lifecycle.x f86360g;

    /* renamed from: h, reason: collision with root package name */
    public final ViewTreeObserver.OnGlobalLayoutListener f86361h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewTreeObserver.OnGlobalLayoutListener f86362i;

    /* renamed from: l, reason: collision with root package name */
    public int f86365l;

    /* renamed from: m, reason: collision with root package name */
    public int f86366m;

    /* renamed from: n, reason: collision with root package name */
    public int f86367n;

    /* renamed from: o, reason: collision with root package name */
    public final int f86368o;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f86356c = new Rect();

    /* renamed from: d, reason: collision with root package name */
    public final Rect f86357d = new Rect();

    /* renamed from: j, reason: collision with root package name */
    public boolean f86363j = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f86364k = true;

    public p5(Activity activity) {
        this.f86359f = activity;
        c();
        this.f86358e = activity.findViewById(R.id.content);
        this.f86361h = new n5(this);
        this.f86362i = new o5(this);
        int identifier = Resources.getSystem().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID);
        if (identifier > 0) {
            this.f86367n = Resources.getSystem().getDimensionPixelSize(identifier);
        }
        this.f86368o = is4.a.b(activity, 96);
    }

    public static void a(p5 p5Var) {
        int i16;
        DisplayCutout displayCutout;
        int safeInsetBottom;
        WindowInsets windowInsetsB = ck.b(p5Var.f86359f);
        if (windowInsetsB != null) {
            p5Var.f86367n = windowInsetsB.getStableInsetBottom();
        }
        View view = p5Var.f86355b;
        Rect rect = p5Var.f86356c;
        view.getWindowVisibleDisplayFrame(rect);
        View view2 = p5Var.f86358e;
        Rect rect2 = p5Var.f86357d;
        view2.getWindowVisibleDisplayFrame(rect2);
        int i17 = rect.bottom;
        if (i17 > p5Var.f86365l) {
            p5Var.f86365l = i17;
        }
        int i18 = rect2.bottom;
        if (i18 > p5Var.f86366m) {
            p5Var.f86366m = i18;
        }
        int i19 = p5Var.f86366m;
        int i26 = p5Var.f86365l;
        int i27 = i19 - i26;
        if (p5Var.f86364k) {
            i16 = i18 - i17;
            if (eo.h.c(28) && view2.getRootWindowInsets() != null && (displayCutout = view2.getRootWindowInsets().getDisplayCutout()) != null && (safeInsetBottom = displayCutout.getSafeInsetBottom()) == i16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "handleOnGlobalLayout: has cutout bottom, %s", Integer.valueOf(safeInsetBottom));
                i16 -= safeInsetBottom;
            }
            int i28 = p5Var.f86367n;
            if (i16 == i28 && i28 != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "handleOnGlobalLayout: navigationHeight %d, %d, %d", Integer.valueOf(p5Var.f86365l), Integer.valueOf(p5Var.f86366m), Integer.valueOf(p5Var.f86367n));
                i16 -= p5Var.f86367n;
            }
            int i29 = p5Var.f86368o;
            if (i16 == i27 && i27 > 0 && i27 < i29) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "handleOnGlobalLayout: max bottom diff %d, %d, %d", Integer.valueOf(p5Var.f86365l), Integer.valueOf(p5Var.f86366m), Integer.valueOf(i27));
                i16 -= i27;
            }
            if (i16 == 0 && p5Var.f86366m - rect2.bottom > i29) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.KeyboardHeightProvider", "handleOnGlobalLayout: adjust nothing not work!", null);
                i16 = p5Var.f86366m - rect2.bottom;
            }
        } else {
            i16 = i26 - i17;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "handleOnGlobalLayout: %s, %s", rect.toShortString(), rect2.toShortString());
        m5 m5Var = p5Var.f86354a;
        if (m5Var != null) {
            g2 g2Var = (g2) m5Var;
            k2 k2Var = g2Var.f86207a;
            if (k2Var.f86256a != 2) {
                return;
            }
            if (i16 > 0) {
                View view3 = k2Var.f86262g;
                boolean zH = k2.h(view3 == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : view3.getContext(), i16);
                k2Var.j(new e2(g2Var, i16));
                i2 i2Var = k2Var.f86263h;
                if (i2Var != null && (zH || i2Var.getHeight() != i16)) {
                    k2Var.f86263h.d(i16);
                }
            }
            boolean z16 = i16 > 0;
            if (k2Var.f86261f != z16) {
                i2 i2Var2 = k2Var.f86263h;
                if (i2Var2 != null) {
                    i2Var2.a(z16);
                }
                k2Var.j(new f2(g2Var, z16));
            }
            k2Var.f86261f = z16;
        }
    }

    public void b() {
        View view;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "close: ", null);
        this.f86358e.getViewTreeObserver().removeOnGlobalLayoutListener(this.f86362i);
        if (this.f86363j && (view = this.f86355b) != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f86361h);
            try {
                this.f86359f.getWindowManager().removeView(this.f86355b);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.KeyboardHeightProvider", e16, "", new Object[0]);
            }
            this.f86355b = null;
        }
        this.f86363j = false;
    }

    public final void c() {
        if ((this.f86359f.getWindow().getAttributes().softInputMode & 240) == 48) {
            this.f86364k = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.KeyboardHeightProvider", "activity soft input should be adjust nothing", null);
            this.f86364k = false;
        }
    }

    public void d() {
        c();
        View view = this.f86358e;
        if (view != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "start: %s, %s", Boolean.valueOf(this.f86363j), view.getWindowToken());
            if (this.f86363j || view.getWindowToken() == null) {
                return;
            }
            Activity activity = this.f86359f;
            if (activity.isFinishing()) {
                return;
            }
            this.f86363j = true;
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f86355b = linearLayout;
            linearLayout.setBackgroundColor(0);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1003, 131096, 1);
            layoutParams.width = 0;
            layoutParams.height = -1;
            layoutParams.gravity = 8388659;
            layoutParams.softInputMode = 16;
            layoutParams.setTitle("KeyboardWindow@" + hashCode());
            try {
                activity.getWindowManager().addView(this.f86355b, layoutParams);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.KeyboardHeightProvider", e16, "", new Object[0]);
                this.f86363j = false;
                this.f86355b = null;
            }
            if (this.f86363j) {
                this.f86355b.getViewTreeObserver().addOnGlobalLayoutListener(this.f86361h);
                view.getViewTreeObserver().addOnGlobalLayoutListener(this.f86362i);
            }
            this.f86365l = 0;
            this.f86366m = 0;
            if ((activity.getWindow().getAttributes().softInputMode & 240) == 48) {
                this.f86364k = true;
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.KeyboardHeightProvider", "start: activity soft input should be adjust nothing", null);
                this.f86364k = false;
            }
        }
    }
}

package com.tencent.mm.ui.tools;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import qb2.nc;

/* loaded from: classes12.dex */
public class z3 extends r3 {

    /* renamed from: r */
    public static int f197542r = 1;

    /* renamed from: b */
    public volatile w3 f197543b;

    /* renamed from: c */
    public volatile a4 f197544c;

    /* renamed from: d */
    public View f197545d;

    /* renamed from: g */
    public volatile View f197548g;

    /* renamed from: h */
    public volatile Activity f197549h;

    /* renamed from: i */
    public final ViewTreeObserver.OnGlobalLayoutListener f197550i;

    /* renamed from: j */
    public final ViewTreeObserver.OnGlobalLayoutListener f197551j;

    /* renamed from: l */
    public boolean f197553l;

    /* renamed from: m */
    public int f197554m;

    /* renamed from: n */
    public int f197555n;

    /* renamed from: o */
    public volatile int f197556o;

    /* renamed from: p */
    public volatile int f197557p;

    /* renamed from: e */
    public final Rect f197546e = new Rect();

    /* renamed from: f */
    public final Rect f197547f = new Rect();

    /* renamed from: k */
    public boolean f197552k = false;

    /* renamed from: q */
    public final boolean f197558q = true;

    /* JADX WARN: Multi-variable type inference failed */
    public z3(Activity activity) {
        this.f197553l = true;
        this.f197549h = activity;
        this.f197386a = activity;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyBoardHeightChangeObs", "setActivity: activity:%s", activity);
        if (activity instanceof androidx.lifecycle.y) {
            ((androidx.lifecycle.y) activity).getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.mm.ui.tools.KeyboardHeightProvider$1
                @Override // androidx.lifecycle.f, androidx.lifecycle.h
                public void onDestroy(androidx.lifecycle.y yVar) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "onDestroy: addObserver ", null);
                    this.f196831d.d();
                    this.f196831d.f197549h = null;
                }
            });
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.KeyboardHeightProvider", "KeyboardHeightProvider: activity is not MMFragmentActivity:%s", activity);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if ((activity.getWindow().getAttributes().softInputMode & 240) != 48) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.KeyboardHeightProvider", "activity soft input should be adjust nothing", null);
            this.f197553l = false;
        }
        this.f197548g = activity.findViewById(R.id.content);
        this.f197550i = new x3(this);
        this.f197551j = new y3(this);
        int identifier = Resources.getSystem().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID);
        if (identifier > 0) {
            this.f197556o = Resources.getSystem().getDimensionPixelSize(identifier);
        }
        this.f197557p = is4.a.b(activity, 96);
    }

    public static void c(z3 z3Var) {
        int i16;
        DisplayCutout displayCutout;
        int safeInsetBottom;
        z3Var.f197545d.getWindowVisibleDisplayFrame(z3Var.f197546e);
        z3Var.f197548g.getWindowVisibleDisplayFrame(z3Var.f197547f);
        int i17 = z3Var.f197546e.bottom;
        if (i17 > z3Var.f197554m) {
            z3Var.f197554m = i17;
        }
        int i18 = z3Var.f197547f.bottom;
        if (i18 > z3Var.f197555n) {
            z3Var.f197555n = i18;
        }
        int i19 = z3Var.f197555n;
        int i26 = z3Var.f197554m;
        int i27 = i19 - i26;
        boolean z16 = true;
        if (z3Var.f197553l) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "handleOnGlobalLayout: activityInputIsAdjustNothing == true, %s, %s", Integer.valueOf(i18), Integer.valueOf(z3Var.f197546e.bottom));
            i16 = z3Var.f197547f.bottom - z3Var.f197546e.bottom;
            if (eo.h.c(28) && z3Var.f197548g.getRootWindowInsets() != null && (displayCutout = z3Var.f197548g.getRootWindowInsets().getDisplayCutout()) != null && (safeInsetBottom = displayCutout.getSafeInsetBottom()) == i16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "handleOnGlobalLayout: has cutout bottom, %s", Integer.valueOf(safeInsetBottom));
                i16 -= safeInsetBottom;
            }
            if (i16 == z3Var.f197556o && z3Var.f197556o != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "handleOnGlobalLayout: navigationHeight %d, %d, %d", Integer.valueOf(z3Var.f197554m), Integer.valueOf(z3Var.f197555n), Integer.valueOf(z3Var.f197556o));
                i16 -= z3Var.f197556o;
                ql3.f.INSTANCE.s(1062, 5);
            }
            if (i16 == i27 && i27 > 0 && i27 < z3Var.f197557p) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "handleOnGlobalLayout: max bottom diff %d, %d, %d", Integer.valueOf(z3Var.f197554m), Integer.valueOf(z3Var.f197555n), Integer.valueOf(i27));
                i16 -= i27;
                ql3.f.INSTANCE.s(1062, 6);
            }
            if (i16 != 0 || z3Var.f197555n - z3Var.f197547f.bottom <= z3Var.f197557p) {
                z16 = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.KeyboardHeightProvider", "handleOnGlobalLayout: adjust nothing not work!", null);
                i16 = z3Var.f197555n - z3Var.f197547f.bottom;
                ql3.f.INSTANCE.s(1062, 7);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "handleOnGlobalLayout: activityInputIsAdjustNothing == false, %s, %s", Integer.valueOf(i26), Integer.valueOf(z3Var.f197546e.bottom));
            i16 = z3Var.f197554m - z3Var.f197546e.bottom;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "handleOnGlobalLayout: %s, %s", z3Var.f197546e.toShortString(), z3Var.f197547f.toShortString());
        if (z3Var.f197543b != null) {
            z3Var.f197543b.n2(i16, z16);
        }
    }

    @Override // com.tencent.mm.ui.tools.r3
    public void b(int i16, boolean z16) {
        LiveMutableData liveMutableData;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "onNotifyKeyBoardHeightChange() called with: height = [" + i16 + "], isShow = [" + z16 + "]", null);
        boolean z17 = this.f197553l ^ true;
        if (this.f197543b != null) {
            this.f197543b.n2(i16, z17);
        }
        if (this.f197544c != null) {
            ((p62.y1) this.f197544c).getClass();
            tb2.e eVar = nc.E;
            if (eVar == null || (liveMutableData = ((zd2.x0) eVar.a(zd2.x0.class)).A) == null) {
                return;
            }
            liveMutableData.postValue(Boolean.valueOf(z16));
        }
    }

    public void d() {
        View view;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "close: ", null);
        if (this.f197549h == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.KeyboardHeightProvider", "close: activity is null", null);
            return;
        }
        int i16 = f197542r;
        int i17 = 31;
        if (i16 != 1 && i16 == 0) {
            i17 = 30;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "close: version:%s", Integer.valueOf(i17));
        if (eo.h.c(i17)) {
            if (eo.h.c(30)) {
                v3.f197457a.b(this);
                return;
            }
            return;
        }
        if (this.f197548g != null) {
            this.f197548g.getViewTreeObserver().removeOnGlobalLayoutListener(this.f197551j);
        }
        if (this.f197552k && (view = this.f197545d) != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f197550i);
            try {
                this.f197549h.getWindowManager().removeView(this.f197545d);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.KeyboardHeightProvider", e16, "", new Object[0]);
            }
            this.f197545d = null;
        }
        this.f197552k = false;
    }

    public void e() {
        if (this.f197549h == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.KeyboardHeightProvider", "start: activity is null", null);
            return;
        }
        if ((this.f197549h.getWindow().getAttributes().softInputMode & 240) != 48) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.KeyboardHeightProvider", "start: activity soft input should be adjust nothing", null);
            this.f197553l = false;
        } else {
            this.f197553l = true;
        }
        if (this.f197548g == null) {
            this.f197548g = this.f197549h.findViewById(R.id.content);
        }
        int i16 = f197542r;
        int i17 = 31;
        if (i16 != 1 && i16 == 0) {
            i17 = 30;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "start: version:%s", Integer.valueOf(i17));
        if (eo.h.c(i17) && this.f197558q) {
            if (eo.h.c(30)) {
                v3.f197457a.a(this, this.f197549h, false);
                return;
            }
            return;
        }
        if (this.f197548g != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "start: %s, %s", Boolean.valueOf(this.f197552k), this.f197548g.getWindowToken());
            if (this.f197552k || this.f197548g.getWindowToken() == null || this.f197549h.isFinishing()) {
                return;
            }
            this.f197552k = true;
            LinearLayout linearLayout = new LinearLayout(this.f197549h);
            this.f197545d = linearLayout;
            linearLayout.setBackgroundColor(0);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1003, 131096, 1);
            layoutParams.width = 0;
            layoutParams.height = -1;
            layoutParams.gravity = 8388659;
            layoutParams.softInputMode = 16;
            layoutParams.setTitle("KeyboardWindow@" + hashCode());
            try {
                this.f197549h.getWindowManager().addView(this.f197545d, layoutParams);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.KeyboardHeightProvider", e16, "", new Object[0]);
                this.f197552k = false;
                this.f197545d = null;
            }
            if (this.f197552k) {
                this.f197545d.getViewTreeObserver().addOnGlobalLayoutListener(this.f197550i);
                this.f197548g.getViewTreeObserver().addOnGlobalLayoutListener(this.f197551j);
            }
            this.f197554m = 0;
            this.f197555n = 0;
            if ((this.f197549h.getWindow().getAttributes().softInputMode & 240) == 48) {
                this.f197553l = true;
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.KeyboardHeightProvider", "start: activity soft input should be adjust nothing", null);
                this.f197553l = false;
            }
        }
    }
}

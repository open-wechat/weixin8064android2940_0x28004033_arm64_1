package com.tencent.liteapp.ui;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.eclipsesource.mmv8.Platform;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes12.dex */
public class j extends b {

    /* renamed from: b */
    public volatile g f27691b;

    /* renamed from: c */
    public View f27692c;

    /* renamed from: f */
    public volatile View f27695f;

    /* renamed from: g */
    public volatile Activity f27696g;

    /* renamed from: h */
    public final ViewTreeObserver.OnGlobalLayoutListener f27697h;

    /* renamed from: i */
    public final ViewTreeObserver.OnGlobalLayoutListener f27698i;

    /* renamed from: k */
    public boolean f27700k;

    /* renamed from: l */
    public int f27701l;

    /* renamed from: m */
    public int f27702m;

    /* renamed from: n */
    public volatile int f27703n;

    /* renamed from: o */
    public volatile int f27704o;

    /* renamed from: d */
    public final Rect f27693d = new Rect();

    /* renamed from: e */
    public final Rect f27694e = new Rect();

    /* renamed from: j */
    public boolean f27699j = false;

    /* JADX WARN: Multi-variable type inference failed */
    public j(Activity activity) {
        this.f27700k = true;
        this.f27696g = activity;
        this.f27651a = activity;
        rc.c.c("LiteApp.KeyBoardHeightChangeObs", "setActivity: activity:%s", activity);
        if (activity instanceof androidx.lifecycle.y) {
            ((androidx.lifecycle.y) activity).getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.liteapp.ui.KeyboardHeightProvider$1
                @Override // androidx.lifecycle.f, androidx.lifecycle.h
                public void onDestroy(androidx.lifecycle.y yVar) {
                    rc.c.c("LiteApp.KeyboardHeightProvider", "onDestroy: addObserver ", new Object[0]);
                    this.f27546d.c();
                    this.f27546d.f27696g = null;
                }
            });
        } else {
            rc.c.e("LiteApp.KeyboardHeightProvider", "KeyboardHeightProvider: activity is not MMFragmentActivity:%s", activity);
        }
        if ((activity.getWindow().getAttributes().softInputMode & 240) != 48) {
            rc.c.e("LiteApp.KeyboardHeightProvider", "activity soft input should be adjust nothing", new Object[0]);
            this.f27700k = false;
        }
        this.f27695f = activity.findViewById(R.id.content);
        this.f27697h = new h(this);
        this.f27698i = new i(this);
        int identifier = Resources.getSystem().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID);
        if (identifier > 0) {
            this.f27703n = Resources.getSystem().getDimensionPixelSize(identifier);
        }
        this.f27704o = Math.round(activity.getResources().getDisplayMetrics().density * 96.0f);
    }

    public static void b(j jVar) {
        int i16;
        int i17;
        boolean z16;
        int i18;
        DisplayCutout displayCutout;
        int safeInsetBottom;
        jVar.f27692c.getWindowVisibleDisplayFrame(jVar.f27693d);
        jVar.f27695f.getWindowVisibleDisplayFrame(jVar.f27694e);
        int i19 = jVar.f27693d.bottom;
        if (i19 > jVar.f27701l) {
            jVar.f27701l = i19;
        }
        int i26 = jVar.f27694e.bottom;
        if (i26 > jVar.f27702m) {
            jVar.f27702m = i26;
        }
        int i27 = jVar.f27702m;
        int i28 = jVar.f27701l;
        int i29 = i27 - i28;
        if (jVar.f27700k) {
            rc.c.c("LiteApp.KeyboardHeightProvider", "handleOnGlobalLayout: activityInputIsAdjustNothing == true, %s, %s", Integer.valueOf(i26), Integer.valueOf(jVar.f27693d.bottom));
            i18 = jVar.f27694e.bottom - jVar.f27693d.bottom;
            if (Build.VERSION.SDK_INT >= 28 && jVar.f27695f.getRootWindowInsets() != null && (displayCutout = jVar.f27695f.getRootWindowInsets().getDisplayCutout()) != null && (safeInsetBottom = displayCutout.getSafeInsetBottom()) == i18) {
                rc.c.c("LiteApp.KeyboardHeightProvider", "handleOnGlobalLayout: has cutout bottom, %s", Integer.valueOf(safeInsetBottom));
                i18 -= safeInsetBottom;
            }
            if (i18 == jVar.f27703n && jVar.f27703n != 0) {
                rc.c.c("LiteApp.KeyboardHeightProvider", "handleOnGlobalLayout: navigationHeight %d, %d, %d", Integer.valueOf(jVar.f27701l), Integer.valueOf(jVar.f27702m), Integer.valueOf(jVar.f27703n));
                i18 -= jVar.f27703n;
            }
            if (i18 == i29 && i29 > 0 && i29 < jVar.f27704o) {
                rc.c.c("LiteApp.KeyboardHeightProvider", "handleOnGlobalLayout: max bottom diff %d, %d, %d", Integer.valueOf(jVar.f27701l), Integer.valueOf(jVar.f27702m), Integer.valueOf(i29));
                i18 -= i29;
            }
            z16 = false;
            if (i18 == 0 && jVar.f27702m - jVar.f27694e.bottom > jVar.f27704o) {
                rc.c.e("LiteApp.KeyboardHeightProvider", "handleOnGlobalLayout: adjust nothing not work!", new Object[0]);
                i16 = jVar.f27702m;
                i17 = jVar.f27694e.bottom;
            }
            rc.c.c("LiteApp.KeyboardHeightProvider", "handleOnGlobalLayout: %s, %s", jVar.f27693d.toShortString(), jVar.f27694e.toShortString());
            jVar.d(i18, z16);
        }
        rc.c.c("LiteApp.KeyboardHeightProvider", "handleOnGlobalLayout: activityInputIsAdjustNothing == false, %s, %s", Integer.valueOf(i28), Integer.valueOf(jVar.f27693d.bottom));
        i16 = jVar.f27701l;
        i17 = jVar.f27693d.bottom;
        i18 = i16 - i17;
        z16 = true;
        rc.c.c("LiteApp.KeyboardHeightProvider", "handleOnGlobalLayout: %s, %s", jVar.f27693d.toShortString(), jVar.f27694e.toShortString());
        jVar.d(i18, z16);
    }

    public void c() {
        View view;
        Window window;
        rc.c.c("LiteApp.KeyboardHeightProvider", "close: ", new Object[0]);
        if (this.f27696g == null) {
            rc.c.e("LiteApp.KeyboardHeightProvider", "close: activity is null", new Object[0]);
            return;
        }
        rc.c.c("LiteApp.KeyboardHeightProvider", "close: version:%s", 31);
        int i16 = Build.VERSION.SDK_INT;
        if (i16 < 31) {
            if (this.f27695f != null) {
                this.f27695f.getViewTreeObserver().removeOnGlobalLayoutListener(this.f27698i);
            }
            if (this.f27699j && (view = this.f27692c) != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f27697h);
                try {
                    this.f27696g.getWindowManager().removeView(this.f27692c);
                } catch (Exception e16) {
                    rc.c.b("LiteApp.KeyboardHeightProvider", e16.toString(), new Object[0]);
                }
                this.f27692c = null;
            }
            this.f27699j = false;
            return;
        }
        if (i16 >= 30) {
            Set set = f.f27672a;
            rc.c.c("LiteApp.KeyBoardHeightProviderUtil", "unRegister: activity:%s observer:%s ", a(), this);
            f.f27672a.remove(this);
            Activity activityA = a();
            if (activityA == null || (window = activityA.getWindow()) == null) {
                return;
            }
            View decorView = window.getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            decorView.post(new e(window));
        }
    }

    public final void d(int i16, boolean z16) {
        if (this.f27691b != null) {
            WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = (WxaLiteAppWidgetAdapter) this.f27691b;
            wxaLiteAppWidgetAdapter.getClass();
            boolean z17 = i16 > 0;
            HashMap map = new HashMap();
            map.put("shown", Boolean.valueOf(z17));
            map.put("height", Integer.valueOf(i16));
            qf5.n.i().k(wxaLiteAppWidgetAdapter.f27495f, "notifyKeyboardChanged", map);
        }
    }
}

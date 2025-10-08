package com.tencent.mm.plugin.appbrand.page;

import android.content.res.Configuration;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class wb implements db1.e, db1.c {

    /* renamed from: a */
    public final p5 f82106a;

    /* renamed from: b */
    public final yd.r f82107b;

    /* renamed from: c */
    public final Object f82108c = new byte[0];

    /* renamed from: d */
    public String[] f82109d = null;

    /* renamed from: e */
    public boolean f82110e = false;

    /* renamed from: f */
    public boolean f82111f = false;

    /* renamed from: g */
    public boolean f82112g = false;

    /* renamed from: h */
    public boolean f82113h = false;

    /* renamed from: i */
    public Configuration f82114i;

    /* renamed from: j */
    public vb f82115j;

    public wb(p5 p5Var) {
        this.f82106a = p5Var;
        this.f82107b = new yd.r(p5Var);
        p5Var.I.addOnLayoutChangeListener(new ob(this));
    }

    public final void a() {
        if (this.f82106a.c1() == null || this.f82111f) {
            return;
        }
        yd.r rVar = this.f82107b;
        p5 p5Var = rVar.f434824g;
        int width = p5Var.I.getWidth();
        int height = p5Var.I.getHeight();
        p5 p5Var2 = rVar.f434824g;
        if (width <= 0 || height <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.AppBrandPageViewResizedEmitter[pageOrientation]", "onPageLayout invalid window size [%d %d], appId[%s], url[%s]", Integer.valueOf(width), Integer.valueOf(height), p5Var2.getAppId(), p5Var2.e1());
            return;
        }
        boolean z16 = (width == rVar.f434819b && height == rVar.f434820c) ? false : true;
        rVar.f434819b = width;
        rVar.f434820c = height;
        int[] iArrA = com.tencent.mm.plugin.appbrand.utils.u4.a(p5Var);
        boolean z17 = rVar.b(width, height) && rVar.b(iArrA[0], iArrA[1]);
        boolean z18 = (rVar.f434819b == 0 || rVar.f434820c == 0) ? false : true;
        boolean z19 = (z18 && z16 && z17) || (rVar.f434823f && z17);
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.AppBrandPageViewResizedEmitter[pageOrientation]", "onPageLayout appId[%s], url[%s], hadInit[%b], winSizeChanged[%b], winSizeMatched[%b], foreground[%b], shouldDispatch[%b], this.needDispatch[%b]", p5Var2.getAppId(), p5Var2.e1(), Boolean.valueOf(z18), Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(rVar.f434821d), Boolean.valueOf(z19), Boolean.valueOf(rVar.f434818a));
        if (!z19 && rVar.f434823f) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.AppBrandPageViewResizedEmitter[pageOrientation]", "onPageLayout appId[%s], url[%s], window[%d x %d], screen[%d x %d]", p5Var2.getAppId(), p5Var2.e1(), Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(iArrA[0]), Integer.valueOf(iArrA[1]));
        }
        if (!z19) {
            rVar.f434818a = false;
        } else if (rVar.f434821d) {
            rVar.c();
        } else {
            rVar.f434818a = true;
        }
    }

    @Override // db1.c
    public void b() {
        Configuration configuration = this.f82114i;
        p5 p5Var = this.f82106a;
        if (configuration == null) {
            u2 u2Var = p5Var.W;
            Objects.requireNonNull(u2Var);
            this.f82114i = new Configuration(u2Var.getResources().getConfiguration());
        }
        this.f82110e = true;
        if (p5Var.Q0() == null || !p5Var.Q0().c()) {
            e(null);
        } else {
            p5Var.Q0().d(new sb(this));
        }
        yd.r rVar = this.f82107b;
        if (rVar.f434818a) {
            p5 p5Var2 = rVar.f434824g;
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.AppBrandPageViewResizedEmitter[pageOrientation]", "onForeground dispatch ViewDidResize appId[%s] url[%s]", p5Var2.getAppId(), p5Var2.e1());
            rVar.c();
            rVar.f434818a = false;
        }
        rVar.f434821d = true;
    }

    @Override // db1.c
    public void c() {
        this.f82110e = false;
        this.f82107b.f434821d = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00cd  */
    @Override // db1.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d() {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.wb.d():boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x006c  */
    @Override // db1.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(nb1.l r10) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.wb.e(nb1.l):void");
    }

    @Override // db1.e
    public void f(String str) {
        synchronized (this.f82108c) {
            String[] strArr = this.f82109d;
            if (strArr == null) {
                this.f82109d = new String[]{str};
            } else {
                strArr[0] = str;
            }
        }
        e(null);
    }

    public final String g() {
        return this.f82106a.getAppId();
    }

    @Override // db1.e
    public String getRequestedOrientation() {
        boolean z16;
        if (this.f82109d == null) {
            synchronized (this.f82108c) {
                if (this.f82109d == null) {
                    String strX0 = this.f82106a.X0();
                    this.f82107b.f434823f = false;
                    synchronized (this.f82108c) {
                        this.f82109d = new String[]{strX0};
                    }
                    z16 = true;
                } else {
                    z16 = false;
                }
            }
        } else {
            z16 = false;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewOrientationExtensionImpl[AppBrandSplashAd]", "getRequestedOrientation and setInitialOrientation for %s, %s, stack:%s", g(), i(), Log.getStackTraceString(new Throwable()));
        }
        return this.f82109d[0];
    }

    public final nb1.n h() {
        return this.f82106a.Y.getOrientationHandler();
    }

    public final String i() {
        return this.f82106a.e1();
    }

    public final boolean j() {
        p5 p5Var = this.f82106a;
        if (p5Var.Y.shouldInLargeScreenCompatMode()) {
            return false;
        }
        ue.z zVar = ue.y.f372556b;
        if ((zVar != null ? zVar.f() : false) && com.tencent.mm.plugin.appbrand.utils.m3.b(p5Var.getF139119d())) {
            return true;
        }
        if (!qt4.c.a() || !com.tencent.mm.plugin.appbrand.utils.m3.b(p5Var.getF139119d())) {
            return false;
        }
        ue.z zVar2 = ue.y.f372556b;
        return !(zVar2 != null ? zVar2.f() : false);
    }

    public final void k(boolean z16) {
        this.f82112g = z16;
        if (z16 || !this.f82113h) {
            return;
        }
        p5 p5Var = this.f82106a;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewOrientationExtensionImpl[AppBrandSplashAd]", "emitPageLayout after mPageLayoutFrozen reset false, appId[%s] url[%s] mDestroyed[%b]", p5Var.getAppId(), p5Var.e1(), Boolean.valueOf(this.f82111f));
        a();
        this.f82113h = false;
    }

    public void l(String str, Map map) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f82106a.p(new pb(this, str, map));
            return;
        }
        yd.r rVar = this.f82107b;
        if (map != null) {
            ((HashMap) rVar.f434822e).putAll(map);
        } else {
            rVar.getClass();
        }
        f(str);
    }

    public final boolean m() {
        if (!nb1.m.b(h().a())) {
            return false;
        }
        ((ud.a) this.f82106a.b(ud.a.class)).getClass();
        return false;
    }

    @Override // db1.c
    public void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2;
        if (!this.f82110e || this.f82111f || (configuration2 = this.f82114i) == null || configuration2.orientation == configuration.orientation) {
            return;
        }
        this.f82114i = new Configuration(configuration);
        if (this.f82115j == null) {
            this.f82115j = new vb(this, null);
        }
        vb vbVar = this.f82115j;
        wb wbVar = vbVar.f82072c;
        wbVar.k(true);
        vbVar.a();
        ViewGroup viewGroup = wbVar.f82106a.F;
        Objects.requireNonNull(viewGroup);
        viewGroup.postDelayed(vbVar.f82070a, 100L);
        ViewTreeObserver viewTreeObserver = viewGroup.getViewTreeObserver();
        ub ubVar = new ub(vbVar);
        vbVar.f82071b = ubVar;
        viewTreeObserver.addOnGlobalLayoutListener(ubVar);
    }

    @Override // db1.c
    public void onDestroy() {
        this.f82110e = false;
        this.f82111f = true;
        vb vbVar = this.f82115j;
        if (vbVar != null) {
            vbVar.a();
            vbVar.f82071b = null;
            vbVar.f82070a = null;
        }
    }
}

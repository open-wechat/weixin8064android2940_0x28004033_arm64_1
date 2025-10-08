package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.ui.oj;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class e6 extends fc implements vc {
    public final WxaAttributes$WxaVersionInfo A;
    public final h21.q0 B;

    /* renamed from: x, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.k6 f84451x;

    /* renamed from: y, reason: collision with root package name */
    public rd1.k0 f84452y;

    /* renamed from: z, reason: collision with root package name */
    public di5.a f84453z;

    public e6(Context context, com.tencent.mm.plugin.appbrand.k6 k6Var, WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo) throws Resources.NotFoundException {
        super(context);
        this.f84451x = k6Var;
        this.A = wxaAttributes$WxaVersionInfo;
        this.B = K(k6Var.a0());
        I(context);
    }

    public static h21.q0 K(AppBrandInitConfigWC appBrandInitConfigWC) {
        if (appBrandInitConfigWC.D1.c()) {
            return appBrandInitConfigWC.D1.f72949t;
        }
        if (appBrandInitConfigWC.f()) {
            return h21.q0.f258335f;
        }
        h21.q0 q0Var = appBrandInitConfigWC.f72882u2;
        return q0Var != null ? q0Var : h21.q0.f258333d;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc
    public String G() {
        StringBuilder sb6 = new StringBuilder("AppBrandPluginLoadingSplash:");
        com.tencent.mm.plugin.appbrand.k6 k6Var = this.f84451x;
        sb6.append(k6Var == null ? "null" : k6Var.f70470m);
        return sb6.toString();
    }

    public final void I(Context context) throws Resources.NotFoundException {
        setBackgroundColor(getResources().getColor(R.color.f35332c));
        id idVar = new id(context);
        this.f84452y = idVar;
        idVar.setBackgroundColor(is4.a.d(context, R.color.a9e));
        addView(this.f84452y.getActionView());
        J();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void J() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ui.e6.J():void");
    }

    public final boolean L() {
        int iOrdinal = this.B.ordinal();
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal != 2) {
            return oj.C();
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.vc
    public void f(di5.a aVar) {
        this.f84453z = aVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public View getView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void m(String str, String str2) {
        this.f84452y.setMainTitle(getContext().getString(R.string.it));
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void n(int i16) {
        setBackgroundColor(x3.b.g(i16, getContext().getResources().getColor(R.color.f35332c)));
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc, android.view.View
    public final boolean post(Runnable runnable) {
        boolean z16 = false;
        if (runnable == null) {
            return false;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (!g4.a1.b(this)) {
            com.tencent.mm.plugin.appbrand.k6 k6Var = this.f84451x;
            if (k6Var != null && k6Var.x1()) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.x3.h(runnable);
                return true;
            }
        }
        return super.post(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc, android.view.View
    public final boolean postDelayed(Runnable runnable, long j16) {
        boolean z16 = false;
        if (runnable == null) {
            return false;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (!g4.a1.b(this)) {
            com.tencent.mm.plugin.appbrand.k6 k6Var = this.f84451x;
            if (k6Var != null && k6Var.x1()) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.x3.i(runnable, j16);
                return true;
            }
        }
        return super.postDelayed(runnable, j16);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public /* bridge */ /* synthetic */ void setAppServiceType(int i16) {
    }

    public void setBackButtonVisibility(boolean z16) {
        this.f84452y.setNavHidden(!z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public /* bridge */ /* synthetic */ void setCanShowHideAnimation(boolean z16) {
    }

    public void setLoadingIconVisibility(boolean z16) {
        this.f84452y.setLoadingIconVisibility(z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public void setProgress(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void y(di5.a aVar) {
        post(new d6(this, aVar));
    }

    public e6(Context context, AppBrandInitConfigWC appBrandInitConfigWC, WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo) throws Resources.NotFoundException {
        super(context);
        this.f84451x = null;
        this.A = wxaAttributes$WxaVersionInfo;
        this.B = K(appBrandInitConfigWC);
        I(context);
    }
}

package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.oj;

/* loaded from: classes11.dex */
public class ha extends ContextThemeWrapper {

    /* renamed from: a, reason: collision with root package name */
    public Resources f84541a;

    /* renamed from: b, reason: collision with root package name */
    public LayoutInflater f84542b;

    public ha(Context context) {
        attachBaseContext(context);
        a(context);
    }

    public final void a(Context context) {
        Resources resourcesE;
        Activity activityA = mt4.a.a(context);
        if (activityA instanceof MMFragmentActivity) {
            resourcesE = ((MMFragmentActivity) activityA).getOriginalResources();
            if (resourcesE.getConfiguration().orientation != 1 && !oj.Q()) {
                Resources resources = new Resources(resourcesE.getAssets(), resourcesE.getDisplayMetrics(), resourcesE.getConfiguration());
                Point pointH = oj.h(activityA);
                int iMin = Math.min(pointH.x, pointH.y);
                if (iMin >= resources.getDisplayMetrics().heightPixels) {
                    resources.getDisplayMetrics().heightPixels = iMin;
                }
                resourcesE = resources;
            }
        } else if (!(context instanceof Application) && context.getApplicationContext() != null) {
            resourcesE = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext().getResources() : context.getResources();
        } else if (context.getResources() instanceof js4.i) {
            js4.i iVar = (js4.i) context.getResources();
            resourcesE = new js4.i(iVar.f284044c, iVar.f284042a, iVar.f284043b);
        } else {
            resourcesE = js4.i.e(context.getResources(), context, true);
        }
        this.f84541a = new ga(resourcesE, js4.e.d());
        getTheme().getResources().getDisplayMetrics().setTo(this.f84541a.getDisplayMetrics());
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources;
        return (getAssets() == null || (resources = this.f84541a) == null) ? super.getResources() : resources;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return super.getSystemService(str);
        }
        LayoutInflater layoutInflater = this.f84542b;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterC = com.tencent.mm.ui.ad.c((LayoutInflater) super.getSystemService("layout_inflater"));
        this.f84542b = layoutInflaterC;
        return layoutInflaterC;
    }

    public ha(Context context, int i16) {
        super(context, i16);
        a(context);
    }
}

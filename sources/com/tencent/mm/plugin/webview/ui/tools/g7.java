package com.tencent.mm.plugin.webview.ui.tools;

import android.content.pm.PackageManager;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class g7 implements ra1.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f174705a;

    /* renamed from: b, reason: collision with root package name */
    public final String f174706b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.service.m4 f174707c;

    public g7(a6 a6Var, String str, com.tencent.mm.plugin.appbrand.service.m4 m4Var) {
        this.f174705a = new WeakReference(a6Var);
        this.f174706b = str;
        this.f174707c = m4Var;
    }

    @Override // ra1.a1
    public void a(boolean z16, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) throws PackageManager.NameNotFoundException {
        a6 a6Var = (a6) this.f174705a.get();
        if (a6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "onOpenMaterialsGot, menuHelper is null", null);
        } else {
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "onOpenMaterialsGot, fail", null);
                return;
            }
            a6Var.O = this.f174706b;
            a6Var.P = appBrandOpenMaterialCollection;
            a6Var.p(this.f174707c);
        }
    }
}

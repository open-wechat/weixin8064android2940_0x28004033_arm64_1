package com.tencent.mm.plugin.appbrand.page;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;

/* loaded from: classes8.dex */
public final class j implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f81668a;

    public j(a aVar, b bVar) {
        this.f81668a = aVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public void a(String str) throws com.tencent.mm.plugin.appbrand.appcache.f6 {
        a aVar = this.f81668a;
        if (aVar.J().Q.e()) {
            String strD = aVar.J().Q.d(str);
            if (ModulePkgInfo.MAIN_MODULE_NAME.equals(strD)) {
                return;
            }
            aVar.f81330v.a(strD, true);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(strD);
            sb6.append(strD.endsWith("/") ? "" : "/");
            String string = sb6.toString();
            e(string + "common.app.js");
            e(string + "webview.app.js");
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public void b(String str) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public boolean c(String str) {
        return "webview.app.js".equals(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public void d() throws com.tencent.mm.plugin.appbrand.appcache.f6 {
        this.f81668a.f81330v.a(ModulePkgInfo.MAIN_MODULE_NAME, true);
        e("common.app.js");
        e("webview.app.js");
    }

    public final void e(String str) throws com.tencent.mm.plugin.appbrand.appcache.f6 {
        a aVar = this.f81668a;
        String strA = aVar.Q().a(str);
        if (TextUtils.isEmpty(strA)) {
            throw new com.tencent.mm.plugin.appbrand.appcache.f6(str);
        }
        aVar.R(str, strA);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public String name() {
        return "LazyCodeLoading";
    }
}

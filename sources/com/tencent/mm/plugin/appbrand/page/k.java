package com.tencent.mm.plugin.appbrand.page;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;

/* loaded from: classes8.dex */
public final class k implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f81697a;

    public k(a aVar, b bVar) {
        this.f81697a = aVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public void a(String str) throws com.tencent.mm.plugin.appbrand.appcache.f6 {
        a aVar = this.f81697a;
        if (aVar.J().Q.e()) {
            String strD = aVar.J().Q.d(str);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(strD);
            sb6.append(strD.endsWith("/") ? "" : "/");
            sb6.append("page-frame.js");
            String string = sb6.toString();
            String strA = aVar.Q().a(string);
            if (TextUtils.isEmpty(strA)) {
                throw new com.tencent.mm.plugin.appbrand.appcache.f6(string);
            }
            aVar.f81330v.a(strD, false);
            aVar.R(string, strA);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public void b(String str) {
        a aVar = this.f81697a;
        aVar.R(str, aVar.Q().a(str));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public boolean c(String str) {
        return "app-wxss.js".equals(str) || "page-frame.html".equals(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public void d() throws com.tencent.mm.plugin.appbrand.appcache.f6 {
        a aVar = this.f81697a;
        aVar.f81330v.a(ModulePkgInfo.MAIN_MODULE_NAME, false);
        if (!aVar.J().Q.e()) {
            aVar.R("page-frame.html", aVar.Q().a("page-frame.html"));
            return;
        }
        String strA = aVar.Q().a("app-wxss.js");
        if (TextUtils.isEmpty(strA)) {
            throw new com.tencent.mm.plugin.appbrand.appcache.f6("app-wxss.js");
        }
        aVar.R("app-wxss.js", strA);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public String name() {
        return "Legacy";
    }
}

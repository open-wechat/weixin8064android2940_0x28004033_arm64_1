package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.r6;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class u implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ k6 f76216a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f76217b;

    /* renamed from: c */
    public final /* synthetic */ int f76218c;

    /* renamed from: d */
    public final /* synthetic */ v f76219d;

    public u(k6 k6Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, v vVar) {
        this.f76216a = k6Var;
        this.f76217b = c0Var;
        this.f76218c = i16;
        this.f76219d = vVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws IOException {
        Bitmap bitmap = (Bitmap) obj;
        xc1.c cVar = xc1.g.f422326f;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = this.f76216a.a0();
        kotlin.jvm.internal.o.f(appBrandInitConfigWCA0, "getInitConfig(...)");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(appBrandInitConfigWCA0.f72848d);
        sb6.append('_');
        sb6.append(appBrandInitConfigWCA0.f72851g);
        sb6.append('_');
        sb6.append(appBrandInitConfigWCA0.L);
        sb6.append('_');
        sb6.append(oj.C() ? "dark" : "normal");
        sb6.append('_');
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        sb6.append(".png");
        String string = sb6.toString();
        String appId = appBrandInitConfigWCA0.f72848d;
        kotlin.jvm.internal.o.f(appId, "appId");
        r6 r6Var = new r6(cVar.b(appId), string);
        r6 r6VarR = r6Var.r();
        if (r6VarR != null) {
            r6VarR.H();
        }
        String string2 = r6Var.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f76217b;
        k6 k6Var = this.f76216a;
        int i16 = this.f76218c;
        v vVar = this.f76219d;
        kotlin.jvm.internal.o.d(bitmap);
        com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, string2, true);
        m2.j("MicroMsg.AppBrand.JsApiSaveRuntimeSnapshot", "saveBitmap ok, appId=" + c0Var.getAppId() + ", path=" + string2, null);
        xc1.b bVar = new xc1.b();
        bVar.field_appId = k6Var.f70470m;
        bVar.field_versionType = k6Var.f70472o.f72851g;
        bVar.field_appVersion = k6Var.A1();
        bVar.field_isDarkMode = oj.C();
        bVar.field_screenshotFilePath = string2;
        df0.a.b(bVar, s.f76211d, new t(c0Var, i16, vVar, string2));
        return oh5.f0.f319900a;
    }
}

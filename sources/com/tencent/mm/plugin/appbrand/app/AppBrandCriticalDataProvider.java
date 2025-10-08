package com.tencent.mm.plugin.appbrand.app;

import android.content.ContentValues;
import android.net.Uri;
import com.tencent.luggage.wxa.storage.WxaCriticalDataProvider;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/app/AppBrandCriticalDataProvider;", "Lcom/tencent/luggage/wxa/storage/WxaCriticalDataProvider;", "Lsg0/u;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AppBrandCriticalDataProvider extends WxaCriticalDataProvider implements sg0.u {
    @Override // sg0.u
    public void a() {
        try {
            this.f29250d.close();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Luggage.WxaCriticalDataProvider", th6, "uninstallDatabase", new Object[0]);
        }
        this.f29250d = null;
    }

    @Override // com.tencent.luggage.wxa.storage.WxaCriticalDataProvider
    public ht4.i0 d() {
        ht4.i0 i0VarSa = h9.sa();
        if (i0VarSa == null) {
            return null;
        }
        h21.s3 s3VarPa = h9.Pa();
        Map map = this.f29251e;
        ((HashMap) map).put(h21.p3.class, s3VarPa);
        ((HashMap) map).put(com.tencent.mm.plugin.appbrand.appcache.z9.class, h9.ga());
        ((HashMap) map).put(com.tencent.mm.plugin.appbrand.launching.a5.class, h9.Ma(com.tencent.mm.plugin.appbrand.launching.a5.class));
        ((HashMap) map).put(q11.s.class, h9.Ma(q11.s.class));
        tg0.g gVar = tg0.g.f364319g;
        gVar.getClass();
        if (!(i0VarSa instanceof sg0.u)) {
            return i0VarSa;
        }
        gVar.f364320d.x((sg0.u) i0VarSa);
        return i0VarSa;
    }

    @Override // com.tencent.luggage.wxa.storage.WxaCriticalDataProvider, android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) throws JSONException {
        kotlin.jvm.internal.o.g(uri, "uri");
        Uri uriInsert = super.insert(uri, contentValues);
        if (uriInsert != null && WxaCriticalDataProvider.f29248f.match(uri) == 5) {
            if (kotlin.jvm.internal.o.b(contentValues != null ? contentValues.getAsString("CONTENT_KEY_ACTION") : null, "ACTION_FLUSH_WXA_DEBUG_PKG_INFO")) {
                String asString = contentValues.getAsString("CONTENT_KEY_APPID");
                Integer asInteger = contentValues.getAsInteger("CONTENT_KEY_PKG_TYPE");
                int iIntValue = asInteger == null ? -1 : asInteger.intValue();
                if (!(asString == null || asString.length() == 0) && iIntValue != -1) {
                    com.tencent.mm.plugin.appbrand.task.s0 s0VarA = com.tencent.mm.plugin.appbrand.task.s0.f83978h.a();
                    kotlin.jvm.internal.o.d(asString);
                    com.tencent.luggage.sdk.processes.r.u(s0VarA, asString, iIntValue, false, 4, null);
                }
            }
        }
        return uriInsert;
    }

    @Override // sg0.u
    public void t(rg0.m0 m0Var) {
    }
}

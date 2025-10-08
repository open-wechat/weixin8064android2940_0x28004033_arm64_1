package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p5 implements lj4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc.b f172405a;

    public p5(r5 r5Var, zc.b bVar) {
        this.f172405a = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a A[Catch: Exception -> 0x002e, TRY_LEAVE, TryCatch #0 {Exception -> 0x002e, blocks: (B:6:0x001b, B:8:0x0021, B:9:0x002a), top: B:14:0x001b }] */
    @Override // lj4.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(android.os.Bundle r4) {
        /*
            r3 = this;
            java.lang.String r0 = "err_msg"
            java.lang.String r0 = r4.getString(r0)
            java.lang.String r1 = "data"
            java.lang.String r4 = r4.getString(r1)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            zc.b r2 = r3.f172405a
            if (r1 != 0) goto L19
            r4 = 0
            r2.c(r0, r4)
            goto L31
        L19:
            if (r4 == 0) goto L2a
            boolean r0 = r4.isEmpty()     // Catch: java.lang.Exception -> L2e
            if (r0 != 0) goto L2a
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L2e
            r0.<init>(r4)     // Catch: java.lang.Exception -> L2e
            r2.e(r0)     // Catch: java.lang.Exception -> L2e
            goto L31
        L2a:
            r2.a()     // Catch: java.lang.Exception -> L2e
            goto L31
        L2e:
            r2.a()
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.luggage.jsapi.p5.f(android.os.Bundle):void");
    }

    @Override // lj4.e
    public void g(Bundle bundle) {
        JSONObject jSONObject;
        String string = bundle.getString("event");
        String string2 = bundle.getString("data");
        zc.b bVar = this.f172405a;
        if (!(bVar.f443391a instanceof zc.a) || TextUtils.isEmpty(string)) {
            return;
        }
        try {
            jSONObject = new JSONObject(string2);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        ((zc.a) bVar.f443391a).getRuntime().b(string, jSONObject);
    }
}

package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.graphics.Bitmap;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class z3 implements com.tencent.mm.plugin.webview.modeltools.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f175502a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175503b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y0 f175504c;

    public z3(y0 y0Var, String str, gj4.y2 y2Var) {
        this.f175504c = y0Var;
        this.f175502a = str;
        this.f175503b = y2Var;
    }

    @Override // com.tencent.mm.plugin.webview.modeltools.s
    public void a(String str) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((str == null ? "" : str).equals(this.f175502a)) {
            HashMap map = new HashMap(1);
            map.put("cardType", str);
            this.f175504c.j5(this.f175503b, "scanLicence:fail", map);
        }
    }

    @Override // com.tencent.mm.plugin.webview.modeltools.s
    public void b(String str) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((str == null ? "" : str).equals(this.f175502a)) {
            HashMap map = new HashMap(1);
            map.put("cardType", str);
            this.f175504c.j5(this.f175503b, "scanLicence:cancel", map);
        }
    }

    @Override // com.tencent.mm.plugin.webview.modeltools.s
    public void c(String str, JSONObject jSONObject, Bitmap bitmap) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str2 = str == null ? "" : str;
        String str3 = this.f175502a;
        if (!str2.equalsIgnoreCase(str3)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "msg.params.cardType = %s, callback type = %s, mismatch!!!", str3, str);
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doScanLicence, type = %s, callback onSuccess but result is null", str);
            a(str);
        } else {
            HashMap map = new HashMap(2);
            map.put("cardType", str);
            map.put("cardInfo", jSONObject);
            this.f175504c.j5(this.f175503b, "scanLicence:ok", map);
        }
    }
}

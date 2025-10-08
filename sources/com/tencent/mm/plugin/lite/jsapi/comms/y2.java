package com.tencent.mm.plugin.lite.jsapi.comms;

import android.os.Bundle;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class y2 implements vz2.h {

    /* renamed from: a */
    public final /* synthetic */ boolean[] f135211a;

    /* renamed from: b */
    public final /* synthetic */ String f135212b;

    /* renamed from: c */
    public final /* synthetic */ boolean f135213c;

    /* renamed from: d */
    public final /* synthetic */ String[] f135214d;

    /* renamed from: e */
    public final /* synthetic */ z2 f135215e;

    public y2(z2 z2Var, boolean[] zArr, String str, boolean z16, String[] strArr) {
        this.f135215e = z2Var;
        this.f135211a = zArr;
        this.f135212b = str;
        this.f135213c = z16;
        this.f135214d = strArr;
    }

    @Override // vz2.h
    public void a() {
        synchronized (this.f135211a) {
            if (!this.f135211a[0]) {
                com.tencent.mm.sdk.platformtools.m2.s("LiteAppJsApiLogin", "geta8key fail", null);
                this.f135211a[0] = true;
                this.f135215e.f134947f.a("getA8Key fail");
            }
        }
    }

    @Override // vz2.h
    public void b(vz2.g gVar) {
        Bundle extraData;
        synchronized (this.f135211a) {
            if (!this.f135211a[0]) {
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiLogin", "geta8key:" + this.f135212b, null);
                this.f135211a[0] = true;
                String str = this.f135212b;
                if (str != null && com.tencent.mm.plugin.lite.w.f135846n.contains(str)) {
                    gVar.f387505c.put("referer", "https://game.weixin.qq.com/");
                }
                LiteAppCenter.ILiteAppUICallback uICallback = LiteAppCenter.getUICallback(this.f135215e.f134946e.f335423a);
                if (uICallback != null && (extraData = uICallback.getExtraData()) != null) {
                    extraData.putInt("sessionId", gVar.f387504b);
                }
                LiteAppCenter.setAuthInfo(this.f135212b, gVar.f387503a, gVar.f387505c, gVar.f387506d, this.f135213c);
                com.tencent.mm.plugin.lite.storage.e eVar = new com.tencent.mm.plugin.lite.storage.e();
                eVar.field_host = this.f135214d[0];
                JSONObject jSONObject = new JSONObject();
                Map map = gVar.f387506d;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        try {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        } catch (JSONException unused) {
                        }
                    }
                }
                eVar.field_param = gVar.f387503a;
                eVar.field_paramMap = jSONObject.toString();
                eVar.field_updateTime = System.currentTimeMillis() / 1000;
                eVar.field_headerMap = new JSONObject(gVar.f387505c).toString();
                com.tencent.mm.plugin.lite.logic.z0.r().R(eVar);
                this.f135215e.f134947f.d(jSONObject, false);
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiLogin", "geta8key success", null);
            }
        }
    }
}

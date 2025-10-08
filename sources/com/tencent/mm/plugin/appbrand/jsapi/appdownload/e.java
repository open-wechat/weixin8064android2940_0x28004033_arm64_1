package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e implements com.tencent.mm.plugin.appbrand.ipc.i0 {

    /* renamed from: a */
    public final /* synthetic */ t8 f74488a;

    /* renamed from: b */
    public final /* synthetic */ i f74489b;

    public e(i iVar, t8 t8Var) {
        this.f74489b = iVar;
        this.f74488a = t8Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.i0
    public void a(Object obj) throws JSONException {
        if (obj instanceof AppBrandDownloadState) {
            AppBrandDownloadState appBrandDownloadState = (AppBrandDownloadState) obj;
            t8 t8Var = this.f74488a;
            if (t8Var != null) {
                i iVar = this.f74489b;
                iVar.u(t8Var);
                appBrandDownloadState.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("state", appBrandDownloadState.f74321d);
                    jSONObject.put("downloadId", appBrandDownloadState.f74322e);
                    jSONObject.put("appId", appBrandDownloadState.f74323f);
                    jSONObject.put("progress", appBrandDownloadState.f74324g);
                    jSONObject.put("taskSize", appBrandDownloadState.f74325h);
                    jSONObject.put("progressFloat", appBrandDownloadState.f74326i);
                } catch (JSONException e16) {
                    m2.e("MicroMsg.AppbrandDownloadState", "toJsonObject: " + e16.getMessage(), null);
                }
                iVar.f76779f = jSONObject.toString();
                iVar.m();
            }
        }
    }
}

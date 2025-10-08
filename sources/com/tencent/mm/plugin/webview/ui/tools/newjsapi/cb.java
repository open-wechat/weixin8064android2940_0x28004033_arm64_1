package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class cb extends ya {

    /* renamed from: c, reason: collision with root package name */
    public final String f175923c;

    /* renamed from: d, reason: collision with root package name */
    public final String f175924d;

    /* renamed from: e, reason: collision with root package name */
    public final String f175925e;

    /* renamed from: f, reason: collision with root package name */
    public final String f175926f;

    /* renamed from: g, reason: collision with root package name */
    public final String f175927g;

    public cb(String str) {
        super(str);
        try {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                this.f176535a = true;
            }
            JSONObject jSONObject = str != null ? new JSONObject(str) : null;
            if (jSONObject != null) {
                this.f175923c = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                this.f175924d = jSONObject.optString("link");
                this.f175925e = jSONObject.optString("desc");
                this.f175926f = jSONObject.optString("img_url");
                this.f175927g = jSONObject.optString("appId");
            }
        } catch (RuntimeException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareCustomContent", "FixedShareData: RuntimeException, e = " + e16.getMessage(), null);
            this.f176536b = true;
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareCustomContent", "FixedShareData: JSONException, e = " + e17.getMessage(), null);
            this.f176536b = true;
        }
    }

    public boolean a() {
        if (this.f176535a) {
            return (this.f176536b || com.tencent.mm.sdk.platformtools.x8.K0(this.f175923c) || com.tencent.mm.sdk.platformtools.x8.K0(this.f175924d) || com.tencent.mm.sdk.platformtools.x8.K0(this.f175926f)) ? false : true;
        }
        return true;
    }
}

package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class bb extends ya {

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f175899c;

    public bb(String str) {
        super(str);
        this.f175899c = new ArrayList();
        try {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                this.f176535a = true;
            }
            JSONArray jSONArray = str != null ? new JSONArray(str) : null;
            if (jSONArray != null) {
                ys4.c.d(jSONArray, new za(this));
            }
        } catch (RuntimeException e16) {
            this.f176536b = true;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareCustomContent", "CustomData: RuntimeException, e = " + e16.getMessage(), null);
        } catch (JSONException e17) {
            this.f176536b = true;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareCustomContent", "CustomData: JSONException, e = " + e17.getMessage(), null);
        }
    }

    public boolean a() {
        if (!this.f176535a) {
            return true;
        }
        if (this.f176536b) {
            return false;
        }
        for (ab abVar : this.f175899c) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(abVar.f175874a) || com.tencent.mm.sdk.platformtools.x8.K0(abVar.f175876c) || abVar.f175877d == null) {
                return false;
            }
        }
        return true;
    }
}

package com.tencent.mm.plugin.game.luggage.liteapp;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.e;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import qv2.p;

/* loaded from: classes.dex */
public class LiteLuggageGameJsRuntimeImpl extends p {
    private static final String TAG = "LiteLuggageGameJsRuntimeImpl";
    e mCallbackHandler;

    public LiteLuggageGameJsRuntimeImpl(Context context) {
        super(context);
    }

    @Override // qv2.p, vc.p
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObjectOptJSONObject2 = new JSONObject(str).optJSONObject("data");
            new JSONObject();
            if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("data")) == null) {
                return;
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            HashMap map = new HashMap();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject.get(next));
            }
            this.mCallbackHandler.c(String.valueOf(jSONObjectOptJSONObject2.optLong("liteCallbackId", 0L)), jSONObjectOptJSONObject2.optString("error", ""), map);
        } catch (JSONException e16) {
            m2.n(TAG, e16, "JSONException", new Object[0]);
        }
    }

    public LiteLuggageGameJsRuntimeImpl(Context context, e eVar) {
        super(context);
        this.mCallbackHandler = eVar;
    }
}

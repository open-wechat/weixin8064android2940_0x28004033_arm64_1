package com.tencent.xweb;

import android.content.SharedPreferences;
import android.os.Bundle;
import gg5.w3;
import gg5.x3;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class s1 {
    public static void a(boolean z16, int i16, int i17, HashMap map) {
        w3.f("XWebAudioHAid", "initAudioHAidConfig, enable: " + z16 + ", haidType: " + i16 + ", haidDevice: " + i17);
        SharedPreferences sharedPreferencesA = x3.a("xweb_audio_haid_config", false);
        if (sharedPreferencesA == null) {
            w3.c("XWebAudioHAid", "initAudioHAidConfig, sharedPreferences is null");
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.putBoolean("audio_haid_enable", z16);
        editorEdit.putInt("audio_haid_type", i16);
        editorEdit.putInt("audio_haid_device", i17);
        if (map != null) {
            editorEdit.putString("audio_haid_extras", new JSONObject(map).toString());
        } else {
            editorEdit.putString("audio_haid_extras", "{}");
        }
        editorEdit.commit();
    }

    public static void b(boolean z16, int i16, int i17, HashMap map) {
        if (!z16) {
            w3.c("XWebAudioHAid", "setAudioHAidConfig disabled.");
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enable", z16);
            jSONObject.put("haidType", i16);
            jSONObject.put("haidDevice", i17);
            if (map != null && !map.isEmpty()) {
                w3.b("XWebAudioHAid", "setAudioHAidConfig, extraParams: " + map);
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                }
            }
        } catch (JSONException e16) {
            w3.d("XWebAudioHAid", "setAudioHAidConfig, JSON creation error:", e16);
        }
        String string = jSONObject.toString();
        w3.f("XWebAudioHAid", "setAudioHAidConfig, configString: " + string);
        if (!WebView.f204181q) {
            w3.f("XWebAudioHAid", "setAudioHAidConfig, may not have finished initializing.");
            Bundle bundle = XWalkEnvironment.f321778l;
            synchronized (bundle) {
                bundle.putString("audioHAidConfig", string);
            }
            return;
        }
        try {
            if (WebView.K0()) {
                p2.c("audio-haid-config", string);
            } else {
                w3.f("XWebAudioHAid", "setAudioHAidConfig, Sys webview only need update ProfileStore.");
            }
        } catch (Exception e17) {
            w3.d("XWebAudioHAid", "setAudioHAidConfig, XWeb error:", e17);
        }
    }
}

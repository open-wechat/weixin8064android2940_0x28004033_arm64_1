package com.tencent.live.utils;

import com.tencent.live2.V2TXLivePlayer;
import com.tencent.live2.V2TXLivePremier;
import com.tencent.live2.V2TXLivePusher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class Logger {
    private static final String KEY_API = "api";
    private static final String KEY_LEVEL = "level";
    private static final String KEY_MESSAGE = "message";
    private static final String KEY_PARAMS = "params";
    private static final String KEY_PRINT_LOG = "printLog";
    private static final String LOG_PREFIX = "[Flutter]";

    private static JSONObject createLogJson(int i16, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("level", i16);
        jSONObject.put("message", "[Flutter] " + str);
        return jSONObject;
    }

    public static void playerPrint(V2TXLivePlayer v2TXLivePlayer, int i16, String str) {
        if (v2TXLivePlayer == null) {
            return;
        }
        try {
            v2TXLivePlayer.setProperty(KEY_PRINT_LOG, createLogJson(i16, str).toString());
        } catch (Exception unused) {
        }
    }

    public static void premierPrint(int i16, String str) throws JSONException {
        try {
            JSONObject jSONObjectCreateLogJson = createLogJson(i16, str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("api", KEY_PRINT_LOG);
            jSONObject.put(KEY_PARAMS, jSONObjectCreateLogJson);
            V2TXLivePremier.callExperimentalAPI(jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    public static void pusherPrint(V2TXLivePusher v2TXLivePusher, int i16, String str) {
        if (v2TXLivePusher == null) {
            return;
        }
        try {
            v2TXLivePusher.setProperty(KEY_PRINT_LOG, createLogJson(i16, str).toString());
        } catch (Exception unused) {
        }
    }
}

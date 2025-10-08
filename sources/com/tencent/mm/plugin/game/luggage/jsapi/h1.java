package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.media.AudioManager;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f131242d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131243e;

    /* renamed from: f */
    public final /* synthetic */ j1 f131244f;

    public h1(Context context, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var, j1 j1Var) {
        this.f131242d = context;
        this.f131243e = q5Var;
        this.f131244f = j1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Object systemService = this.f131242d.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        int streamVolume = audioManager.getStreamVolume(3);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", Float.valueOf(streamVolume / streamMaxVolume));
        this.f131243e.a(null, jSONObject);
        this.f131244f.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("handleDeviceInfo", "getVolume, maxVolume=" + streamMaxVolume + ", volume=" + streamVolume, null);
    }
}

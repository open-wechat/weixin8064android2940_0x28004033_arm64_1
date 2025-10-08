package com.tencent.mm.ui;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class uj {
    public uj(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("style", oa.b.MEDIUM);
        return b(jSONObject.toString());
    }

    public final boolean b(String str) throws JSONException {
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchUtils", "vibrateShort , type = " + str, null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("vibrator");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            Vibrator vibrator = (Vibrator) systemService;
            Object obj = jSONObject.get("style");
            char c16 = kotlin.jvm.internal.o.b(obj, "light") ? (char) 1 : kotlin.jvm.internal.o.b(obj, oa.b.MEDIUM) ? (char) 2 : kotlin.jvm.internal.o.b(obj, "heavy") ? (char) 3 : '\uffff';
            long j16 = 50;
            if ('\ufffe' == c16) {
                vibrator.vibrate(50L);
                return true;
            }
            if ('\uffff' == c16) {
                vibrator.vibrate(50L);
                return true;
            }
            if (Build.VERSION.SDK_INT < 26 || !vibrator.hasAmplitudeControl()) {
                vibrator.vibrate(50L);
            } else {
                if (c16 == 1) {
                    i16 = 128;
                    j16 = 15;
                } else if (c16 == 2) {
                    i16 = 192;
                } else if (c16 == 3) {
                    i16 = 255;
                    j16 = 85;
                } else {
                    i16 = -1;
                }
                if (-1 == i16) {
                    vibrator.vibrate(j16);
                } else {
                    vibrator.vibrate(VibrationEffect.createOneShot(j16, i16));
                }
            }
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.WebSearchUtils", e16, x61.a1.NAME, new Object[0]);
            return false;
        }
    }
}

package com.tenpay.android.wechat;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import android.text.TextUtils;

/* loaded from: classes12.dex */
public class TenpayTTSUtil {
    private static boolean sEnabled = true;
    private static TextToSpeech sTts;

    public static void checkInit(Context context) {
        if (sTts == null) {
            sTts = new TextToSpeech(context.getApplicationContext(), null);
        }
    }

    public static void destroy() {
        TextToSpeech textToSpeech = sTts;
        if (textToSpeech != null) {
            textToSpeech.stop();
            sTts.shutdown();
            sTts = null;
        }
    }

    public static void init(Context context) {
        if (sTts == null) {
            sTts = new TextToSpeech(context.getApplicationContext(), null);
        }
    }

    public static void setEnabled(boolean z16) {
        sEnabled = z16;
    }

    public static void speak(String str) {
        if (!sEnabled || sTts == null || TextUtils.isEmpty(str)) {
            return;
        }
        sTts.speak(str, 0, null, "UtteranceId");
    }

    public static void stop() {
        TextToSpeech textToSpeech = sTts;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
    }

    public static void speak(CharSequence charSequence) {
        if (!sEnabled || sTts == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        sTts.speak(charSequence.toString(), 1, null);
    }
}

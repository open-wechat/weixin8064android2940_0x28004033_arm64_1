package com.tencent.mm.ui.tools;

import android.media.AudioManager;
import android.speech.tts.TextToSpeech;

/* loaded from: classes13.dex */
public abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    public static TextToSpeech f197156a;

    /* renamed from: b, reason: collision with root package name */
    public static AudioManager f197157b;

    public static synchronized void a() {
        TextToSpeech textToSpeech = f197156a;
        if (textToSpeech != null) {
            textToSpeech.setOnUtteranceProgressListener(null);
            f197156a.stop();
            f197156a.shutdown();
            f197156a = null;
        }
        AudioManager audioManager = f197157b;
        if (audioManager != null) {
            audioManager.setSpeakerphoneOn(true);
            f197157b.setMode(0);
        }
    }
}

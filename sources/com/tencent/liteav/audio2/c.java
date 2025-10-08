package com.tencent.liteav.audio2;

import android.media.AudioManager;
import android.media.AudioPlaybackConfiguration;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.util.List;

/* loaded from: classes11.dex */
public final class c extends AudioManager.AudioPlaybackCallback {

    /* renamed from: a */
    volatile a f27784a;

    public interface a {
        void a();
    }

    public c() {
        AudioManager audioManager;
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 26 && (audioManager = (AudioManager) ContextUtils.getApplicationContext().getSystemService("audio")) != null) {
            try {
                audioManager.registerAudioPlaybackCallback(this, null);
                Log.i("LiteavAudioPlaybackCallback", "register audio playback callback", new Object[0]);
            } catch (Throwable th6) {
                Log.e("LiteavAudioPlaybackCallback", "register audio playback callback exception " + th6.getMessage(), new Object[0]);
            }
        }
    }

    @Override // android.media.AudioManager.AudioPlaybackCallback
    public final void onPlaybackConfigChanged(List<AudioPlaybackConfiguration> list) {
        a aVar = this.f27784a;
        if (aVar == null) {
            return;
        }
        aVar.a();
    }
}

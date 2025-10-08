package cf1;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.a3;
import rd5.t0;

/* loaded from: classes13.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static volatile AudioDeviceInfo f23315a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile int f23316b;

    static {
        AudioManager audioManager = (AudioManager) a3.f181960a.getSystemService(AudioManager.class);
        b bVar = b.f23304a;
        c cVar = c.f23308a;
        rd5.f fVarO = ((t0) t0.f344539d).o("audio_device_manager");
        f23315a = audioManager.getCommunicationDevice();
        audioManager.addOnCommunicationDeviceChangedListener(fVarO, bVar);
        f23316b = audioManager.getMode();
        audioManager.addOnModeChangedListener(fVarO, cVar);
    }
}

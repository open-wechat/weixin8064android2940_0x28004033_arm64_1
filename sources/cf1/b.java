package cf1;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;

/* loaded from: classes13.dex */
public final class b implements AudioManager.OnCommunicationDeviceChangedListener {

    /* renamed from: a */
    public static final b f23304a = new b();

    @Override // android.media.AudioManager.OnCommunicationDeviceChangedListener
    public final void onCommunicationDeviceChanged(AudioDeviceInfo audioDeviceInfo) {
        AudioDeviceInfo audioDeviceInfo2 = d.f23315a;
        d.f23315a = audioDeviceInfo;
    }
}

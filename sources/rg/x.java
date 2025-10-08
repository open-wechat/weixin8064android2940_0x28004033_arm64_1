package rg;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* loaded from: classes9.dex */
public final class x extends AudioDeviceCallback {
    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesAdded(AudioDeviceInfo[] addedDevices) {
        kotlin.jvm.internal.o.g(addedDevices, "addedDevices");
        super.onAudioDevicesAdded(addedDevices);
    }
}

package cf1;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;

/* loaded from: classes13.dex */
public final class c implements AudioManager.OnModeChangedListener {

    /* renamed from: a */
    public static final c f23308a = new c();

    @Override // android.media.AudioManager.OnModeChangedListener
    public final void onModeChanged(int i16) {
        AudioDeviceInfo audioDeviceInfo = d.f23315a;
        d.f23316b = i16;
    }
}

package i74;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import com.tencent.mm.plugin.ting.audiopush.TingAudioPushConfigLogic;

/* loaded from: classes9.dex */
public final class i extends AudioDeviceCallback {

    /* renamed from: a */
    public final /* synthetic */ TingAudioPushConfigLogic f268105a;

    public i(TingAudioPushConfigLogic tingAudioPushConfigLogic) {
        this.f268105a = tingAudioPushConfigLogic;
    }

    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        super.onAudioDevicesAdded(audioDeviceInfoArr);
        TingAudioPushConfigLogic tingAudioPushConfigLogic = this.f268105a;
        kotlinx.coroutines.l.d(tingAudioPushConfigLogic.K, null, null, new h(tingAudioPushConfigLogic, audioDeviceInfoArr, null), 3, null);
    }
}

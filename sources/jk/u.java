package jk;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;

/* loaded from: classes12.dex */
public final class u implements AudioManager.OnCommunicationDeviceChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f280480a;

    public u(w wVar) {
        this.f280480a = wVar;
    }

    @Override // android.media.AudioManager.OnCommunicationDeviceChangedListener
    public final void onCommunicationDeviceChanged(AudioDeviceInfo audioDeviceInfo) {
        w wVar = this.f280480a;
        kotlinx.coroutines.l.d(wVar.f280491h, null, null, new t(wVar, audioDeviceInfo, null), 3, null);
    }
}

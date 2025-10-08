package jk;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes13.dex */
public final class r extends AudioDeviceCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f280471a;

    public r(w wVar) {
        this.f280471a = wVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011d  */
    @Override // android.media.AudioDeviceCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAudioDevicesAdded(android.media.AudioDeviceInfo[] r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jk.r.onAudioDevicesAdded(android.media.AudioDeviceInfo[]):void");
    }

    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        o oVar;
        super.onAudioDevicesRemoved(audioDeviceInfoArr);
        w wVar = this.f280471a;
        if (audioDeviceInfoArr != null) {
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                m2.j("MicroMsg.LEAudioProfile", "onAudioDevicesRemoved device is " + audioDeviceInfo.getAddress() + " and " + ((Object) audioDeviceInfo.getProductName()), null);
                if ((audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 26) && (oVar = wVar.f280486c) != null) {
                    ((g) oVar).Ta(4, audioDeviceInfo.getProductName().toString());
                }
                if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 22 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4) {
                    wVar.f280432a = null;
                    o oVar2 = wVar.f280486c;
                    if (oVar2 != null) {
                        ((g) oVar2).Ta(3, audioDeviceInfo.getProductName().toString());
                    }
                }
            }
        }
        q2 q2Var = wVar.f280490g;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        wVar.f280489f = Boolean.TRUE;
        wVar.l(new AudioDeviceInfo[0]);
    }
}

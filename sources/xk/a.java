package xk;

import android.media.AudioTrack;
import com.tencent.mm.sdk.platformtools.m2;
import nf1.f;
import sn.e;
import vn.c;
import vn.v1;

/* loaded from: classes13.dex */
public abstract class a {
    public static AudioTrack a(boolean z16, int i16, int i17, int i18, int i19) {
        int i26;
        int i27;
        int i28 = z16 ? 3 : 0;
        if (f.aa().k() || f.ma()) {
            i28 = 3;
        }
        c cVar = v1.f384935c;
        if (cVar.f384701a) {
            cVar.c();
            if (z16 && (i27 = cVar.E) > -1) {
                i28 = i27;
            } else if (!z16 && (i26 = cVar.F) > -1) {
                i28 = i26;
            }
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i16, i17, i18);
        m2.j("AudioDeviceFactory", "speakerOn: %b, type: %d, sampleRate: %d, channelConfig: %d, PlayBufSize: %d, bufTimes: %d", Boolean.valueOf(z16), Integer.valueOf(i28), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(minBufferSize), Integer.valueOf(i19));
        int i29 = minBufferSize * i19;
        e eVar = new e(i28, i16, i17, i18, i29, 1);
        if (eVar.getState() == 0) {
            eVar.release();
            m2.j("AudioDeviceFactory", "reconstruct AudioTrack", null);
            eVar = new e(i28 == 0 ? 3 : 0, i16, i17, i18, i29, 1);
        }
        m2.j("AudioDeviceFactory", "AudioTrack state: " + eVar.getState(), null);
        return eVar;
    }
}

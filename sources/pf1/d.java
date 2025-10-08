package pf1;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.m2;
import eo.h;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f326874a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f326875b;

    public final boolean a(AudioManager audioManager) {
        o.g(audioManager, "audioManager");
        boolean zIsWiredHeadsetOn = audioManager.isWiredHeadsetOn();
        if (zIsWiredHeadsetOn || !h.c(23)) {
            return zIsWiredHeadsetOn;
        }
        if (h.c(23)) {
            AudioDeviceInfo[] devices = audioManager.getDevices(3);
            StringBuilder sb6 = new StringBuilder(128);
            sb6.append("isWireHeadsetPluggedNew, deviceInfo type: ");
            o.d(devices);
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                sb6.append(audioDeviceInfo.getType());
                sb6.append(',');
                if (audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 11) {
                    m2.j("MicroMsg.HeadSetPlugUtil", sb6.toString(), null);
                    return true;
                }
            }
            m2.j("MicroMsg.HeadSetPlugUtil", sb6.toString(), null);
        }
        return false;
    }
}

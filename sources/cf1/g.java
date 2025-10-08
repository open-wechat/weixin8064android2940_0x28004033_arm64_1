package cf1;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import rd5.t0;

/* loaded from: classes13.dex */
public abstract class g {

    /* renamed from: a */
    public static final oh5.g f23324a = oh5.h.a(e.f23320d);

    /* renamed from: b */
    public static final oh5.g f23325b = oh5.h.a(f.f23322d);

    public static final boolean a(AudioManager audioManager) {
        kotlin.jvm.internal.o.g(audioManager, "<this>");
        if (!((Boolean) ((oh5.n) f23325b).getValue()).booleanValue()) {
            if (Build.VERSION.SDK_INT < 31) {
                return audioManager.isBluetoothScoOn();
            }
            AudioDeviceInfo audioDeviceInfo = d.f23315a;
            AudioDeviceInfo audioDeviceInfo2 = d.f23315a;
            return audioDeviceInfo2 != null && audioDeviceInfo2.getType() == 7;
        }
        ef1.o oVar = ef1.e.f220820e.a().f220822a;
        Boolean bool = oVar.f220837c;
        if (bool != null) {
            bool.booleanValue();
            ((t0) t0.f344539d).h(new ef1.h(oVar), oVar.f220835a);
            return bool.booleanValue();
        }
        AudioManager audioManager2 = oVar.f220841g;
        kotlin.jvm.internal.o.g(audioManager2, "audioManager");
        boolean zIsBluetoothScoOn = audioManager2.isBluetoothScoOn();
        oVar.f220837c = Boolean.valueOf(zIsBluetoothScoOn);
        return zIsBluetoothScoOn;
    }

    public static final boolean b(AudioManager audioManager) {
        kotlin.jvm.internal.o.g(audioManager, "<this>");
        if (!((Boolean) ((oh5.n) f23325b).getValue()).booleanValue()) {
            if (Build.VERSION.SDK_INT < 31) {
                return audioManager.isSpeakerphoneOn();
            }
            AudioDeviceInfo audioDeviceInfo = d.f23315a;
            AudioDeviceInfo audioDeviceInfo2 = d.f23315a;
            return audioDeviceInfo2 != null && audioDeviceInfo2.getType() == 2;
        }
        ef1.o oVar = ef1.e.f220820e.a().f220822a;
        Boolean bool = oVar.f220836b;
        if (bool != null) {
            bool.booleanValue();
            ((t0) t0.f344539d).h(new ef1.j(oVar), oVar.f220835a);
            return bool.booleanValue();
        }
        AudioManager audioManager2 = oVar.f220841g;
        kotlin.jvm.internal.o.g(audioManager2, "audioManager");
        boolean zIsSpeakerphoneOn = audioManager2.isSpeakerphoneOn();
        oVar.f220836b = Boolean.valueOf(zIsSpeakerphoneOn);
        return zIsSpeakerphoneOn;
    }
}

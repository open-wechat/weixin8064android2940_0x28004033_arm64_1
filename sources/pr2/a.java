package pr2;

import com.tencent.pigeon.flutter_voip.AudioDevice;

/* loaded from: classes12.dex */
public abstract /* synthetic */ class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f330190a;

    static {
        int[] iArr = new int[AudioDevice.values().length];
        try {
            iArr[AudioDevice.BLUETOOTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AudioDevice.HEADSET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AudioDevice.EARPIECE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AudioDevice.SPEAKER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f330190a = iArr;
    }
}

package d8;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Arrays;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: c, reason: collision with root package name */
    public static final d f208712c = new d(new int[]{2}, 2);

    /* renamed from: a, reason: collision with root package name */
    public final int[] f208713a;

    /* renamed from: b, reason: collision with root package name */
    public final int f208714b;

    public d(int[] iArr, int i16) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f208713a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f208713a = new int[0];
        }
        this.f208714b = i16;
    }

    public static d a(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        return (intentRegisterReceiver == null || intentRegisterReceiver.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f208712c : new d(intentRegisterReceiver.getIntArrayExtra("android.media.extra.ENCODINGS"), intentRegisterReceiver.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 0));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Arrays.equals(this.f208713a, dVar.f208713a) && this.f208714b == dVar.f208714b;
    }

    public int hashCode() {
        return this.f208714b + (Arrays.hashCode(this.f208713a) * 31);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f208714b + ", supportedEncodings=" + Arrays.toString(this.f208713a) + "]";
    }
}

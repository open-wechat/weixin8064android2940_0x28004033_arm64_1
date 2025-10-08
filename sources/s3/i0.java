package s3;

import android.media.AudioAttributes;

/* loaded from: classes11.dex */
public abstract class i0 {
    public static AudioAttributes a(AudioAttributes.Builder builder) {
        return builder.build();
    }

    public static AudioAttributes.Builder b() {
        return new AudioAttributes.Builder();
    }

    public static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i16) {
        return builder.setContentType(i16);
    }

    public static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i16) {
        return builder.setLegacyStreamType(i16);
    }

    public static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i16) {
        return builder.setUsage(i16);
    }
}

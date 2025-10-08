package eo;

import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;

/* loaded from: classes8.dex */
public abstract class g0 {
    public static int a(int i16) {
        return (Build.VERSION.SDK_INT >= 31 || ExifInterface.LATITUDE_SOUTH.equalsIgnoreCase(Build.VERSION.CODENAME)) ? i16 | 67108864 : i16;
    }

    public static int b(int i16) {
        return (Build.VERSION.SDK_INT >= 31 || ExifInterface.LATITUDE_SOUTH.equalsIgnoreCase(Build.VERSION.CODENAME)) ? i16 | TPMediaCodecProfileLevel.HEVCHighTierLevel62 : i16;
    }
}

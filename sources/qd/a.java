package qd;

import android.graphics.BitmapFactory;
import androidx.exifinterface.media.ExifInterface;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes6.dex */
public abstract class a {
    public static int a(String str) throws IOException {
        int attributeInt;
        if (!w6.k(str)) {
            m2.e("Luggage.ImageInfoUtils", "getExifOrientation err ", null);
            return 0;
        }
        try {
            InputStream inputStreamF = w6.F(str);
            if (inputStreamF == null) {
                attributeInt = 0;
            } else {
                try {
                    attributeInt = new ExifInterface(inputStreamF).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
                } catch (Error | Exception unused) {
                } catch (Throwable th6) {
                    if (inputStreamF != null) {
                        try {
                            inputStreamF.close();
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                    }
                    throw th6;
                }
            }
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return attributeInt;
        } catch (Exception e16) {
            m2.e("Luggage.ImageInfoUtils", "getExifOrientation, path = %s, e = %s", str, e16);
            return 0;
        }
    }

    public static String b(int i16) {
        switch (i16) {
            case 2:
                return "up-mirrored";
            case 3:
                return "down";
            case 4:
                return "down-mirrored";
            case 5:
                return "left-mirrored";
            case 6:
                return "right";
            case 7:
                return "right-mirrored";
            case 8:
                return "left";
            default:
                return "up";
        }
    }

    public static String c(BitmapFactory.Options options) {
        String str;
        if (options == null || (str = options.outMimeType) == null) {
            return Platform.UNKNOWN;
        }
        String lowerCase = str.toLowerCase();
        return (lowerCase.indexOf("jpg") < 0 && lowerCase.indexOf("jpeg") < 0) ? lowerCase.indexOf("png") >= 0 ? "png" : lowerCase.indexOf("gif") >= 0 ? "gif" : Platform.UNKNOWN : "jpeg";
    }

    public static boolean d(BitmapFactory.Options options) {
        String str;
        if (options == null || (str = options.outMimeType) == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.indexOf("jpg") >= 0 || lowerCase.indexOf("jpeg") >= 0;
    }
}

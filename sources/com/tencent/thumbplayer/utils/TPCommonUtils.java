package com.tencent.thumbplayer.utils;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigDecimal;
import java.security.MessageDigest;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.xml.parsers.DocumentBuilderFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* loaded from: classes10.dex */
public class TPCommonUtils {
    private static final String TAG = "TPCommonUtils";

    public static void assertTrue(boolean z16, String str) {
        if (!z16) {
            throw new IllegalArgumentException(str);
        }
    }

    public static String getMd5(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes(rv.f32703b));
            StringBuilder sb6 = new StringBuilder(40);
            for (byte b16 : bArrDigest) {
                int i16 = b16 & 255;
                if ((i16 >> 4) == 0) {
                    sb6.append("0");
                    sb6.append(Integer.toHexString(i16));
                } else {
                    sb6.append(Integer.toHexString(i16));
                }
            }
            return sb6.toString();
        } catch (Exception e16) {
            TPLogUtil.e(TAG, e16.toString());
            return null;
        }
    }

    public static boolean isEmpty(Collection<? extends Object> collection) {
        return collection == null || collection.size() <= 0;
    }

    public static boolean isNumeric(String str) {
        try {
            return Pattern.compile("-?[0-9]+(\\.[0-9]+)?").matcher(new BigDecimal(str).toString()).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return str.split(":")[0].matches("^((https|http|ftp|rtsp|mms)?)");
        } catch (PatternSyntaxException unused) {
            return false;
        }
    }

    public static boolean isXmlDocument(String str) throws SAXException, IOException {
        try {
            if (TextUtils.isEmpty(str) || !str.contains("<?xml")) {
                return false;
            }
            DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(str)));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static double optDouble(String str, double d16) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Double.parseDouble(str);
            } catch (NumberFormatException e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
        return d16;
    }

    public static float optFloat(String str, int i16) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Float.parseFloat(str);
            } catch (NumberFormatException e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
        return i16;
    }

    public static int optInt(String str, int i16) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
        return i16;
    }

    public static long optLong(String str, long j16) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
        return j16;
    }

    public static void requireNotNull(Object obj, String str) {
        if (obj == null) {
            if (TextUtils.isEmpty(str)) {
                str = "this argument should not be null!";
            }
            throw new IllegalArgumentException(str);
        }
    }

    public static boolean isEmpty(Map<? extends Object, ? extends Object> map) {
        return map == null || map.size() <= 0;
    }
}

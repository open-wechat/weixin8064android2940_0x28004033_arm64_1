package com.tencent.mapsdk.internal;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.tencent.map.lib.models.AccessibleTouchItem;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class hr {

    /* renamed from: a, reason: collision with root package name */
    private static SimpleDateFormat f31278a = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS");

    public static boolean a(String str) {
        return str == null || str.trim().length() == 0;
    }

    private static boolean b(String str, String str2) {
        return (str2 == null || str == null || str2.indexOf(str) != 0) ? false : true;
    }

    public static String c(String str) {
        return str == null ? "" : str;
    }

    private static String d(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLEncoder.encode(str, ProtocolPackage.ServerEncoding);
        } catch (Exception unused) {
            return "";
        }
    }

    private static String e(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLDecoder.decode(str, ProtocolPackage.ServerEncoding);
        } catch (Exception unused) {
            return "";
        }
    }

    private static String f(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLEncoder.encode(str, "gbk");
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    private static boolean g(String str) {
        if (a(str)) {
            return false;
        }
        return str.equals(AccessibleTouchItem.MY_LOCATION_PREFIX) || str.equals("\u5f53\u524d\u4f4d\u7f6e") || str.equals("\u6211\u5728\u54ea") || str.equals("\u6211\u5728\u54ea\u513f") || str.equals("\u6211\u5728\u7684\u4f4d\u7f6e") || str.equals("\u6211\u7684\u4f4d\u7f6e\u5728\u54ea") || str.equals("\u6211\u7684\u4f4d\u7f6e\u5728\u54ea\u513f");
    }

    private static boolean h(String str) {
        try {
            return Pattern.compile("[0-9]*").matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    private static String i(String str) {
        if (a(str)) {
            return str;
        }
        try {
            URI uri = new URI(str);
            String[] strArrSplit = uri.getQuery().split("&");
            Arrays.sort(strArrSplit);
            StringBuilder sb6 = new StringBuilder();
            for (String str2 : strArrSplit) {
                sb6.append(str2);
            }
            return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), sb6.toString(), uri.getFragment()).toString();
        } catch (URISyntaxException unused) {
            return str;
        }
    }

    private static int j(String str) {
        int i16 = 0;
        int i17 = 0;
        while (i16 < str.length()) {
            int i18 = i16 + 1;
            i17 = str.substring(i16, i18).matches("[\u4e00-\u9fa5]") ? i17 + 1 : (int) (i17 + 0.5d);
            i16 = i18;
        }
        return i17;
    }

    private static CharSequence a(String[] strArr, int[] iArr) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i16 = 0; i16 < strArr.length; i16++) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strArr[i16]);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(iArr[i16]), 0, spannableStringBuilder2.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    public static String b(String str) {
        int iLastIndexOf;
        return (!a(str) && (iLastIndexOf = str.lastIndexOf(".")) > 0) ? str.substring(0, iLastIndexOf) : str;
    }

    private static boolean c(String str, String str2) {
        if (str2 == null || str == null) {
            return false;
        }
        return str2.contains(str);
    }

    private static int d(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int i16 = 0;
        while (true) {
            if (i16 >= (strArrSplit.length > strArrSplit2.length ? strArrSplit2.length : strArrSplit.length)) {
                if (strArrSplit.length != strArrSplit2.length) {
                    return strArrSplit.length - strArrSplit2.length;
                }
                return 0;
            }
            int iIntValue = Integer.valueOf(strArrSplit[i16]).intValue() - Integer.valueOf(strArrSplit2[i16]).intValue();
            if (iIntValue != 0) {
                return iIntValue;
            }
            i16++;
        }
    }

    public static String a(byte[] bArr, String str) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    private static String a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder(256);
        for (byte b16 : bArr) {
            String hexString = Integer.toHexString(b16 & 255);
            if (hexString.length() < 2) {
                sb6.append(0);
            }
            sb6.append(hexString);
        }
        return sb6.toString();
    }

    private static String a(long j16) {
        return f31278a.format(Long.valueOf(j16));
    }

    public static boolean a(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 != null) {
            return str2.equals(str);
        }
        return false;
    }

    private static String a(Collection<String> collection, String str) {
        if (collection == null || collection.isEmpty() || str == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        for (String str2 : collection) {
            if (i16 == collection.size() - 1) {
                sb6.append(str2);
            } else {
                sb6.append(str2);
                sb6.append(str);
            }
            i16++;
        }
        return sb6.toString();
    }
}

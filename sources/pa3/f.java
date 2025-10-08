package pa3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iv0.r;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f326166a = {"#", "?", "&"};

    /* renamed from: b, reason: collision with root package name */
    public static String f326167b = null;

    /* renamed from: c, reason: collision with root package name */
    public static String f326168c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f326169d = Pattern.compile("songid=([0-9]+)");

    public static boolean a(String str, boolean z16, PString pString) throws JSONException {
        String str2 = new String(k(str));
        int iIndexOf = str2.indexOf("{");
        if (iIndexOf != -1) {
            str2 = str2.substring(iIndexOf);
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String string = jSONObject.getString("song_WapLiveURL");
            String string2 = jSONObject.getString("song_WifiURL");
            if (z16) {
                string = string2;
            }
            pString.value = string;
            return true;
        } catch (Exception e16) {
            pString.value = str;
            m2.n("MicroMsg.Music.MusicUrlUtil", e16, "decodeJson", new Object[0]);
            return false;
        }
    }

    public static String b(r rVar) {
        if (h(rVar) == null) {
            return null;
        }
        String strC = c(rVar.f272614n);
        if (strC != null) {
            return strC;
        }
        String strC2 = c(rVar.f272616p);
        return strC2 != null ? strC2 : c(rVar.f272615o);
    }

    public static String c(String str) {
        if (x8.K0(str)) {
            return null;
        }
        String str2 = f326167b;
        if (str2 != null && str.equals(str2)) {
            return f326168c;
        }
        String[] strArr = f326166a;
        String str3 = "";
        String str4 = null;
        for (int i16 = 0; i16 < 3; i16++) {
            str3 = strArr[i16] + "p=";
            if (str.contains(str3)) {
                str4 = str;
            }
            if (str4 != null) {
                break;
            }
        }
        if (str4 == null) {
            return null;
        }
        int iIndexOf = str4.indexOf(str3);
        if (iIndexOf < 0) {
            m2.s("MicroMsg.Music.MusicUrlUtil", "pIndex is %d, return", Integer.valueOf(iIndexOf));
            return null;
        }
        String strSubstring = str4.substring(iIndexOf + str3.length());
        for (int i17 = 0; i17 < 3; i17++) {
            int iIndexOf2 = strSubstring.indexOf(strArr[i17]);
            if (iIndexOf2 > 0) {
                strSubstring = strSubstring.substring(0, iIndexOf2);
            }
        }
        if (strSubstring != null) {
            f326167b = str;
            f326168c = strSubstring;
        }
        return strSubstring;
    }

    public static String d(String str, String str2, boolean z16, PBool pBool) {
        String str3 = (z16 || x8.K0(str2)) ? str : str2;
        if (x8.K0(str3)) {
            return str3;
        }
        PString pString = new PString();
        m2.j("MicroMsg.Music.MusicUrlUtil", "url[%s], lowBandUrl[%s], isWifi[%B]", str, str2, Boolean.valueOf(z16));
        String strC = c(str3);
        if (strC != null) {
            if (a(strC, z16, pString)) {
                pBool.value = z16;
            }
        } else if (str3.contains("wechat_music_url=")) {
            a(str3.substring(str3.indexOf("wechat_music_url=") + 17), z16, pString);
        } else {
            pString.value = str3;
        }
        return pString.value;
    }

    public static int e(String str) {
        if (x8.K0(str)) {
            return 0;
        }
        Matcher matcher = f326169d.matcher(str);
        if (matcher.find()) {
            try {
                return Integer.valueOf(matcher.group(1)).intValue();
            } catch (Exception e16) {
                m2.n("MicroMsg.Music.MusicUrlUtil", e16, "getSongId", new Object[0]);
            }
        }
        return 0;
    }

    public static String f(String str) {
        int iIndexOf = str == null ? -1 : str.indexOf("songid=");
        if (iIndexOf < 0) {
            return null;
        }
        String strSubstring = str.substring(iIndexOf + 7);
        return (strSubstring == null || !strSubstring.contains("&")) ? strSubstring : strSubstring.substring(0, strSubstring.indexOf("&"));
    }

    public static String g(String str) {
        int iIndexOf = str == null ? -1 : str.indexOf("songmid=");
        if (iIndexOf < 0) {
            return null;
        }
        String strSubstring = str.substring(iIndexOf + 8);
        return (strSubstring == null || !strSubstring.contains("&")) ? strSubstring : strSubstring.substring(0, strSubstring.indexOf("&"));
    }

    public static String h(r rVar) {
        if (rVar == null) {
            return null;
        }
        if (!x8.K0(rVar.f272614n)) {
            return rVar.f272614n;
        }
        if (!x8.K0(rVar.f272616p)) {
            return rVar.f272616p;
        }
        if (x8.K0(rVar.f272615o)) {
            return null;
        }
        return rVar.f272615o;
    }

    public static String i(Context context) throws PackageManager.NameNotFoundException {
        String str;
        String str2 = a3.f181961b;
        if (str2 == null) {
            return "";
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
            if (packageInfo == null) {
                return "";
            }
            str = "" + packageInfo.versionName;
            try {
                return str + "" + packageInfo.versionCode;
            } catch (PackageManager.NameNotFoundException e16) {
                e = e16;
                m2.n("MicroMsg.Music.MusicUrlUtil", e, "", new Object[0]);
                return str;
            }
        } catch (PackageManager.NameNotFoundException e17) {
            e = e17;
            str = "";
        }
    }

    public static boolean j(String str) {
        if (x8.K0(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if ((uri != null ? uri.getHost() : "") == null) {
            m2.j("MicroMsg.Music.MusicUrlUtil", "host is null, url is not match .qq.com", null);
            return false;
        }
        boolean zContains = uri.getHost().contains(".qq.com");
        m2.s("MicroMsg.Music.MusicUrlUtil", "url %s match ? %B", str, Boolean.valueOf(zContains));
        return zContains;
    }

    public static byte[] k(String str) {
        int i16;
        byte[] bArr = new byte[(str.length() / 2) + (str.length() % 2)];
        int i17 = 0;
        int i18 = 0;
        while (i17 < str.length()) {
            try {
                int i19 = i17 + 1;
                char cCharAt = str.charAt(i17);
                int i26 = (cCharAt < '1' || cCharAt > '9') ? (cCharAt < 'A' || cCharAt > 'F') ? 0 : (cCharAt - 'A') + 10 : cCharAt - '0';
                if (i19 < str.length()) {
                    int i27 = i19 + 1;
                    char cCharAt2 = str.charAt(i19);
                    i16 = (cCharAt2 < '1' || cCharAt2 > '9') ? (cCharAt2 < 'A' || cCharAt2 > 'F') ? 0 : (cCharAt2 - 'A') + 10 : cCharAt2 - '0';
                    i19 = i27;
                } else {
                    i16 = 0;
                }
                int i28 = i18 + 1;
                bArr[i18] = (byte) ((i26 << 4) | i16);
                i17 = i19;
                i18 = i28;
            } catch (Exception unused) {
                return null;
            }
        }
        return bArr;
    }
}

package mt4;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f306899c = Pattern.compile("([a-zA-Z*-.0-9]+/[a-zA-Z*-.0-9]+)");

    /* renamed from: a, reason: collision with root package name */
    public final String f306900a;

    /* renamed from: b, reason: collision with root package name */
    public final String f306901b;

    public e(String str, String str2) {
        this.f306900a = str;
        this.f306901b = str2;
    }

    public static e a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = f306899c.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        String strGroup = matcher.group(0);
        String strTrim = str.contains("charset=") ? str.substring(str.indexOf("charset=") + 8).trim() : null;
        if (TextUtils.isEmpty(strTrim)) {
            strTrim = rv.f32703b;
        }
        return new e(strGroup, strTrim);
    }

    public String toString() {
        return "ContentType{mimeType='" + this.f306900a + "', charset='" + this.f306901b + "'}";
    }
}

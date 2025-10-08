package pn5;

import com.tencent.mapsdk.internal.rv;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f329101a;

    static {
        HashMap map = new HashMap();
        map.put("*", "%2A");
        map.put("+", "%20");
        map.put("%7E", "~");
        f329101a = Collections.unmodifiableMap(map);
    }

    public static String a(String str) {
        c.b(str, "Cannot decode null object");
        try {
            return URLDecoder.decode(str, rv.f32703b);
        } catch (UnsupportedEncodingException e16) {
            throw new ln5.b("Charset not found while decoding string: UTF-8", e16);
        }
    }

    public static String b(String str) throws UnsupportedEncodingException {
        c.b(str, "Cannot encode null object");
        try {
            String strEncode = URLEncoder.encode(str, rv.f32703b);
            for (Map.Entry entry : f329101a.entrySet()) {
                String str2 = (String) entry.getKey();
                strEncode = strEncode.replaceAll(Pattern.quote(str2), (String) entry.getValue());
            }
            return strEncode;
        } catch (UnsupportedEncodingException e16) {
            throw new ln5.b("Charset not found while encoding string: UTF-8", e16);
        }
    }
}

package ra4;

import gp3.m;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;

/* loaded from: classes8.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f343843a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final char[] f343844b = {'<', '>', '\"', '\'', '&', '\r', '\n', ' ', '\t'};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f343845c = {"&lt;", "&gt;", "&quot;", "&apos;", "&amp;", "&#x0D;", "&#x0A;", "&#x20;", "&#x09;"};

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f343846d = h.a(e.f343841d);

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f343847e = h.a(f.f343842d);

    public final String a(String str) {
        boolean z16;
        if (str == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i16 = 0; i16 < length; i16++) {
            char cCharAt = str.charAt(i16);
            int i17 = 8;
            while (true) {
                int i18 = i17 - 1;
                if (f343844b[i17] == cCharAt) {
                    stringBuffer.append(f343845c[i17]);
                    z16 = false;
                    break;
                }
                if (i18 < 0) {
                    z16 = true;
                    break;
                }
                i17 = i18;
            }
            if (i16 == length - 1 && Character.isHighSurrogate(cCharAt)) {
                z16 = false;
            }
            if (z16) {
                stringBuffer.append(cCharAt);
            }
        }
        String string = stringBuffer.toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final m b() {
        return (m) ((n) f343846d).getValue();
    }

    public final m c() {
        return (m) ((n) f343847e).getValue();
    }
}

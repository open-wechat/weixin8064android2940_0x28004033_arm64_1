package t;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f360024d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f360025e;

    /* renamed from: a, reason: collision with root package name */
    public final String f360026a;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f360027b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f360028c;

    static {
        HashMap map = new HashMap();
        String[] strArr = l.a.f294774a;
        f360024d = new a("0", strArr, map);
        f360025e = new a("0", strArr, map);
    }

    public a(int i16, String str, String[] strArr, Map map) {
        i16 = 2 != i16 ? 1 : i16;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("clientIp".concat(" can not be empty"));
        }
        if (c.a.m(strArr)) {
            throw new IllegalArgumentException("ips".concat(" can not be empty"));
        }
        String[] strArrA = a(i16, strArr);
        if (map.isEmpty()) {
            throw new IllegalArgumentException("ttl".concat(" is invalid"));
        }
        this.f360026a = str;
        this.f360027b = strArrA;
        this.f360028c = map;
    }

    public static String[] a(int i16, String[] strArr) {
        int length = strArr.length;
        int i17 = length;
        for (int i18 = 0; i18 < length; i18++) {
            String str = strArr[i18];
            if (2 == i16) {
                if (!k.c.b(str)) {
                    strArr[i18] = "0";
                    i17--;
                }
            } else if (!k.c.a(str)) {
                strArr[i18] = "0";
                i17--;
            }
        }
        if (i17 == length) {
            return strArr;
        }
        if (i17 <= 0) {
            return l.a.f294774a;
        }
        String[] strArr2 = new String[i17];
        int i19 = i17 - 1;
        for (int i26 = length - 1; i26 >= 0 && i19 >= 0; i26--) {
            String str2 = strArr[i26];
            if (!"0".equals(str2)) {
                strArr2[i19] = str2;
                i19--;
            }
        }
        return strArr2;
    }

    public a(String str, String[] strArr, String[] strArr2, Map map) {
        if (!TextUtils.isEmpty(str)) {
            if (c.a.m(strArr) && c.a.m(strArr2)) {
                throw new IllegalArgumentException("ips".concat(" can not be empty"));
            }
            String[] strArrA = a(1, strArr);
            String[] strArrA2 = a(2, strArr2);
            if (!map.isEmpty()) {
                int length = strArrA.length;
                int length2 = strArrA2.length;
                String[] strArr3 = (String[]) Arrays.copyOf(strArrA, length + length2);
                System.arraycopy(strArrA2, 0, strArr3, length, length2);
                this.f360026a = str;
                this.f360027b = strArr3;
                this.f360028c = map;
                return;
            }
            throw new IllegalArgumentException("ttl".concat(" is invalid"));
        }
        throw new IllegalArgumentException("clientIp".concat(" can not be empty"));
    }

    public a(String str, String[] strArr, Map map) {
        this.f360026a = str;
        this.f360027b = strArr;
        this.f360028c = map;
    }
}

package ob;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f317600a;

    /* renamed from: b, reason: collision with root package name */
    public final char[] f317601b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f317602c;

    public c(String str) {
        int i16 = 0;
        if (str.contains(Character.toString((char) 0))) {
            throw new IllegalArgumentException("You cannot include TickerUtils.EMPTY_CHAR in the character list.");
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        this.f317600a = length;
        this.f317602c = new HashMap(length);
        for (int i17 = 0; i17 < length; i17++) {
            this.f317602c.put(Character.valueOf(charArray[i17]), Integer.valueOf(i17));
        }
        char[] cArr = new char[(length * 2) + 1];
        this.f317601b = cArr;
        cArr[0] = 0;
        while (i16 < length) {
            char[] cArr2 = this.f317601b;
            int i18 = i16 + 1;
            cArr2[i18] = charArray[i16];
            cArr2[length + 1 + i16] = charArray[i16];
            i16 = i18;
        }
    }

    public final int a(char c16) {
        if (c16 == 0) {
            return 0;
        }
        Map map = this.f317602c;
        if (!((HashMap) map).containsKey(Character.valueOf(c16))) {
            return -1;
        }
        return ((Integer) ((HashMap) map).get(Character.valueOf(c16))).intValue() + 1;
    }
}

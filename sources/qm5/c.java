package qm5;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import vm5.i;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f338149a = {-3, 55, 122, 88, 90, 0};

    /* renamed from: b, reason: collision with root package name */
    public static volatile b f338150b;

    static {
        HashMap map = new HashMap();
        map.put(".txz", ".tar");
        map.put(".xz", "");
        map.put("-xz", "");
        HashMap map2 = new HashMap();
        Collections.unmodifiableMap(map);
        int i16 = Integer.MIN_VALUE;
        int i17 = Integer.MAX_VALUE;
        int i18 = Integer.MAX_VALUE;
        int i19 = Integer.MIN_VALUE;
        for (Map.Entry entry : map.entrySet()) {
            int length = ((String) entry.getKey()).length();
            if (length > i16) {
                i16 = length;
            }
            if (length < i17) {
                i17 = length;
            }
            String str = (String) entry.getValue();
            int length2 = str.length();
            if (length2 > 0) {
                if (!map2.containsKey(str)) {
                    map2.put(str, entry.getKey());
                }
                if (length2 > i19) {
                    i19 = length2;
                }
                if (length2 < i18) {
                    i18 = length2;
                }
            }
        }
        b bVar = b.DONT_CACHE;
        f338150b = bVar;
        boolean z16 = true;
        if (!(!i.f384693a)) {
            f338150b = bVar;
        } else if (f338150b == bVar) {
            try {
                a.b(null, 0);
            } catch (NoClassDefFoundError unused) {
                z16 = false;
            }
            f338150b = z16 ? b.CACHED_AVAILABLE : b.CACHED_UNAVAILABLE;
        }
    }
}

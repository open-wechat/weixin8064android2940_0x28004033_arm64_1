package vq1;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ j f385460a = new j();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f385461b = new LinkedHashMap();

    public final s a(int i16) {
        s sVar;
        Map map = f385461b;
        synchronized (map) {
            if (!map.containsKey(Integer.valueOf(i16))) {
                map.put(Integer.valueOf(i16), new s(i16));
            }
            sVar = (s) ((LinkedHashMap) map).get(Integer.valueOf(i16));
        }
        return sVar;
    }

    public final void b(boolean z16) {
        Map map = f385461b;
        synchronized (map) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                ((Number) entry.getKey()).intValue();
                ((s) entry.getValue()).j(z16);
            }
        }
    }
}

package ir1;

import java.util.HashMap;
import java.util.Map;
import ym5.l;

/* loaded from: classes14.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public String f272170a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f272171b = new HashMap();

    public void a(Map map) {
        Object obj;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (String str : map.keySet()) {
            if (!l.e(str) && (obj = map.get(str)) != null) {
                ((HashMap) this.f272171b).put(str, obj);
            }
        }
    }
}

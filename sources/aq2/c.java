package aq2;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f8724a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f8725b;

    /* renamed from: c, reason: collision with root package name */
    public int f8726c;

    /* renamed from: d, reason: collision with root package name */
    public long f8727d;

    public c(String traceName) {
        o.g(traceName, "traceName");
        this.f8724a = traceName;
        this.f8725b = new ConcurrentHashMap();
        this.f8726c = 1;
    }

    public final void a(String node) {
        o.g(node, "node");
        ConcurrentHashMap concurrentHashMap = this.f8725b;
        concurrentHashMap.clear();
        concurrentHashMap.put(node, Long.valueOf(SystemClock.elapsedRealtime()));
        this.f8726c = 1;
    }

    public void b(String node) {
        o.g(node, "node");
        if (this.f8726c == 3) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f8725b;
        concurrentHashMap.put(node, Long.valueOf(SystemClock.elapsedRealtime()));
        entry = null;
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
        }
        long jLongValue = entry != null ? ((Number) entry.getValue()).longValue() : 0L;
        Map.Entry entry2 = (Map.Entry) concurrentHashMap.entrySet().iterator().next();
        this.f8727d = jLongValue - (entry2 != null ? ((Number) entry2.getValue()).longValue() : 0L);
        StringBuilder sb6 = new StringBuilder();
        sb6.append("TimeConsumingTrace " + this.f8724a + " total:" + this.f8727d + '\n');
        Iterator it = concurrentHashMap.entrySet().iterator();
        Map.Entry entry3 = (Map.Entry) it.next();
        while (it.hasNext()) {
            Map.Entry entry4 = (Map.Entry) it.next();
            sb6.append((String) entry3.getKey());
            sb6.append("-->");
            sb6.append((String) entry4.getKey());
            sb6.append(":");
            sb6.append(((Number) entry4.getValue()).longValue() - ((Number) entry3.getValue()).longValue());
            sb6.append("\n");
            entry3 = entry4;
        }
        String string = sb6.toString();
        o.f(string, "toString(...)");
        this.f8726c = 3;
        m2.j("TimeConsumingTrace", string, null);
    }

    public final void c(String node) {
        o.g(node, "node");
        if (this.f8726c == 3) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f8725b;
        if (concurrentHashMap.get(node) == null) {
            concurrentHashMap.put(node, Long.valueOf(SystemClock.elapsedRealtime()));
        }
        this.f8726c = 2;
    }

    public final JSONObject d() throws JSONException {
        ConcurrentHashMap concurrentHashMap = this.f8725b;
        entry = null;
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
        }
        long jLongValue = entry != null ? ((Number) entry.getValue()).longValue() : 0L;
        Map.Entry entry2 = (Map.Entry) concurrentHashMap.entrySet().iterator().next();
        long jLongValue2 = jLongValue - (entry2 != null ? ((Number) entry2.getValue()).longValue() : 0L);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("traceName", this.f8724a);
        jSONObject.put("totalTime", jLongValue2);
        Iterator it = concurrentHashMap.entrySet().iterator();
        Map.Entry entry3 = (Map.Entry) it.next();
        while (it.hasNext()) {
            Map.Entry entry4 = (Map.Entry) it.next();
            jSONObject.put(((String) entry3.getKey()) + "->" + ((String) entry4.getKey()), ((Number) entry4.getValue()).longValue() - ((Number) entry3.getValue()).longValue());
            entry3 = entry4;
        }
        return jSONObject;
    }
}

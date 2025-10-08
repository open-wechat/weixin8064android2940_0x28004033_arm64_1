package nt0;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class k2 {

    /* renamed from: b, reason: collision with root package name */
    public static volatile k2 f314299b;

    /* renamed from: a, reason: collision with root package name */
    public final Map f314300a = new h2(null);

    public static String a(String str) {
        return "SessionId@" + str + "#" + System.nanoTime();
    }

    public static k2 d() {
        if (f314299b == null) {
            synchronized (k2.class) {
                if (f314299b == null) {
                    f314299b = new k2();
                }
            }
        }
        return f314299b;
    }

    public i2 b(String str) {
        j2 j2Var = (j2) ((h2) this.f314300a).get(str);
        if (j2Var != null) {
            return j2Var.f314282a;
        }
        return null;
    }

    public i2 c(String str, boolean z16) {
        Map map = this.f314300a;
        j2 j2Var = (j2) ((h2) map).get(str);
        if (j2Var == null) {
            if (!z16) {
                return null;
            }
            j2Var = new j2();
            ((h2) map).put(str, j2Var);
        }
        return j2Var.f314282a;
    }

    public i2 e(String str) {
        j2 j2Var = (j2) ((h2) this.f314300a).remove(str);
        if (j2Var != null) {
            return j2Var.f314282a;
        }
        return null;
    }

    public String toString() {
        j2 j2Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder("DataCenter \nDataStore size : ");
        Map map = this.f314300a;
        sb6.append(((ConcurrentHashMap) map).size());
        LinkedHashSet<Map.Entry> linkedHashSet = new LinkedHashSet(((ConcurrentHashMap) map).entrySet());
        for (Map.Entry entry : linkedHashSet) {
            if (entry != null && (j2Var = (j2) entry.getValue()) != null) {
                sb6.append("\nDataStore id : ");
                sb6.append((String) entry.getKey());
                sb6.append(", CT : ");
                long j16 = j2Var.f314283b;
                sb6.append(j16);
                sb6.append("ms, TTL : ");
                sb6.append((jCurrentTimeMillis - j16) / 1000);
                sb6.append("s");
            }
        }
        linkedHashSet.clear();
        return sb6.toString();
    }
}

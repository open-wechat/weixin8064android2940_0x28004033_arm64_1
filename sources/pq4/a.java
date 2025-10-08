package pq4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import nt0.n8;
import nt0.ub;
import rg0.j1;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a */
    public static final Map f330142a = new HashMap();

    public static void a(int i16) {
        Map map = f330142a;
        int iQ1 = x8.q1((Integer) ((HashMap) map).get(Integer.valueOf(i16))) + 1;
        ((HashMap) map).put(Integer.valueOf(i16), Integer.valueOf(iQ1));
    }

    public static String b() {
        StringBuilder sb6 = new StringBuilder("[a=");
        sb6.append(n8.b() == null ? "0" : "1");
        sb6.append(" ");
        String string = sb6.toString();
        if (n8.b() == null) {
            return string;
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(string);
        sb7.append("c=");
        sb7.append(n8.b().q() == null ? "0" : "1");
        sb7.append(" ");
        String string2 = sb7.toString();
        StringBuilder sb8 = new StringBuilder();
        sb8.append(string2);
        sb8.append("u=");
        sb8.append(j1.a() ? "1" : "0");
        sb8.append("]");
        return sb8.toString();
    }

    public static void c(String str) {
        String str2 = str + b();
        Map map = f330142a;
        StringBuilder sb6 = new StringBuilder();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            if (entry != null && entry.getKey() != null && entry.getValue() != null && ((Integer) entry.getValue()).intValue() != 0) {
                sb6.append(entry.getKey());
                sb6.append('=');
                sb6.append(entry.getValue());
                sb6.append(',');
            }
        }
        ((HashMap) map).clear();
        if (sb6.length() > 0) {
            ub.b(10, sb6.toString());
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(str2);
        sb7.append(b());
        try {
            n8.b().q().w(66819, Long.valueOf(x8.i1()));
        } catch (Exception e16) {
            m2.e("MicroMsg.PostTaskFMessageCardStat", "e:" + e16.getMessage(), null);
        }
    }
}

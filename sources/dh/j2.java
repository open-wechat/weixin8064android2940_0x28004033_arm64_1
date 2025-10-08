package dh;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class j2 {
    public static i2 a(List list, long j16, long j17, e2 e2Var) {
        long j18;
        ArrayList arrayList = new ArrayList(list);
        if (!arrayList.isEmpty()) {
            f2 f2VarA = e2Var.a("CURR_STAMP");
            if (f2VarA.f211348b - ((f2) arrayList.get(0)).f211348b > j17) {
                arrayList.add(0, f2VarA);
            }
        }
        HashMap map = new HashMap();
        long j19 = Long.MIN_VALUE;
        if (j16 > 0) {
            Iterator it = arrayList.iterator();
            long j26 = Long.MIN_VALUE;
            long j27 = Long.MIN_VALUE;
            j18 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                f2 f2Var = (f2) it.next();
                if (j26 != j19) {
                    long j28 = f2Var.f211348b;
                    if (j26 < j28) {
                        break;
                    }
                    long j29 = j26 - j28;
                    long j36 = j18 + j29;
                    long j37 = f2Var.f211349c;
                    String str = f2Var.f211347a;
                    if (j36 >= j16) {
                        long j38 = j16 - j18;
                        j18 += j38;
                        g2 g2Var = (g2) map.get(str);
                        if (g2Var == null) {
                            g2Var = new g2();
                            map.put(str, g2Var);
                        }
                        g2Var.f211363a += j38;
                        g2Var.f211364b = (long) (g2Var.f211364b + ((j27 - j37) * (j38 / j29)));
                    } else {
                        g2 g2Var2 = (g2) map.get(str);
                        if (g2Var2 == null) {
                            g2Var2 = new g2();
                            map.put(str, g2Var2);
                        }
                        g2Var2.f211363a += j29;
                        g2Var2.f211364b += j27 - j37;
                        j18 = j36;
                    }
                }
                j26 = f2Var.f211348b;
                j27 = f2Var.f211349c;
                j19 = Long.MIN_VALUE;
            }
        } else {
            Iterator it5 = arrayList.iterator();
            j18 = 0;
            long j39 = Long.MIN_VALUE;
            long j46 = Long.MIN_VALUE;
            while (it5.hasNext()) {
                f2 f2Var2 = (f2) it5.next();
                if (j39 != Long.MIN_VALUE) {
                    long j47 = f2Var2.f211348b;
                    if (j39 < j47) {
                        break;
                    }
                    long j48 = j39 - j47;
                    j18 += j48;
                    String str2 = f2Var2.f211347a;
                    g2 g2Var3 = (g2) map.get(str2);
                    if (g2Var3 == null) {
                        g2Var3 = new g2();
                        map.put(str2, g2Var3);
                    }
                    g2Var3.f211363a += j48;
                    g2Var3.f211364b += j46 - f2Var2.f211349c;
                }
                j39 = f2Var2.f211348b;
                j46 = f2Var2.f211349c;
            }
        }
        i2 i2Var = new i2();
        if (j18 <= 0) {
            i2Var.f211377c = false;
        } else {
            if (j16 > j18) {
                i2Var.f211377c = false;
            }
            i2Var.f211375a = j18;
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                g2 g2Var4 = (g2) entry.getValue();
                long jRound = Math.round((g2Var4.f211363a / j18) * 100.0d);
                h2 h2Var = new h2(str3, jRound >= 100 ? 100 : jRound <= 0 ? 0 : (int) jRound);
                h2Var.f211371c = g2Var4.f211364b;
                arrayList2.add(h2Var);
            }
            Collections.sort(arrayList2, new d2());
            i2Var.f211376b = arrayList2;
        }
        return i2Var;
    }

    public static void b(List list) {
        int size;
        int size2;
        int i16;
        if (list != null && (size2 = (size = list.size()) / 2) < size - 1) {
            list.subList(size2, i16).clear();
        }
    }
}

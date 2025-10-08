package el3;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import v55.c1;
import wk5.n0;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class a {
    public a(i iVar) {
    }

    public final String a(ad5 repairerItem) {
        o.g(repairerItem, "repairerItem");
        String str = "";
        if (repairerItem.f394671f != 3) {
            return "";
        }
        String key = repairerItem.f394669d;
        o.f(key, "key");
        String str2 = (String) n0.b0(key, new String[]{"_"}, false, 0, 6, null).get(r1.size() - 1);
        switch (str2.hashCode()) {
            case -1808118735:
                if (!str2.equals("String")) {
                    return "";
                }
                c1 c1Var = c1.f378898a;
                String key2 = repairerItem.f394669d;
                o.f(key2, "key");
                String defaultValue = repairerItem.f394677o;
                o.f(defaultValue, "defaultValue");
                return c1Var.b(key2, defaultValue).toString();
            case 73679:
                if (!str2.equals("Int")) {
                    return "";
                }
                int iO = x8.O(repairerItem.f394677o, 0);
                c1 c1Var2 = c1.f378898a;
                String key3 = repairerItem.f394669d;
                o.f(key3, "key");
                Object objB = c1Var2.b(key3, Integer.valueOf(iO));
                StringBuilder sb6 = new StringBuilder();
                sb6.append(objB);
                LinkedList valueAlias = repairerItem.f394675m;
                o.f(valueAlias, "valueAlias");
                Integer num = objB instanceof Integer ? (Integer) objB : null;
                String str3 = (String) ph5.n0.Y(valueAlias, num != null ? num.intValue() : 0);
                if (str3 != null) {
                    String str4 = "(" + str3 + ')';
                    if (str4 != null) {
                        str = str4;
                    }
                }
                sb6.append(str);
                return sb6.toString();
            case 2374300:
                if (!str2.equals("Long")) {
                    return "";
                }
                long jU = x8.U(repairerItem.f394677o, 0L);
                c1 c1Var3 = c1.f378898a;
                String key4 = repairerItem.f394669d;
                o.f(key4, "key");
                return c1Var3.b(key4, Long.valueOf(jU)).toString();
            case 67973692:
                if (!str2.equals("Float")) {
                    return "";
                }
                float fK = x8.K(repairerItem.f394677o, 0.0f);
                c1 c1Var4 = c1.f378898a;
                String key5 = repairerItem.f394669d;
                o.f(key5, "key");
                return c1Var4.b(key5, Float.valueOf(fK)).toString();
            default:
                return "";
        }
    }
}

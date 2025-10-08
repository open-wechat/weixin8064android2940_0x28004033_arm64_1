package vi;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final List f381944a;

    public t(List list) {
        this.f381944a = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof t) && kotlin.jvm.internal.o.b(this.f381944a, ((t) obj).f381944a);
        }
        return true;
    }

    public int hashCode() {
        List list = this.f381944a;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        String str = "\n";
        StringBuilder sb6 = new StringBuilder("\n");
        String str2 = "%8s %8s %8s %8s %8s %8s %8s %8s %8s %8s     %s";
        String str3 = String.format("%8s %8s %8s %8s %8s %8s %8s %8s %8s %8s     %s", Arrays.copyOf(new Object[]{"PSS", "RSS", "SIZE", "SWAP_PSS", "SH_C", "SH_D", "PRI_C", "PRI_D", "COUNT", "PERM", "NAME"}, 11));
        String str4 = "java.lang.String.format(format, *args)";
        kotlin.jvm.internal.o.f(str3, "java.lang.String.format(format, *args)");
        sb6.append(str3);
        sb6.append("\n");
        String str5 = String.format("%8s %8s %8s %8s %8s %8s %8s %8s %8s %8s     %s", Arrays.copyOf(new Object[]{"----", "----", "----", "----", "----", "----", "----", "----", "----", "----", "----"}, 11));
        kotlin.jvm.internal.o.f(str5, "java.lang.String.format(format, *args)");
        sb6.append(str5);
        sb6.append("\n");
        List list = this.f381944a;
        kotlin.jvm.internal.o.d(list);
        for (Iterator it = list.iterator(); it.hasNext(); it = it) {
            d0 d0Var = (d0) it.next();
            String str6 = d0Var.f381913a;
            String str7 = d0Var.f381914b;
            long j16 = d0Var.f381915c;
            long j17 = d0Var.f381916d;
            long j18 = d0Var.f381917e;
            String str8 = str2;
            long j19 = d0Var.f381918f;
            long j26 = d0Var.f381919g;
            String str9 = str;
            long j27 = d0Var.f381920h;
            String str10 = str4;
            long j28 = d0Var.f381921i;
            long j29 = d0Var.f381922j;
            String str11 = String.format(str8, Arrays.copyOf(new Object[]{Long.valueOf(j19), Long.valueOf(j18), Long.valueOf(j17), Long.valueOf(d0Var.f381923k), Long.valueOf(j26), Long.valueOf(j27), Long.valueOf(j28), Long.valueOf(j29), Long.valueOf(j16), str7, str6}, 11));
            kotlin.jvm.internal.o.f(str11, str10);
            sb6.append(str11);
            str = str9;
            sb6.append(str);
            str2 = str8;
            str4 = str10;
        }
        String str12 = String.format(str2, Arrays.copyOf(new Object[]{"----", "----", "----", "----", "----", "----", "----", "----", "----", "----", "----"}, 11));
        kotlin.jvm.internal.o.f(str12, str4);
        sb6.append(str12);
        sb6.append(str);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "sb.toString()");
        return string;
    }
}

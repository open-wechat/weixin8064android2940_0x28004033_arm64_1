package p64;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class l {
    public static final String a(e64.b0 b0Var) {
        kotlin.jvm.internal.o.g(b0Var, "<this>");
        StringBuilder sb6 = new StringBuilder("mediaTyoe:");
        sb6.append(b0Var.f219017f);
        sb6.append(" mediaUrl:");
        sb6.append(b0Var.f219019h);
        sb6.append(" turl:");
        sb6.append(b0Var.f219021m);
        sb6.append(" des:");
        sb6.append(x8.G1(b0Var.f219014J));
        sb6.append(" bid:");
        sb6.append(b0Var.f219032x);
        sb6.append(" rid:");
        sb6.append(b0Var.D);
        sb6.append(" rname:");
        sb6.append(b0Var.C);
        sb6.append(" did:");
        sb6.append(b0Var.G);
        sb6.append(" dname:");
        sb6.append(b0Var.F);
        sb6.append(" topicInfo:");
        e64.o0 topicInfo = b0Var.f219018g;
        kotlin.jvm.internal.o.f(topicInfo, "topicInfo");
        StringBuilder sb7 = new StringBuilder("tid:");
        sb7.append(topicInfo.f219263d);
        sb7.append(" sid:");
        sb7.append(n54.a.d(topicInfo));
        sb7.append(" said:");
        sb7.append(n54.a.a(topicInfo));
        sb7.append(" sname:");
        sb7.append(n54.a.e(topicInfo));
        sb7.append(" sicon:");
        sb7.append(n54.a.c(topicInfo));
        sb7.append(" iconId:");
        sb7.append(topicInfo.f219264e);
        sb7.append(" vinfo:");
        sb7.append(topicInfo.f219267h);
        sb7.append(" jumpinfos:");
        LinkedList linkedList = topicInfo.f219266g;
        sb7.append(linkedList != null ? b(linkedList) : null);
        sb7.append(" sourceInfos:");
        sb7.append(b(n54.a.b(topicInfo)));
        sb6.append(sb7.toString());
        sb6.append(" hasBrandInfo:");
        String str = b0Var.H;
        sb6.append(!(str == null || wk5.n0.K(str)));
        sb6.append(" option:");
        sb6.append(b0Var.f219029u);
        sb6.append(", visibility:");
        sb6.append(b0Var.f219023o);
        sb6.append(", blackUserCount:");
        LinkedList linkedList2 = b0Var.N;
        sb6.append(linkedList2 != null ? Integer.valueOf(linkedList2.size()) : null);
        sb6.append(", blackLabelCount:");
        sb6.append(b0Var.M.size());
        return sb6.toString();
    }

    public static final String b(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        StringBuilder sb6 = new StringBuilder("size:" + list.size() + '-');
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e64.j0 j0Var = (e64.j0) it.next();
            kotlin.jvm.internal.o.g(j0Var, "<this>");
            StringBuilder sb7 = new StringBuilder("jType:");
            sb7.append(j0Var.f219189d);
            sb7.append(" bid:");
            sb7.append(j0Var.f219190e);
            sb7.append(" buf:");
            String str = j0Var.f219191f;
            sb7.append(str != null ? str.length() : -1);
            sb7.append(" kbuf:");
            sb7.append(j0Var.f219192g);
            sb6.append(sb7.toString());
            sb6.append(",");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}

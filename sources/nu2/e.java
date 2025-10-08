package nu2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.l;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f314753a = new e();

    public final List a(List list) {
        o.g(list, "list");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (it.hasNext()) {
            fu2.c cVar = (fu2.c) it.next();
            String str = cVar.f233647b.f233653b;
            if (!(str == null || str.length() == 0)) {
                int i26 = cVar.f233649d;
                if (i26 == 1) {
                    i16++;
                    i26 = i16;
                } else if (i26 == 101) {
                    i26 = i17 + 101;
                    i17++;
                } else if (i26 == 201) {
                    i26 = i18 + 201;
                    i18++;
                } else if (i26 == 701) {
                    i26 = i19 + 701;
                    i19++;
                }
                l topTip = cVar.f233646a;
                o.g(topTip, "topTip");
                fu2.e user = cVar.f233647b;
                o.g(user, "user");
                arrayList.add(new fu2.c(topTip, user, cVar.f233648c, i26));
            }
        }
        return arrayList;
    }
}

package fk2;

import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;
import wq4.al2;
import wq4.go2;

/* loaded from: classes2.dex */
public final class l4 {

    /* renamed from: a */
    public static final l4 f230460a = new l4();

    public final void a(String str, kr cardFeed, int i16, long j16, al2 al2Var) {
        kotlin.jvm.internal.o.g(cardFeed, "cardFeed");
        go2 go2Var = cardFeed.f101352d;
        Iterator it = cardFeed.f101354f.iterator();
        String str2 = "";
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                wk5.n0.W(str2, "|");
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[11];
                objArr[0] = al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null;
                objArr[1] = ah0.v.t(cardFeed.f101352d.getLong(14));
                objArr[2] = str;
                objArr[3] = str2;
                objArr[4] = go2Var.getString(13);
                objArr[5] = Integer.valueOf(cardFeed.f101354f.size());
                objArr[6] = al2Var != null ? al2Var.getString(0) : null;
                objArr[7] = al2Var != null ? al2Var.getString(1) : null;
                objArr[8] = al2Var != null ? al2Var.getString(2) : null;
                objArr[9] = Long.valueOf(j16);
                objArr[10] = Integer.valueOf(i16);
                g0Var.c(21086, objArr);
                return;
            }
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) next;
            String strT = ah0.v.t(baseFinderFeed.getItemId());
            if (baseFinderFeed.h() == 4 && i17 == 0) {
                str2 = str2 + strT + ';' + i17 + ";1|";
            } else {
                str2 = str2 + strT + ';' + i17 + ";0|";
            }
            i17 = i18;
        }
    }

    public final void b(String title, long j16, int i16, long j17, al2 al2Var, int i17) {
        kotlin.jvm.internal.o.g(title, "title");
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[9];
        objArr[0] = al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null;
        objArr[1] = ah0.v.t(j16);
        objArr[2] = title;
        objArr[3] = Integer.valueOf(i16);
        objArr[4] = ah0.v.t(j17);
        objArr[5] = al2Var != null ? al2Var.getString(0) : null;
        objArr[6] = al2Var != null ? al2Var.getString(1) : null;
        objArr[7] = al2Var != null ? al2Var.getString(2) : null;
        objArr[8] = Integer.valueOf(i17);
        g0Var.c(21087, objArr);
    }
}

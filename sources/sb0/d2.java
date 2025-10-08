package sb0;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class d2 implements mh4.y0 {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f354293a = oh5.h.a(c2.f354287d);

    public List a(String query, long j16, int i16) {
        kotlin.jvm.internal.o.g(query, "query");
        ArrayList<yh4.p> arrayList = new ArrayList(((yh4.q) ((yh4.f) ((yh4.k) ((oh5.n) this.f354293a).getValue())).b(query, j16, i16)).f436994c);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (yh4.p pVar : arrayList) {
            String userName = pVar.f436988a;
            kotlin.jvm.internal.o.f(userName, "userName");
            String matchWord = pVar.f436989b;
            kotlin.jvm.internal.o.f(matchWord, "matchWord");
            String nickName = pVar.f436990c;
            kotlin.jvm.internal.o.f(nickName, "nickName");
            String remark = pVar.f436991d;
            kotlin.jvm.internal.o.f(remark, "remark");
            String alias = pVar.f436992e;
            kotlin.jvm.internal.o.f(alias, "alias");
            String desc = pVar.f436993f;
            kotlin.jvm.internal.o.f(desc, "desc");
            arrayList2.add(new mh4.n0(userName, matchWord, nickName, remark, alias, desc));
        }
        return arrayList2;
    }
}

package com.tencent.mm.mj_template.sns.compose.widget;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class g extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f65856d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(q qVar) {
        super(2);
        this.f65856d = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o2.j2 SubcomposeLayout = (o2.j2) obj;
        long j16 = ((i3.c) obj2).f266494a;
        kotlin.jvm.internal.o.g(SubcomposeLayout, "$this$SubcomposeLayout");
        long jA = i3.c.a(j16, 0, 0, 0, i3.c.i(j16), 7, null);
        List listB = ((o2.k0) SubcomposeLayout).b(1, q1.i.c(1748706044, true, new f(this.f65856d)));
        ArrayList arrayList = new ArrayList(ph5.d0.q(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(((o2.q0) it.next()).p(jA));
        }
        return o2.u0.b(SubcomposeLayout, i3.c.h(j16), i3.c.g(j16), null, new e(arrayList), 4, null);
    }
}

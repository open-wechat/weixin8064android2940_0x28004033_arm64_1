package fq0;

import java.util.ArrayList;
import java.util.Iterator;
import wq4.m95;

/* loaded from: classes12.dex */
public final class x implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ a0 f232804d;

    public x(a0 a0Var) {
        this.f232804d = a0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        dq0.a data = (dq0.a) obj2;
        kotlin.jvm.internal.o.g(data, "data");
        a0 a0Var = this.f232804d;
        a0Var.getClass();
        m95 titleInfo = data.f215418a;
        kotlin.jvm.internal.o.g(titleInfo, "titleInfo");
        dq0.a aVar = new dq0.a(titleInfo, true);
        aq0.b bVar = a0Var.f232699x1;
        bVar.getClass();
        ArrayList arrayList = bVar.f347609d;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((dq0.a) it.next()).f215419b) {
                break;
            }
            i16++;
        }
        if (i16 >= 0) {
            Object obj3 = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            m95 titleInfo2 = ((dq0.a) obj3).f215418a;
            kotlin.jvm.internal.o.g(titleInfo2, "titleInfo");
            bVar.v(i16, new dq0.a(titleInfo2, false));
        }
        bVar.v(iIntValue, aVar);
        s sVar = a0Var.f232697v1;
        if (sVar != null) {
            c1 c1Var = (c1) sVar;
            String string = aVar.f215418a.getString(0);
            if (string != null) {
                c1Var.k4(string);
            }
        }
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.feature.performance;

import java.util.Comparator;

/* loaded from: classes11.dex */
public final class n implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        rg.r1 r1Var = (rg.r1) obj2;
        long jLongValue = r1Var.f345385f.f436542a.longValue();
        Number number = r1Var.f345384e.f436542a;
        kotlin.jvm.internal.o.f(number, "get(...)");
        int iIntValue = number.intValue();
        if (iIntValue < 1) {
            iIntValue = 1;
        }
        Long lValueOf = Long.valueOf(jLongValue / iIntValue);
        rg.r1 r1Var2 = (rg.r1) obj;
        long jLongValue2 = r1Var2.f345385f.f436542a.longValue();
        Number number2 = r1Var2.f345384e.f436542a;
        kotlin.jvm.internal.o.f(number2, "get(...)");
        return rh5.a.b(lValueOf, Long.valueOf(jLongValue2 / (number2.intValue() >= 1 ? r7 : 1)));
    }
}

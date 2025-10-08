package com.tencent.mm.plugin.appbrand.launching;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ n3 f79897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(n3 n3Var) {
        super(3);
        this.f79897d = n3Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = (String) obj3;
        Collection collectionValues = this.f79897d.f79923e.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((di5.q) ((oh5.l) it.next()).f319908e).invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), str);
        }
        return oh5.f0.f319900a;
    }
}

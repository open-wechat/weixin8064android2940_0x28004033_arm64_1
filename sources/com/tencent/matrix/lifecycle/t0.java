package com.tencent.matrix.lifecycle;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final t0 f34313d = new t0();

    public t0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        Collection statefuls = (Collection) obj;
        kotlin.jvm.internal.o.g(statefuls, "statefuls");
        Collection collection = statefuls;
        if (collection.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).active()) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}

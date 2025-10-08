package com.tencent.mm.vfs;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public static final g2 f199634d = new g2();

    public g2() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x1 fe6 = (x1) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(fe6, "fe");
        List list = l2.f199742o;
        boolean z16 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                String relPath = fe6.f199917a;
                kotlin.jvm.internal.o.f(relPath, "relPath");
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append('/');
                if (wk5.i0.w(relPath, sb6.toString(), false) || (fe6.f199922f && kotlin.jvm.internal.o.b(fe6.f199917a, str))) {
                    z16 = true;
                    break;
                }
            }
        }
        if (z16) {
            iIntValue = 65536 | (iIntValue & (-4097));
        }
        return Integer.valueOf(iIntValue);
    }
}

package com.tencent.mm.vfs;

import java.util.List;

/* loaded from: classes.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public static final c2 f199553d = new c2();

    public c2() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x1 fe6 = (x1) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(fe6, "fe");
        String name = fe6.f199918b;
        kotlin.jvm.internal.o.f(name, "name");
        List listB0 = wk5.n0.b0(name, new String[]{".db"}, false, 2, 2, null);
        int size = listB0.size();
        boolean z16 = fe6.f199922f;
        if (size == 2 && !z16) {
            Integer num = (Integer) l2.f199732e.get(listB0.get(0));
            if (num != null) {
                iIntValue = (iIntValue & (-4096)) | num.intValue();
            }
            if (l2.f199733f.contains(listB0.get(0))) {
                return Integer.valueOf(((-65537) & iIntValue) | 4096);
            }
        }
        return Integer.valueOf((z16 ? 1073741824 : 65536) | (iIntValue & (-4097)));
    }
}

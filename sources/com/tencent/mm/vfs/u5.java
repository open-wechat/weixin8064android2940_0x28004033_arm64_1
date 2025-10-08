package com.tencent.mm.vfs;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class u5 implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f199895d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f199896e;

    public u5(List paths) {
        kotlin.jvm.internal.o.g(paths, "paths");
        this.f199895d = new ArrayList();
        this.f199896e = new ArrayList();
        Iterator it = paths.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String strK = e8.k(str, true, true);
            kotlin.jvm.internal.o.f(strK, "normalizePath(...)");
            int iF = ph5.c0.f(this.f199895d, strK, 0, 0, 6, null);
            if (iF < 0) {
                int i16 = (-iF) - 1;
                if (i16 != 0) {
                    Object obj = this.f199895d.get(i16 - 1);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    if (!wk5.i0.w((String) obj, strK, false)) {
                    }
                }
                this.f199895d.add(i16, strK);
                this.f199896e.add(i16, Boolean.valueOf(wk5.n0.B(str, '/', false, 2, null)));
            }
        }
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x1 fe6 = (x1) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(fe6, "fe");
        ArrayList arrayList = this.f199895d;
        int iF = ph5.c0.f(arrayList, fe6.f199917a, 0, 0, 6, null);
        if (iF >= 0) {
            return Integer.valueOf(iIntValue | 65536);
        }
        int i16 = (-iF) - 2;
        if (i16 < 0 || !((Boolean) this.f199896e.get(i16)).booleanValue()) {
            return Integer.valueOf(iIntValue);
        }
        Object obj3 = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj3, "get(...)");
        String str = (String) obj3;
        String relPath = fe6.f199917a;
        kotlin.jvm.internal.o.f(relPath, "relPath");
        if (wk5.i0.w(relPath, str, false) && relPath.charAt(str.length()) == '/') {
            iIntValue |= 65536;
        }
        return Integer.valueOf(iIntValue);
    }
}

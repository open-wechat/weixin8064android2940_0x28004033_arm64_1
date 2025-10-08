package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.vfs.r6;

/* loaded from: classes11.dex */
public class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final d0 f135306a = new d0();

    public final long a(r6 r6Var) {
        if (r6Var == null) {
            return -1L;
        }
        r6[] r6VarArrE = r6Var.E();
        long jZ = 0;
        if (r6VarArrE == null) {
            return 0L;
        }
        for (r6 r6Var2 : r6VarArrE) {
            jZ += r6Var2.x() ? r6Var2.z() : a(r6Var2);
        }
        return jZ;
    }
}

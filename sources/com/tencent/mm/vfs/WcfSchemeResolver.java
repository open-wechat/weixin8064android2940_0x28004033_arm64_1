package com.tencent.mm.vfs;

import android.util.Pair;

/* loaded from: classes10.dex */
public final class WcfSchemeResolver extends SingletonSchemeResolver {
    public static final m8 CREATOR = new m8(null);

    public WcfSchemeResolver(l8 l8Var) {
    }

    @Override // com.tencent.mm.vfs.s5
    public Pair a(m5 m5Var, z7 z7Var) {
        q2 q2VarB = ((r5) m5Var).b(z7Var.f199964e);
        String str = z7Var.f199965f;
        return new Pair(q2VarB, str == null ? "" : e8.k(str, true, true));
    }
}

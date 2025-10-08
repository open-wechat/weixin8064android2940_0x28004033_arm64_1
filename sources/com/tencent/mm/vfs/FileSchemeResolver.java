package com.tencent.mm.vfs;

import android.util.Pair;

/* loaded from: classes10.dex */
public class FileSchemeResolver extends SingletonSchemeResolver {
    public static final n2 CREATOR = new n2(null);

    public FileSchemeResolver(m2 m2Var) {
    }

    @Override // com.tencent.mm.vfs.s5
    public Pair a(m5 m5Var, z7 z7Var) {
        String str = z7Var.f199965f;
        if (str == null) {
            str = "";
        }
        return ((r5) m5Var).e(str, null);
    }

    @Override // com.tencent.mm.vfs.SingletonSchemeResolver, com.tencent.mm.vfs.s5
    public z7 c(m5 m5Var, z7 z7Var) {
        String[] strArr = new String[1];
        Pair pairE = ((r5) m5Var).e(z7Var.f199965f, strArr);
        if (pairE == null || strArr[0] == null) {
            return null;
        }
        return new z7("wcf", strArr[0], (String) pairE.second, null, null);
    }
}

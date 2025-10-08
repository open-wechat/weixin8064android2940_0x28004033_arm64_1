package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class q2 implements g3 {
    public q2(i3 i3Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.g3
    public i1 a(r6 r6Var, Object... objArr) {
        if (!r6Var.w()) {
            return i1.ERR_NOT_SUPPORTED;
        }
        k1.g(r6Var, new p2(this, Pattern.quote(r6Var.o()), (List) objArr[0]));
        return i1.OK;
    }
}

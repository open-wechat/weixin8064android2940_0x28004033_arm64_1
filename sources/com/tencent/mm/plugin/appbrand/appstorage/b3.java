package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import java.util.LinkedList;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class b3 implements g3 {
    public b3(i3 i3Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.g3
    public i1 a(r6 r6Var, Object... objArr) {
        if (!r6Var.w()) {
            return i1.ERR_IS_FILE;
        }
        if (k1.a(r6Var)) {
            return i1.ERR_SYMLINK;
        }
        LinkedList linkedList = new LinkedList();
        r6Var.F(new a3(this, Pattern.quote(r6Var.o()), linkedList));
        ((zc1.e0) objArr[0]).f443487a = linkedList;
        return i1.OK;
    }
}

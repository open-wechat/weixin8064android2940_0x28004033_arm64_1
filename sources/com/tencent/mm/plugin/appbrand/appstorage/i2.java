package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;

/* loaded from: classes8.dex */
public class i2 implements t6 {
    @Override // com.tencent.mm.vfs.t6
    public boolean accept(r6 r6Var) {
        return LuggageLocalFileObjectManager.g(r6Var, "store_", true);
    }
}

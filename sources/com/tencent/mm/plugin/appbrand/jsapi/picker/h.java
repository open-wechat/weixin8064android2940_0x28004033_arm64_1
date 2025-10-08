package com.tencent.mm.plugin.appbrand.jsapi.picker;

import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes.dex */
final class h implements com.tencent.mm.ipcinvoker.k0 {
    private h() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        StringBuilder sb6 = new StringBuilder();
        ((cx.c) ((dx.n) n0.c(dx.n.class))).getClass();
        sb6.append(j1.u().h());
        sb6.append("address");
        String string = sb6.toString();
        return w6.k(string) ? new IPCString(string) : new IPCString("");
    }
}

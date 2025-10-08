package com.tencent.mm.plugin.webview.luggage;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.vfs.w6;

@ve0.a
/* loaded from: classes.dex */
class u2 implements com.tencent.mm.ipcinvoker.j {
    private u2() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        String str = iPCString.f64406d;
        rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
        String str2 = iPCString.f64406d;
        ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
        String strC = com.tencent.mm.modelavatar.g.c(str2, false, false);
        if (!w6.k(strC)) {
            wi4.a.a(new t2(this, str));
        }
        rVar.a(new IPCString(strC));
    }
}

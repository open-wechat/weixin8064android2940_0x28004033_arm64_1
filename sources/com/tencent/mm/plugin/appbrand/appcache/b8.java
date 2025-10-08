package com.tencent.mm.plugin.appbrand.appcache;

@cv4.b
/* loaded from: classes6.dex */
public class b8 extends bv4.w {
    public final void aa(String str, com.tencent.mm.vfs.b7 b7Var) {
        com.tencent.mm.vfs.r6[] r6VarArrG;
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
        if (!r6Var.m() || !r6Var.w() || (r6VarArrG = r6Var.G(b7Var)) == null || r6VarArrG.length <= 0) {
            return;
        }
        for (com.tencent.mm.vfs.r6 r6Var2 : r6VarArrG) {
            com.tencent.mm.vfs.w6.f(r6Var2.t());
            com.tencent.mm.sdk.platformtools.m2.j("WxaJsCacheStorage", "clear file:%s", r6Var2.getName());
        }
    }
}

package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes8.dex */
public final class a0 implements w {
    public a0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String str, b0 b0Var) {
        if (!(str == null || str.length() == 0)) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            if (!com.tencent.mm.modelavatar.b1.da().l(str, false)) {
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.l0 l0Var = new com.tencent.mm.modelavatar.l0();
                l0Var.a(str, new z(l0Var, b0Var, str));
                return;
            }
        }
        if (b0Var != null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.y yVarDa = com.tencent.mm.modelavatar.b1.da();
            if (str == null) {
                str = "";
            }
            b0Var.a(yVarDa.g(str, false));
        }
    }
}

package com.tencent.mm.vfs;

import java.util.Set;

/* loaded from: classes10.dex */
public final class o7 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final o7 f199803d = new o7();

    public o7() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean z16;
        r ctx = (r) obj;
        q2 fs5 = (q2) obj2;
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(fs5, "fs");
        Set setV0 = ph5.n0.V0(ctx.f199835b.values());
        for (q2 q2Var : e8.b(fs5, null)) {
            if (q2Var instanceof h4) {
                h4 h4Var = (h4) q2Var;
                if (setV0.contains(h4Var.f199661e)) {
                    String str = "Delete all main path found: " + h4Var.f199661e;
                    wk5.t tVar = p7.f199813a;
                    if (vs4.c.a()) {
                        z16 = true;
                    } else {
                        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                        z16 = false;
                    }
                    if (z16) {
                        throw new AssertionError(str);
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("VFS.VFSRuleChecker", str, null);
                    return Boolean.FALSE;
                }
            }
        }
        return Boolean.TRUE;
    }
}

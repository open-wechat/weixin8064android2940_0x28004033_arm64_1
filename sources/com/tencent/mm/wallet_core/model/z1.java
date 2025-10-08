package com.tencent.mm.wallet_core.model;

import java.util.HashSet;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.r3;

/* loaded from: classes10.dex */
public final class z1 {

    /* renamed from: a */
    public static final z1 f200684a = new z1();

    /* renamed from: b */
    public static final HashSet f200685b = new HashSet();

    /* renamed from: c */
    public static final HashSet f200686c = new HashSet();

    public final void a(kotlinx.coroutines.x0 x0Var) {
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
    }

    public final kotlinx.coroutines.x0 b() {
        Object objA = r3.a(null, 1, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        return kotlinx.coroutines.y0.a(((b3) objA).plus(kotlinx.coroutines.internal.b0.f293133a).plus(new kotlinx.coroutines.w0("WalletPagDownloadScope")));
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0224 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r17, java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.wallet_core.model.z1.c(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d(String str) {
        HashSet hashSet = f200685b;
        synchronized (hashSet) {
            hashSet.remove(str);
            HashSet hashSet2 = new HashSet();
            for (di5.a aVar : f200686c) {
                if (((Boolean) aVar.invoke()).booleanValue()) {
                    hashSet2.add(aVar);
                }
            }
            f200686c.removeAll(hashSet2);
        }
    }
}

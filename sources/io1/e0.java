package io1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f271511d = new e0();

    @Override // java.lang.Runnable
    public final void run() {
        l0 l0Var = l0.f271564a;
        m2.j("MicroMsg.CompressOriginalMediaService", "suspendTask", null);
        l0.f271567d = true;
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        if (com.tencent.matrix.lifecycle.owners.f0.f34152u && kotlin.jvm.internal.o.b(com.tencent.matrix.lifecycle.owners.f0.f34148q, "com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheProgressUI")) {
            ql3.f fVar = ql3.f.INSTANCE;
            Object[] objArr = new Object[2];
            objArr[0] = -50000;
            objArr[1] = Integer.valueOf(l0.f271570g ? 1 : -1);
            fVar.c(26980, objArr);
        }
    }
}

package pu4;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import pj0.u;
import rg0.j1;

/* loaded from: classes10.dex */
public final class f implements pj0.p {
    @Override // pj0.p
    public void a(pj0.d dVar, u status) {
        o task = (o) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        String strA = task.f330818f.a();
        boolean z16 = status == u.f327774f;
        i iVar = i.f330806a;
        m2.j("MicroMsg.StickerFileManager", "onLoaderFin: " + strA + ", " + z16, null);
        if (((o) i.f330813h.remove(strA)) == null || !((vg0.c) j1.p().a()).a()) {
            return;
        }
        new Intent();
    }
}

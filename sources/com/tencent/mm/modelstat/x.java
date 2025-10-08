package com.tencent.mm.modelstat;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.r6;
import rg0.j1;

/* loaded from: classes6.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f67469d;

    public x(w wVar, long j16) {
        this.f67469d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        r6 r6Var = new r6(j1.u().h());
        long j16 = this.f67469d;
        m2.j("MicroMsg.NetStatMsgExtension", "clearfile %s [%s]", Long.valueOf(w.Uc(r6Var, j16)), j1.u().h());
        m2.j("MicroMsg.NetStatMsgExtension", "clearfile %s [%s]", Long.valueOf(w.Uc(new r6(vj0.b.D()), j16)), vj0.b.D());
        m2.j("MicroMsg.NetStatMsgExtension", "clearfile %s [%s]", Long.valueOf(w.Uc(new r6(vj0.b.D()), j16)), vj0.b.D());
        m2.j("MicroMsg.NetStatMsgExtension", "clearfile %s [%s]", Long.valueOf(w.Uc(new r6(j1.u().e()), j16)), j1.u().e());
        String str = z2.f184811a;
        m2.j("MicroMsg.NetStatMsgExtension", "clearfile %s [%s]", Long.valueOf(w.Uc(new r6(str), j16)), str);
        m2.j("MicroMsg.NetStatMsgExtension", "clearfile finish %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}

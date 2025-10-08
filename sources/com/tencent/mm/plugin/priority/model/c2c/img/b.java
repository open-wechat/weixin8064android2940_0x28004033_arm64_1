package com.tencent.mm.plugin.priority.model.c2c.img;

import android.net.TrafficStats;
import bf3.k;
import bf3.l;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import we3.n;

/* loaded from: classes7.dex */
public class b extends kf3.a {

    /* renamed from: d */
    public final /* synthetic */ c f144369d;

    public b(c cVar) {
        this.f144369d = cVar;
    }

    @Override // kf3.a
    public String a() {
        return "Priority.CheckNetworkNetStatTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f144369d;
        long uidRxBytes = TrafficStats.getUidRxBytes(cVar.f144377n);
        long uidTxBytes = TrafficStats.getUidTxBytes(cVar.f144377n);
        long j16 = (uidRxBytes - cVar.f144375i) + (uidTxBytes - cVar.f144376m);
        if (j16 <= 20480) {
            cVar.f144374h = false;
            cVar.d();
            return;
        }
        m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "byteDelta %d", Long.valueOf(j16));
        cVar.f144375i = uidRxBytes;
        cVar.f144376m = uidTxBytes;
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        l lVar = nVar.f391484u;
        b bVar = new b(cVar);
        k kVar = lVar.f15070b;
        if (kVar != null) {
            lVar.f15070b.sendMessageDelayed(kVar.obtainMessage(1, bVar), 1000L);
        }
    }
}

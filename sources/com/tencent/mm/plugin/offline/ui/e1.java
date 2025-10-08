package com.tencent.mm.plugin.offline.ui;

import android.os.Looper;
import com.tencent.mm.autogen.events.SyncOfflineTokenEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.dy;

/* loaded from: classes10.dex */
public class e1 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f143806d;

    public e1() {
        super(0);
        this.f143806d = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SyncOfflineTokenEvent syncOfflineTokenEvent = (SyncOfflineTokenEvent) iEvent;
        if (rg0.j1.a() && (syncOfflineTokenEvent instanceof SyncOfflineTokenEvent)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncOfflineTokenListener", "SyncOfflineTokenListener -> updateToken()", null);
            dy dyVar = syncOfflineTokenEvent.f52214g;
            boolean z16 = dyVar.f212662a;
            boolean z17 = dyVar.f212663b == 1;
            if (z17) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(135L, 25L, 1L, true);
            }
            if (z16) {
                this.f143806d.postDelayed(new c1(this, syncOfflineTokenEvent, z17), 10000L);
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(new d1(this, syncOfflineTokenEvent, z17));
            }
        }
        return false;
    }
}

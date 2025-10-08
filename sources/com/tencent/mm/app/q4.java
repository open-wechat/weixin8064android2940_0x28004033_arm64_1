package com.tencent.mm.app;

import com.tencent.mm.autogen.events.MediaLeakEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.qj;

/* loaded from: classes13.dex */
public class q4 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f51139d;

    /* renamed from: e, reason: collision with root package name */
    public static int f51140e;

    /* renamed from: f, reason: collision with root package name */
    public static int f51141f;

    public q4() {
        super(0);
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            f51140e = 2;
            f51141f = 12;
        } else if (com.tencent.mm.sdk.platformtools.a3.v()) {
            f51140e = 22;
            f51141f = 32;
        } else if (com.tencent.mm.sdk.platformtools.a3.m()) {
            f51140e = 42;
            f51141f = 52;
        }
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        MediaLeakEvent mediaLeakEvent = (MediaLeakEvent) iEvent;
        if (mediaLeakEvent == null) {
            return false;
        }
        qj qjVar = mediaLeakEvent.f51839g;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MediaLeakReporter", "event audio[%b %d] mediaplayer[%b %d] audioRecord[%b %d] hadRpt[%b]", Boolean.valueOf(qjVar.f213918a), Integer.valueOf(qjVar.f213919b), Boolean.valueOf(qjVar.f213920c), Integer.valueOf(qjVar.f213921d), Boolean.valueOf(qjVar.f213922e), Integer.valueOf(qjVar.f213923f), Boolean.valueOf(f51139d));
        if (qjVar.f213918a) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(650L, f51140e, 1L, false);
        }
        if (qjVar.f213920c) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(650L, f51141f, 1L, false);
        }
        if (qjVar.f213922e) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(650L, f51141f + 1, 1L, false);
        }
        if (f51139d) {
            return false;
        }
        if (qjVar.f213919b <= 10 && qjVar.f213921d <= 10 && qjVar.f213923f < 1) {
            return false;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.i("mediaLeak", sn.f.b(), null);
        f51139d = true;
        return false;
    }
}

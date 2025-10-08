package com.tencent.mm.plugin.hp.model;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import kg5.b;
import rg0.j1;

/* loaded from: classes9.dex */
public class TinkerBootsActivateListener extends IListener<ActivateEvent> {

    /* renamed from: d, reason: collision with root package name */
    public static long f133933d;

    public TinkerBootsActivateListener() {
        super(b0.f50648d);
        this.__eventId = -1435144905;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        if (!((ActivateEvent) iEvent).f51310g.f212526a && j1.a()) {
            if (f133933d == 0) {
                f133933d = ((Long) j1.u().d().m(y2.USERINFO_TINKER_BOOTS_CHECK_LAST_TIME_LONG, 0L)).longValue();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - f133933d >= 21600000) {
                try {
                    if (b.e() != null) {
                        b.e().a(false);
                        m2.j("MicroMsg.Tinker.TinkerBootsActivateListener", "callback post task and fetchPatchUpdate false", null);
                        f133933d = jCurrentTimeMillis;
                        j1.u().d().x(y2.USERINFO_TINKER_BOOTS_CHECK_LAST_TIME_LONG, Long.valueOf(jCurrentTimeMillis));
                    }
                } catch (Throwable th6) {
                    m2.n("MicroMsg.Tinker.TinkerBootsActivateListener", th6, "failure.", new Object[0]);
                }
            }
        }
        return false;
    }
}

package com.tencent.mm.pluginsdk.res.downloader.model;

import android.content.Context;
import com.tencent.mm.autogen.events.AppActiveEvent;
import com.tencent.mm.network.s0;
import com.tencent.mm.sdk.event.IListener;
import java.util.Iterator;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public final class d0 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final s0 f179369d = new c0(this);

    /* renamed from: e, reason: collision with root package name */
    public final IListener f179370e;

    static {
        new d0();
    }

    public d0() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f179370e = new IListener<AppActiveEvent>(this, b0Var) { // from class: com.tencent.mm.pluginsdk.res.downloader.model.PinResDownloaderCore$2
            {
                this.__eventId = 2123042947;
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0065  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r6) {
                /*
                    r5 = this;
                    com.tencent.mm.autogen.events.AppActiveEvent r6 = (com.tencent.mm.autogen.events.AppActiveEvent) r6
                    dl.q r6 = r6.f51323g
                    boolean r6 = r6.f213887a
                    r0 = 0
                    if (r6 != 0) goto L73
                    java.lang.Class<c70.n2> r6 = c70.n2.class
                    bv4.m r6 = bv4.n0.c(r6)
                    c70.n2 r6 = (c70.n2) r6
                    com.tencent.mm.feature.performance.q r6 = (com.tencent.mm.feature.performance.q) r6
                    r6.getClass()
                    r6 = 84
                    boolean r1 = nh.d.h(r6)
                    if (r1 == 0) goto L65
                    wg.t r1 = wg.t.k()
                    wg.c r1 = r1.c()
                    java.lang.Class<c70.r2> r2 = c70.r2.class
                    bv4.m r3 = bv4.n0.c(r2)
                    c70.r2 r3 = (c70.r2) r3
                    r4 = 60002(0xea62, float:8.4081E-41)
                    com.tencent.mm.feature.performance.q r3 = (com.tencent.mm.feature.performance.q) r3
                    r3.Ca(r4, r1)
                    java.lang.Class<c70.q2> r1 = c70.q2.class
                    bv4.m r1 = bv4.n0.c(r1)
                    c70.q2 r1 = (c70.q2) r1
                    com.tencent.mm.feature.performance.q r1 = (com.tencent.mm.feature.performance.q) r1
                    r1.getClass()
                    boolean r1 = nh.i0.f311270b
                    if (r1 == 0) goto L52
                    java.lang.String r1 = "skip resume onCallback for low energy: doze mode on!"
                    r3 = 0
                    java.lang.String r4 = "MicroMsg.PinResDownloaderCore"
                    com.tencent.mm.sdk.platformtools.m2.s(r4, r1, r3)
                    r1 = 1
                    goto L53
                L52:
                    r1 = r0
                L53:
                    if (r1 == 0) goto L65
                    bv4.m r1 = bv4.n0.c(r2)
                    c70.r2 r1 = (c70.r2) r1
                    com.tencent.mm.feature.performance.q r1 = (com.tencent.mm.feature.performance.q) r1
                    r1.getClass()
                    long r1 = (long) r6
                    yh.o.a(r1)
                    goto L73
                L65:
                    rd5.u0 r6 = rd5.t0.f344539d
                    com.tencent.mm.pluginsdk.res.downloader.model.h0 r1 = new com.tencent.mm.pluginsdk.res.downloader.model.h0
                    r1.<init>()
                    java.lang.String r2 = "PostTaskCheckResume-Check"
                    rd5.t0 r6 = (rd5.t0) r6
                    r6.h(r1, r2)
                L73:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.model.PinResDownloaderCore$2.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        Iterator it = m0.a().iterator();
        while (it.hasNext()) {
            com.tencent.mm.pluginsdk.res.downloader.checkresupdate.n nVar = (com.tencent.mm.pluginsdk.res.downloader.checkresupdate.n) ((o) it.next());
            nVar.f179327b.alive();
            com.tencent.mm.app.x.INSTANCE.a(nVar.f179326a);
            j1.e().k(new com.tencent.mm.pluginsdk.res.downloader.checkresupdate.m(nVar), 10000L);
        }
        j1.n().a(this.f179369d);
        this.f179370e.alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        j1.n().d(this.f179369d);
        this.f179370e.dead();
        Iterator it = m0.a().iterator();
        while (it.hasNext()) {
            com.tencent.mm.pluginsdk.res.downloader.checkresupdate.n nVar = (com.tencent.mm.pluginsdk.res.downloader.checkresupdate.n) ((o) it.next());
            nVar.f179327b.dead();
            com.tencent.mm.app.x.INSTANCE.p(nVar.f179326a);
        }
    }
}

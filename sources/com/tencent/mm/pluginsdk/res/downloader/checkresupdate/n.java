package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.app.l2;
import com.tencent.mm.autogen.events.PriorityTickPostSyncTaskEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes7.dex */
public final class n implements com.tencent.mm.pluginsdk.res.downloader.model.o {

    /* renamed from: a, reason: collision with root package name */
    public final l2 f179326a = new l(this);

    /* renamed from: b, reason: collision with root package name */
    public final IListener f179327b;

    /* renamed from: c, reason: collision with root package name */
    public final a0 f179328c;

    public n() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f179327b = new IListener<PriorityTickPostSyncTaskEvent>(this, b0Var) { // from class: com.tencent.mm.pluginsdk.res.downloader.checkresupdate.CheckResUpdateHelper$CheckResUpdateResDownloaderPlugin$2
            {
                this.__eventId = 1590499177;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.UO, 0) == 1) {
                    p0.b();
                }
                return false;
            }
        };
        this.f179328c = new a0();
    }
}

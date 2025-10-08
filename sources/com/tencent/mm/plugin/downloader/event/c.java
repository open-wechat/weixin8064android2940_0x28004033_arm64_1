package com.tencent.mm.plugin.downloader.event;

import android.content.BroadcastReceiver;
import android.os.Bundle;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.GetAppIdByUrlEvent;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.plugin.downloader.model.g1;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hx.i1;
import hx.k1;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import zq.g;
import zq.n;
import zq.q;

/* loaded from: classes9.dex */
public class c implements g1 {

    /* renamed from: d, reason: collision with root package name */
    public static c f91546d;

    /* renamed from: e, reason: collision with root package name */
    public static BroadcastReceiver f91547e;

    /* renamed from: f, reason: collision with root package name */
    public static final Set f91548f = new CopyOnWriteArraySet();

    /* renamed from: g, reason: collision with root package name */
    public static final Set f91549g = new CopyOnWriteArraySet();

    /* renamed from: h, reason: collision with root package name */
    public static final IListener f91550h;

    static {
        final b0 b0Var = b0.f50648d;
        f91550h = new IListener<GetAppIdByUrlEvent>(b0Var) { // from class: com.tencent.mm.plugin.downloader.event.DownloadEventBus$1
            {
                this.__eventId = 566931480;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                os1.a aVarE;
                GetAppIdByUrlEvent getAppIdByUrlEvent = (GetAppIdByUrlEvent) iEvent;
                String str = getAppIdByUrlEvent.f51724g.f212798a;
                if (x8.K0(str) || (aVarE = m0.e(str)) == null) {
                    return false;
                }
                getAppIdByUrlEvent.f51725h.f212923a = aVarE.field_appId;
                return false;
            }
        };
    }

    public static void a(int i16, long j16) {
        m2.j("MicroMsg.DownloadEventBus", "dispatch event = %d, id = %d", Integer.valueOf(i16), Long.valueOf(j16));
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            return;
        }
        Iterator it = ((CopyOnWriteArraySet) f91548f).iterator();
        while (it.hasNext()) {
            ((i1) it.next()).P(i16, aVarC.field_downloadId);
        }
        for (q qVar : ((zq.c) g.f(k1.class)).all()) {
            if (g.d(g.f446839c, qVar)) {
                ((k1) ((n) qVar.get())).P(i16, aVarC.field_downloadId);
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString("appId", aVarC.field_appId);
        bundle.putInt("state", aVarC.field_status);
        long j17 = aVarC.field_totalSize;
        if (j17 > 0) {
            bundle.putInt("progress", (int) ((aVarC.field_downloadedSize * 100) / j17));
        }
        bundle.putBoolean("downloadInWidget", aVarC.field_fromDownloadApp);
        bundle.putInt("event", i16);
        ToolsProcessIPCService.a(bundle, b.class, null);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        a(5, j16);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) {
        a(3, j16);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
        a(8, j16);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
        a(6, j16);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
        a(7, j16);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
        a(2, j16);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        a(1, j16);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        a(4, j16);
    }
}

package com.tencent.mm.plugin.ting.notification;

import android.content.Context;
import android.media.session.MediaController;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import f74.u7;
import g74.a;
import gf5.bc0;
import gf5.vc0;
import i84.q;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n84.b;
import n84.c;
import n84.d;
import n84.e;
import n84.f;
import n84.t;
import vj.i9;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ting/notification/TingBroadcastReceiver1;", "Lcom/tencent/mm/plugin/ting/notification/BaseTingBroadcastReceiver;", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingBroadcastReceiver1 extends BaseTingBroadcastReceiver {
    @Override // com.tencent.mm.plugin.ting.notification.BaseTingBroadcastReceiver
    public void a(Context context, int i16, int i17) {
        o.g(context, "context");
        m2.j("MicroMsg.TingBroadcastReceiver1", "enter tingBizType: " + i16, null);
        a aVar = a.f236588e;
        if (i16 == 1) {
            ((u7) ((k8) ((i9) n0.c(i9.class))).Ka()).w(context, vc0.TingScene_SystemControl);
            return;
        }
        bc0 bc0VarA = bc0.a(i17);
        if (bc0VarA != null) {
            int iOrdinal = bc0VarA.ordinal();
            (iOrdinal != 0 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 7 ? iOrdinal != 8 ? iOrdinal != 9 ? c.f309406a : e.f309408a : t.f309424a : d.f309407a : b.f309405a : f.f309409a : n84.a.f309404a).r();
            return;
        }
        m2.s("MicroMsg.TingBroadcastReceiver1", "enter not support tingBizType: " + i16 + ", playAppId: " + i17, null);
    }

    @Override // com.tencent.mm.plugin.ting.notification.BaseTingBroadcastReceiver
    public void b() {
        MediaController.TransportControls transportControls;
        m2.j("MicroMsg.TingBroadcastReceiver1", "next", null);
        zs4.b.g(i84.o.f268357d);
        MediaController mediaController = q.f268360b;
        if (mediaController == null || (transportControls = mediaController.getTransportControls()) == null) {
            return;
        }
        transportControls.skipToNext();
    }

    @Override // com.tencent.mm.plugin.ting.notification.BaseTingBroadcastReceiver
    public void c() {
        MediaController.TransportControls transportControls;
        m2.j("MicroMsg.TingBroadcastReceiver1", "pause", null);
        zs4.b.g(i84.o.f268357d);
        MediaController mediaController = q.f268360b;
        if (mediaController == null || (transportControls = mediaController.getTransportControls()) == null) {
            return;
        }
        transportControls.pause();
    }

    @Override // com.tencent.mm.plugin.ting.notification.BaseTingBroadcastReceiver
    public void d() {
        MediaController.TransportControls transportControls;
        m2.j("MicroMsg.TingBroadcastReceiver1", "pre", null);
        zs4.b.g(i84.o.f268357d);
        MediaController mediaController = q.f268360b;
        if (mediaController == null || (transportControls = mediaController.getTransportControls()) == null) {
            return;
        }
        transportControls.skipToPrevious();
    }

    @Override // com.tencent.mm.plugin.ting.notification.BaseTingBroadcastReceiver
    public void e() {
        MediaController.TransportControls transportControls;
        m2.j("MicroMsg.TingBroadcastReceiver1", "resume", null);
        zs4.b.g(i84.o.f268357d);
        MediaController mediaController = q.f268360b;
        if (mediaController == null || (transportControls = mediaController.getTransportControls()) == null) {
            return;
        }
        transportControls.play();
    }
}

package com.tencent.mm.plugin.ting.notification;

import android.media.session.MediaController;
import b94.e2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import f74.v4;
import i84.o;
import i84.q;
import kotlin.Metadata;
import o74.k;
import o74.m;
import o74.r;
import pa0.z2;
import vj.ka;
import vj.q8;
import zs4.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ting/notification/TingBroadcastReceiver;", "Lcom/tencent/mm/plugin/ting/notification/BaseTingBroadcastReceiver;", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingBroadcastReceiver extends BaseTingBroadcastReceiver {
    @Override // com.tencent.mm.plugin.ting.notification.BaseTingBroadcastReceiver
    public void b() {
        MediaController.TransportControls transportControls;
        MediaController.TransportControls transportControls2;
        m2.j("MicroMsg.TingBroadcastReceiver", "next", null);
        if (((z2) ((q8) n0.c(q8.class))).Fa()) {
            b.g(o.f268357d);
            MediaController mediaController = q.f268360b;
            if (mediaController == null || (transportControls2 = mediaController.getTransportControls()) == null) {
                return;
            }
            transportControls2.skipToNext();
            return;
        }
        e2 e2VarH0 = r.f317237d.h0();
        if ((e2VarH0 != null ? v4.b(e2VarH0) : null) == ka.f383151f) {
            m2.j("MicroMsg.TingMediaController", "dot not do tryConnect for idle now", null);
        } else {
            b.g(k.f317228d);
        }
        MediaController mediaController2 = m.f317231b;
        if (mediaController2 == null || (transportControls = mediaController2.getTransportControls()) == null) {
            return;
        }
        transportControls.skipToNext();
    }

    @Override // com.tencent.mm.plugin.ting.notification.BaseTingBroadcastReceiver
    public void c() {
        MediaController.TransportControls transportControls;
        MediaController.TransportControls transportControls2;
        m2.j("MicroMsg.TingBroadcastReceiver", "pause", null);
        if (((z2) ((q8) n0.c(q8.class))).Fa()) {
            b.g(o.f268357d);
            MediaController mediaController = q.f268360b;
            if (mediaController == null || (transportControls2 = mediaController.getTransportControls()) == null) {
                return;
            }
            transportControls2.pause();
            return;
        }
        e2 e2VarH0 = r.f317237d.h0();
        if ((e2VarH0 != null ? v4.b(e2VarH0) : null) == ka.f383151f) {
            m2.j("MicroMsg.TingMediaController", "dot not do tryConnect for idle now", null);
        } else {
            b.g(k.f317228d);
        }
        MediaController mediaController2 = m.f317231b;
        if (mediaController2 == null || (transportControls = mediaController2.getTransportControls()) == null) {
            return;
        }
        transportControls.pause();
    }

    @Override // com.tencent.mm.plugin.ting.notification.BaseTingBroadcastReceiver
    public void d() {
        MediaController.TransportControls transportControls;
        MediaController.TransportControls transportControls2;
        m2.j("MicroMsg.TingBroadcastReceiver", "pre", null);
        if (((z2) ((q8) n0.c(q8.class))).Fa()) {
            b.g(o.f268357d);
            MediaController mediaController = q.f268360b;
            if (mediaController == null || (transportControls2 = mediaController.getTransportControls()) == null) {
                return;
            }
            transportControls2.skipToPrevious();
            return;
        }
        e2 e2VarH0 = r.f317237d.h0();
        if ((e2VarH0 != null ? v4.b(e2VarH0) : null) == ka.f383151f) {
            m2.j("MicroMsg.TingMediaController", "dot not do tryConnect for idle now", null);
        } else {
            b.g(k.f317228d);
        }
        MediaController mediaController2 = m.f317231b;
        if (mediaController2 == null || (transportControls = mediaController2.getTransportControls()) == null) {
            return;
        }
        transportControls.skipToPrevious();
    }

    @Override // com.tencent.mm.plugin.ting.notification.BaseTingBroadcastReceiver
    public void e() {
        MediaController.TransportControls transportControls;
        MediaController.TransportControls transportControls2;
        m2.j("MicroMsg.TingBroadcastReceiver", "resume", null);
        if (((z2) ((q8) n0.c(q8.class))).Fa()) {
            b.g(o.f268357d);
            MediaController mediaController = q.f268360b;
            if (mediaController == null || (transportControls2 = mediaController.getTransportControls()) == null) {
                return;
            }
            transportControls2.play();
            return;
        }
        e2 e2VarH0 = r.f317237d.h0();
        if ((e2VarH0 != null ? v4.b(e2VarH0) : null) == ka.f383151f) {
            m2.j("MicroMsg.TingMediaController", "dot not do tryConnect for idle now", null);
        } else {
            b.g(k.f317228d);
        }
        MediaController mediaController2 = m.f317231b;
        if (mediaController2 == null || (transportControls = mediaController2.getTransportControls()) == null) {
            return;
        }
        transportControls.play();
    }
}

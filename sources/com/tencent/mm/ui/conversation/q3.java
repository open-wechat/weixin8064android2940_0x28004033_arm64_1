package com.tencent.mm.ui.conversation;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.autogen.events.DoingInitContactEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class q3 implements ht4.x0, kt4.a {

    /* renamed from: g */
    public static final q3 f195120g = new q3();

    /* renamed from: d */
    public final Vector f195121d;

    /* renamed from: e */
    public volatile boolean f195122e;

    /* renamed from: f */
    public final Callable f195123f;

    public q3() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<DoingInitContactEvent> iListener = new IListener<DoingInitContactEvent>(b0Var) { // from class: com.tencent.mm.ui.conversation.ConversationUnreadHelper$1
            {
                this.__eventId = -1611655951;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = ((DoingInitContactEvent) iEvent).f51440g.f212907a;
                if (i16 == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationUnreadHelper", "do init start", null);
                    this.f194402d.f195122e = true;
                } else if (i16 == 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationUnreadHelper", "do init end", null);
                    this.f194402d.f195122e = false;
                    this.f194402d.d();
                }
                return false;
            }
        };
        this.f195123f = new p3(this);
        this.f195121d = new Vector(8);
        iListener.alive();
        gl.b2.f248392w2.observe(b0Var, this);
        nt0.n8.b().getClass();
        ut0.c cVar = qt0.s1.INSTANCE.f339663d;
        Looper mainLooper = Looper.getMainLooper();
        ConcurrentHashMap concurrentHashMap = cVar.f375565a;
        if (!concurrentHashMap.contains(this)) {
            if (mainLooper != null) {
                concurrentHashMap.put(this, new Handler(mainLooper));
            } else {
                concurrentHashMap.put(this, Boolean.FALSE);
            }
        }
        d();
    }

    public static int a(com.tencent.mm.storage.p3 p3Var) {
        if (p3Var == null || p3Var.g1() <= 0) {
            if (p3Var == null || (!(p3Var.g2(8388608) || p3Var.g2(2097152)) || p3Var.i1() <= 0)) {
                return (p3Var == null || !com.tencent.mm.storage.d3.f4(p3Var.l1()) || p3Var.i1() <= 0) ? 0 : 1;
            }
            return 1;
        }
        if (com.tencent.mm.storage.d3.H3(p3Var.l1())) {
            return 1;
        }
        if (com.tencent.mm.storage.d3.b4(p3Var.l1())) {
            if (p3Var.g2(16) || p3Var.g2(64)) {
                return (p3Var.g2(64) && p3Var.g2(2048)) ? 0 : 1;
            }
            return 0;
        }
        if (com.tencent.mm.storage.d3.r4(p3Var.l1())) {
            return (p3Var.g2(512) || p3Var.g2(1024) || p3Var.g2(32768)) ? 1 : 0;
        }
        if (com.tencent.mm.storage.d3.a4(p3Var.l1()) && !nt0.n8.b().q().o(com.tencent.mm.storage.y2.USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC, true)) {
            return 1;
        }
        if (com.tencent.mm.storage.d3.B3(p3Var.l1()) && !nt0.n8.b().q().o(com.tencent.mm.storage.y2.USERINFO_WXA_CUSTOM_SESSION_MESSAGE_NOTICE_BOOLEAN_SYNC, true)) {
            return 1;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(p3Var.l1(), true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) != 0) {
            if (nt0.b2.N(d3VarN) && d3VarN.E2()) {
                return 1;
            }
            if (com.tencent.mm.storage.d3.E4(p3Var.l1()) && d3VarN.T == 0) {
                return 1;
            }
        }
        if (com.tencent.mm.storage.d3.A3(p3Var.l1())) {
            return 1;
        }
        return com.tencent.mm.storage.d3.Q3(p3Var.l1()) ? 0 : 2;
    }

    public int b() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(931, 25);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Integer num = 0;
        try {
            num = (Integer) ((p3) this.f195123f).call();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationUnreadHelper", "getTotalUnread error: " + e16, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationUnreadHelper", "getTotalUnread totalUnread:%s cost:%s", num, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final boolean c(kt4.c cVar) {
        com.tencent.mm.storage.d3 d3Var;
        kt4.b bVar = cVar.f294025a;
        if (bVar == kt4.b.f294022e || bVar == kt4.b.f294020c || (d3Var = (com.tencent.mm.storage.d3) cVar.f294028d) == null || ((int) d3Var.f61774x2) <= 0 || com.tencent.mm.storage.d3.u4(d3Var.h1())) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationUnreadHelper", "onContactStorageNotifyChange contact %s isMute %s, ChatRoomNotify %d", d3Var.h1(), Boolean.valueOf(nt0.b2.N(d3Var)), Integer.valueOf(d3Var.T));
        return true;
    }

    public final void d() {
        this.f195121d.add(null);
        ((rd5.t0) rd5.t0.f344539d).A("ConversationUnreadHelper");
        rd5.u0 u0Var = rd5.t0.f344539d;
        Callable callable = this.f195123f;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        Objects.requireNonNull(callable);
        t0Var.u(callable, 1000, "ConversationUnreadHelper");
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationUnreadHelper", "onNotifyChange username:%s isIniting:%s", str, Boolean.valueOf(this.f195122e));
            boolean z16 = true;
            if (!(y0Var instanceof com.tencent.mm.storage.o7)) {
                if (!(y0Var instanceof com.tencent.mm.storage.h7) || i16 == 5 || i16 == 2 || this.f195122e) {
                    return;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationUnreadHelper", "username is null", null);
                } else {
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
                    if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0 || com.tencent.mm.storage.d3.u4(str)) {
                        return;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationUnreadHelper", "onContactStorageNotifyChange contact isMute %s, ChatRoomNotify %d", Boolean.valueOf(nt0.b2.N(d3VarN)), Integer.valueOf(d3VarN.T));
                    }
                }
                d();
                return;
            }
            if (((ArrayList) nt0.e2.g()).contains(str)) {
                return;
            }
            if (i16 == 5) {
                d();
                return;
            }
            if (str == null) {
                return;
            }
            synchronized (this.f195121d) {
                Iterator it = this.f195121d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z16 = false;
                        break;
                    } else if (str.equals((String) it.next())) {
                        break;
                    }
                }
                if (!z16) {
                    this.f195121d.add(str);
                }
            }
            ((rd5.t0) rd5.t0.f344539d).A("ConversationUnreadHelper");
            rd5.u0 u0Var = rd5.t0.f344539d;
            Callable callable = this.f195123f;
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            Objects.requireNonNull(callable);
            t0Var.u(callable, 1000, "ConversationUnreadHelper");
        }
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        boolean z16;
        kt4.c cVar = (kt4.c) obj;
        if (this.f195122e) {
            return;
        }
        if (cVar.f294025a != kt4.b.f294023f) {
            if (c(cVar)) {
                d();
                return;
            }
            return;
        }
        HashMap map = cVar.f294029e;
        if (map == null) {
            z16 = true;
            break;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (c((kt4.c) ((Map.Entry) it.next()).getValue())) {
                z16 = true;
                break;
            }
        }
        z16 = false;
        if (z16) {
            d();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationUnreadHelper", "batch event %s", Boolean.valueOf(z16));
    }
}

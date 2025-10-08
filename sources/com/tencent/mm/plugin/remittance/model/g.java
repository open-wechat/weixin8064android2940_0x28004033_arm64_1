package com.tencent.mm.plugin.remittance.model;

import android.os.Looper;
import com.tencent.mm.autogen.events.ReceiveTransferAppMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import dl.aq;
import java.util.Iterator;
import nt0.b2;
import wq4.if4;
import wq4.lf4;

/* loaded from: classes9.dex */
public class g implements d4, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final long f147508d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f147509e;

    /* renamed from: f, reason: collision with root package name */
    public final if4 f147510f;

    /* renamed from: g, reason: collision with root package name */
    public e4 f147511g = null;

    /* renamed from: h, reason: collision with root package name */
    public int f147512h;

    /* renamed from: i, reason: collision with root package name */
    public final IListener f147513i;

    public g(long j16, if4 if4Var) {
        this.f147510f = null;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f147513i = new IListener<ReceiveTransferAppMsgEvent>(b0Var) { // from class: com.tencent.mm.plugin.remittance.model.MsgCheckTaskMgr$MsgCheckTask$1
            {
                this.__eventId = -85283268;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ReceiveTransferAppMsgEvent receiveTransferAppMsgEvent = (ReceiveTransferAppMsgEvent) iEvent;
                aq aqVar = receiveTransferAppMsgEvent.f52005g;
                if (aqVar.f212332d == null) {
                    return false;
                }
                g gVar = this.f147464d;
                if (!gVar.f147510f.f401538e.equals(aqVar.f212329a)) {
                    return false;
                }
                aq aqVar2 = receiveTransferAppMsgEvent.f52005g;
                i8 i8VarCh = sn0.g0.ch(aqVar2.f212331c, aqVar2.f212330b);
                if (i8VarCh == null || i8VarCh.getType() != 419430449) {
                    return false;
                }
                int i16 = aqVar2.f212332d.H0;
                m2.j("MicroMsg.MsgCheckTaskMgr", "MsgCheck msgID:%s transeferID:%s paySubType:%s", Long.valueOf(aqVar2.f212330b), aqVar2.f212329a, Integer.valueOf(i16));
                if ((i16 != 3 && i16 != 23 && i16 != 4 && i16 != 24 && i16 != 5 && i16 != 25 && i16 != 6 && i16 != 26) || gVar.f147509e) {
                    return false;
                }
                gVar.b();
                return false;
            }
        };
        this.f147508d = j16;
        this.f147509e = false;
        this.f147510f = if4Var;
    }

    public void a() {
        rg0.j1.d().a(6230, this);
        rg0.j1.d().a(4895, this);
        this.f147513i.alive();
        String str = this.f147510f.f401538e;
        long j16 = this.f147508d;
        m2.j("MicroMsg.MsgCheckTaskMgr", "start MsgCheckTask %s after %s", str, Long.valueOf(j16));
        this.f147512h = 1;
        if (this.f147511g == null) {
            this.f147511g = new e4(Looper.getMainLooper(), (d4) this, false);
        }
        long j17 = j16 * 1000;
        this.f147511g.c(j17, j17);
    }

    public void b() {
        if4 if4Var;
        rg0.j1.d().s(6230, this);
        rg0.j1.d().s(4895, this);
        this.f147513i.dead();
        e4 e4Var = this.f147511g;
        if (e4Var != null && !e4Var.e()) {
            this.f147511g.d();
            this.f147509e = false;
        }
        h hVar = h.f147537b;
        String str = this.f147510f.f401538e;
        lf4 lf4Var = hVar.f147538a;
        Iterator it = lf4Var.f404022d.iterator();
        while (true) {
            if (!it.hasNext()) {
                if4Var = null;
                break;
            } else {
                if4Var = (if4) it.next();
                if (str.equals(if4Var.f401538e)) {
                    break;
                }
            }
        }
        lf4Var.f404022d.remove(if4Var);
        hVar.b();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16 = n1Var instanceof j0;
        if4 if4Var = this.f147510f;
        if (z16) {
            j0 j0Var = (j0) n1Var;
            if (j0Var.f147555g.equals(if4Var.f401538e)) {
                if (i16 == 0 && i17 == 0) {
                    m2.j("MicroMsg.MsgCheckTaskMgr", "MsgCheck retCode:%s retMsg:%s transferID:%s", Integer.valueOf(j0Var.f147553e.f403084d), j0Var.f147553e.f403085e, if4Var.f401538e);
                    if (j0Var.f147553e.f403084d == 0) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23016, 1, if4Var.f401538e);
                        rk3.p.da().ga().e(if4Var.f401541h, j0Var.f147553e.f403086f, 0L);
                    }
                }
                b();
                return;
            }
            return;
        }
        if (n1Var instanceof l1) {
            l1 l1Var = (l1) n1Var;
            if (l1Var.f147571s.equals(if4Var.f401538e)) {
                if (i16 == 0 && i17 == 0) {
                    m2.j("MicroMsg.MsgCheckTaskMgr", "UnionMsgCheck retCode:%s retMsg:%s transferID:%s", Integer.valueOf(l1Var.f147570r.f402702d), l1Var.f147570r.f402703e, if4Var.f401538e);
                    if (l1Var.f147570r.f402702d == 0) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23016, 1, if4Var.f401538e);
                        rk3.p.da().ga().e(if4Var.f401541h, l1Var.f147570r.f402704f, 0L);
                    }
                }
                b();
            }
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16 = this.f147512h;
        if (i16 == 1) {
            if4 if4Var = this.f147510f;
            m2.j("MicroMsg.MsgCheckTaskMgr", "onTimerExpired, do MsgCheck scene, transferID:%s", if4Var.f401538e);
            this.f147509e = true;
            if (d3.d4(if4Var.f401541h) || b2.P(if4Var.f401541h)) {
                rg0.j1.d().g(new l1(if4Var.f401538e, if4Var.f401539f, if4Var.f401540g));
            } else {
                rg0.j1.d().g(new j0(if4Var.f401538e, if4Var.f401539f, if4Var.f401540g));
            }
            this.f147512h = 2;
            this.f147511g.c(18000L, 18000L);
        } else if (i16 == 2) {
            b();
        }
        return true;
    }
}

package com.tencent.mm.plugin.luckymoney.model;

import android.net.Uri;
import android.os.Looper;
import com.tencent.mm.autogen.events.WearActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import dl.g20;
import dl.h20;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class f6 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f136646d;

    /* renamed from: e, reason: collision with root package name */
    public y5 f136647e;

    /* renamed from: f, reason: collision with root package name */
    public s5 f136648f;

    /* renamed from: g, reason: collision with root package name */
    public i5 f136649g;

    /* renamed from: h, reason: collision with root package name */
    public final IListener f136650h;

    public f6() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<WearActionEvent> iListener = new IListener<WearActionEvent>(b0Var) { // from class: com.tencent.mm.plugin.luckymoney.model.WearLuckyLogic$1
            {
                this.__eventId = 1141445845;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WearActionEvent wearActionEvent = (WearActionEvent) iEvent;
                if (!(wearActionEvent instanceof WearActionEvent)) {
                    return false;
                }
                g20 g20Var = wearActionEvent.f52321g;
                if (g20Var.f212897a != 1) {
                    return false;
                }
                long j16 = g20Var.f212898b;
                f6 f6Var = this.f136493d;
                if (f6Var.f136646d) {
                    return false;
                }
                f6Var.f136646d = true;
                i8 i8VarCh = sn0.g0.ch("talker-ignore", j16);
                String strX1 = i8VarCh.X1();
                rn0.q qVarU = strX1 != null ? rn0.q.u(strX1) : null;
                if (qVarU == null) {
                    return false;
                }
                String str = qVarU.f347465p1;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                Uri uri = Uri.parse(str2);
                String queryParameter = uri.getQueryParameter("sendid");
                int iO = x8.O(uri.getQueryParameter("channelid"), 1);
                if (f6Var.f136647e != null) {
                    rg0.j1.i();
                    rg0.j1.n().f345592b.d(f6Var.f136647e);
                    f6Var.f136647e = null;
                }
                rg0.j1.i();
                rg0.j1.n().f345592b.a(1581, f6Var);
                y5 y5Var = new y5(1, iO, queryParameter, str2, 3, "v1.0", "");
                f6Var.f136647e = y5Var;
                y5Var.T = i8VarCh.V0();
                f6Var.f136647e.U = j16;
                rg0.j1.i();
                rg0.j1.n().f345592b.g(f6Var.f136647e);
                return false;
            }
        };
        this.f136650h = iListener;
        iListener.alive();
    }

    public final void a(long j16) {
        WearActionEvent wearActionEvent = new WearActionEvent();
        wearActionEvent.f52321g.f212897a = 2;
        h20 h20Var = wearActionEvent.f52322h;
        h20Var.f212983b = j16;
        h20Var.f212982a = 0L;
        h20Var.f212984c = "";
        wearActionEvent.b(Looper.getMainLooper());
    }

    public final void b(z0 z0Var, long j16, String str) {
        WearActionEvent wearActionEvent = new WearActionEvent();
        wearActionEvent.f52321g.f212897a = 2;
        h20 h20Var = wearActionEvent.f52322h;
        h20Var.f212983b = j16;
        h20Var.f212982a = z0Var.f137031q;
        h20Var.f212984c = z0Var.f137040z;
        h20Var.f212985d = new ArrayList();
        if (com.tencent.mm.storage.d3.E4(str)) {
            Iterator it = z0Var.M.iterator();
            while (it.hasNext()) {
                u4 u4Var = (u4) it.next();
                StringBuilder sb6 = new StringBuilder();
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                sb6.append(com.tencent.mm.modelavatar.b1.aa().i(u4Var.f136926e));
                sb6.append("=");
                sb6.append(u4Var.f136925d);
                sb6.append("=");
                sb6.append(u4Var.f136927f);
                h20Var.f212985d.add(sb6.toString());
            }
        }
        wearActionEvent.b(Looper.getMainLooper());
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        rg0.j1.i();
        rg0.j1.n().f345592b.s(1581, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(1685, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(1585, this);
        if (!(n1Var instanceof y5)) {
            if (!(n1Var instanceof s5)) {
                if (n1Var instanceof i5) {
                    this.f136646d = false;
                    i5 i5Var = (i5) n1Var;
                    if (i16 == 0 && i17 == 0) {
                        b(i5Var.f136698h, i5Var.f136703p, i5Var.f136704q);
                        return;
                    } else {
                        a(i5Var.f136703p);
                        return;
                    }
                }
                return;
            }
            this.f136646d = false;
            s5 s5Var = (s5) n1Var;
            if (i16 != 0 || i17 != 0) {
                a(s5Var.A);
                return;
            }
            z0 z0Var = s5Var.f136883h;
            if (z0Var.A == 2) {
                b(z0Var, s5Var.A, s5Var.f136886n);
                return;
            } else {
                a(s5Var.A);
                return;
            }
        }
        y5 y5Var = (y5) n1Var;
        if (i16 != 0 || i17 != 0) {
            this.f136646d = false;
            a(y5Var.U);
            return;
        }
        int i18 = y5Var.f137012s;
        if (i18 == 4) {
            if (this.f136649g != null) {
                rg0.j1.i();
                rg0.j1.n().f345592b.d(this.f136649g);
                this.f136649g = null;
            }
            rg0.j1.i();
            rg0.j1.n().f345592b.a(1585, this);
            i5 i5Var2 = new i5(y5Var.f137006m, 11, 0, y5Var.f137007n, "v1.0");
            this.f136649g = i5Var2;
            i5Var2.f136704q = y5Var.T;
            i5Var2.f136703p = y5Var.U;
            rg0.j1.i();
            rg0.j1.n().f345592b.g(this.f136649g);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wear.WearLuckyLogic", "start to get detail", null);
            return;
        }
        if (y5Var.f137013t == 1 || i18 == 5 || i18 == 1) {
            this.f136646d = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wear.WearLuckyLogic", "receive lucky already", null);
            a(y5Var.U);
            return;
        }
        if (this.f136648f != null) {
            rg0.j1.i();
            rg0.j1.n().f345592b.d(this.f136648f);
            this.f136648f = null;
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.a(1685, this);
        s5 s5Var2 = new s5(y5Var.f137004h, y5Var.f137005i, y5Var.f137006m, y5Var.f137007n, z4.l(), nt0.w1.m(), y5Var.T, "v1.0", y5Var.P);
        this.f136648f = s5Var2;
        s5Var2.A = y5Var.U;
        rg0.j1.i();
        rg0.j1.n().f345592b.g(this.f136648f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wear.WearLuckyLogic", "start to open lucky", null);
    }
}

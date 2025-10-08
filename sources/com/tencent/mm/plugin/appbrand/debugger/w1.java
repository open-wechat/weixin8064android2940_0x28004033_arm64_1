package com.tencent.mm.plugin.appbrand.debugger;

import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import wq4.bs6;
import wq4.ds6;
import wq4.gs6;
import wq4.hr6;
import wq4.or6;
import wq4.wr6;
import wq4.zr6;

/* loaded from: classes8.dex */
public class w1 extends kd1.c {

    /* renamed from: v, reason: collision with root package name */
    public nd1.e f73412v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ ia1.o0 f73413w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ x1 f73414x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(x1 x1Var, URI uri, ld1.b bVar, Map map, int i16, ia1.o0 o0Var) {
        super(uri, bVar, map, i16);
        this.f73414x = x1Var;
        this.f73413w = o0Var;
        this.f73412v = null;
    }

    @Override // kd1.c
    public void k(int i16, String str, boolean z16) {
        m2.j("MicroMsg.RemoteDebugSocket", "onClose,reason: %s, errCode = %d", str, Integer.valueOf(i16));
        ia1.o0 o0Var = this.f73413w;
        if (i16 != -1 && i16 != -2 && i16 != -3) {
            ((e1) o0Var).a(i16, str);
            return;
        }
        if (w4.s(a3.f181960a)) {
            ((e1) o0Var).b(str);
        } else {
            ((e1) o0Var).b("network is down");
            i16 = 1006;
        }
        ((e1) o0Var).a(i16, str);
    }

    @Override // kd1.c
    public void l(Exception exc) {
        m2.e("MicroMsg.RemoteDebugSocket", "onSocketError, ex: " + exc.toString(), null);
    }

    @Override // kd1.c
    public void m(nd1.e eVar) {
        nd1.e eVar2;
        nd1.d dVar = ((nd1.f) eVar).f310106b;
        nd1.d dVar2 = nd1.d.CONTINUOUS;
        if (dVar != dVar2 && !((nd1.f) eVar).f310105a) {
            this.f73412v = eVar;
            return;
        }
        nd1.f fVar = (nd1.f) eVar;
        if (fVar.f310106b != dVar2 || (eVar2 = this.f73412v) == null) {
            return;
        }
        if (eVar2.a().position() > 10485760) {
            m2.e("MicroMsg.RemoteDebugSocket", "Pending Frame exploded", null);
            this.f73412v = null;
            return;
        }
        try {
            ((nd1.f) this.f73412v).c(eVar);
        } catch (Exception e16) {
            m2.e("MicroMsg.RemoteDebugSocket", e16.getMessage(), null);
        }
        if (fVar.f310105a) {
            nd1.e eVar3 = this.f73412v;
            if (((nd1.f) eVar3).f310106b == nd1.d.BINARY) {
                o(eVar3.a());
            } else if (((nd1.f) eVar3).f310106b == nd1.d.TEXT) {
                try {
                    String strA = pd1.c.a(eVar3.a());
                    boolean z16 = x8.f182599a;
                    if (strA == null) {
                        strA = "";
                    }
                    n(strA);
                } catch (Exception e17) {
                    m2.e("MicroMsg.RemoteDebugSocket", e17.getMessage(), null);
                }
            }
            this.f73412v = null;
        }
    }

    @Override // kd1.c
    public void n(String str) {
        this.f73414x.f73416a.d(str);
        ((e1) this.f73413w).f73313a.f73325d.f();
    }

    @Override // kd1.c
    public void o(ByteBuffer byteBuffer) {
        g1 g1Var = ((e1) this.f73413w).f73313a;
        g1Var.f73325d.f();
        try {
            hr6 hr6Var = (hr6) new hr6().parseFrom(zc1.h.a(byteBuffer));
            com.tencent.mm.protobuf.g gVar = hr6Var.f400992f;
            if (gVar == null) {
                m2.s("MicroMsg.RemoteDebugJsEngine", "dataFormat.data is null", null);
                return;
            }
            byte[] bArr = gVar.f181696a;
            int i16 = hr6Var.f400990d;
            n1 n1Var = g1Var.f73329h;
            if (i16 == 2006) {
                or6 or6Var = (or6) new or6().parseFrom(bArr);
                n1Var.getClass();
                n1Var.b(or6Var.f406761d);
            } else if (i16 == 3001) {
                g1Var.X();
            } else if (i16 != 3002) {
                switch (i16) {
                    case 1001:
                        y1.c(g1Var.f73325d, hr6Var, ((zr6) new zr6().parseFrom(bArr)).f416355d, g1Var.f73331m, n1Var);
                        g1Var.f73325d.f();
                        break;
                    case 1002:
                        g1.J(g1Var, (ds6) new ds6().parseFrom(bArr), hr6Var);
                        break;
                    case 1003:
                        bs6 bs6Var = (bs6) new bs6().parseFrom(bArr);
                        a1 a1Var = g1Var.f73325d;
                        boolean z16 = bs6Var.f395908e;
                        a1Var.f73198y = z16;
                        m2.j("MicroMsg.RemoteDebugJsEngine", "onJoinRoom paged_data_switch: %b", Boolean.valueOf(z16));
                        if (y1.c(g1Var.f73325d, hr6Var, bs6Var.f395907d, g1Var.f73331m, n1Var)) {
                            g1.u(g1Var);
                            break;
                        }
                        break;
                    case 1004:
                        if (!g1Var.f73330i.isRunning()) {
                            n1Var.getClass();
                            m2.j("MicroMsg.RemoteDebugMsgMrg", "onQuitSilent", null);
                            n1Var.g();
                            l2 l2Var = n1Var.f73382c;
                            l2Var.setVisibility(8);
                            if (l2Var.getParent() instanceof ViewGroup) {
                                ((ViewGroup) l2Var.getParent()).removeView(l2Var);
                                l2Var.removeAllViews();
                            }
                            l2Var.f73359e = null;
                            break;
                        } else {
                            n1Var.getClass();
                            m2.j("MicroMsg.RemoteDebugMsgMrg", "onQuit", null);
                            n1Var.g();
                            l2 l2Var2 = n1Var.f73382c;
                            l2Var2.getClass();
                            x3.h(new c2(l2Var2));
                            x3.h(new f2(l2Var2));
                            x3.h(new g2(l2Var2));
                            break;
                        }
                    case 1005:
                        n1Var.e((gs6) new gs6().parseFrom(bArr), hr6Var);
                        break;
                    case 1006:
                        n1Var.d((wr6) new wr6().parseFrom(bArr), hr6Var);
                        s1.b(hr6Var, (z0) ((HashMap) g1Var.f73325d.f73191r).get(hr6Var.f400991e));
                        break;
                }
            } else {
                g1Var.f73325d.e(4);
                n1Var.f();
            }
            m2.j("MicroMsg.RemoteDebugJsEngine", "onSocketMessage cmd: %d", Integer.valueOf(hr6Var.f400990d));
        } catch (Throwable th6) {
            m2.e("MicroMsg.RemoteDebugJsEngine", "onSocketMessage %s", Log.getStackTraceString(th6));
        }
    }

    @Override // kd1.c
    public void p(od1.g gVar) {
        String str;
        e1 e1Var = (e1) this.f73413w;
        e1Var.getClass();
        m2.j("MicroMsg.RemoteDebugJsEngine", "onSocketOpen", null);
        e1Var.f73313a.f73325d.f();
        a1 a1Var = e1Var.f73313a.f73325d;
        a1Var.f73195v = 0;
        if (!TextUtils.isEmpty(a1Var.f73197x)) {
            m2.j("MicroMsg.RemoteDebugJsEngine", "onSocketOpen with wsEndpoint", null);
            g1 g1Var = e1Var.f73313a;
            g1Var.f73332n = true;
            g1.u(g1Var);
            e1Var.f73313a.X();
            return;
        }
        a1 a1Var2 = e1Var.f73313a.f73325d;
        synchronized (a1Var2) {
            str = a1Var2.f73176c;
        }
        if (!x8.K0(str)) {
            g1.v(e1Var.f73313a);
        }
        n1 n1Var = e1Var.f73313a.f73329h;
        n1Var.j();
        n1Var.f73391l = ((rd5.t0) rd5.t0.f344539d).d(new r1(n1Var), 100L, 1000L);
    }
}

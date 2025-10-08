package com.tencent.mm.booter;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;
import tq4.vh;
import wq4.ml4;

/* loaded from: classes11.dex */
public final class w1 {

    /* renamed from: a */
    public static final w1 f60676a = new w1();

    /* renamed from: b */
    public static final oh5.g f60677b;

    /* renamed from: c */
    public static final oh5.g f60678c;

    /* renamed from: d */
    public static final oh5.g f60679d;

    /* renamed from: e */
    public static final oh5.g f60680e;

    /* renamed from: f */
    public static final oh5.g f60681f;

    /* renamed from: g */
    public static final oh5.g f60682g;

    /* renamed from: h */
    public static final boolean f60683h;

    /* renamed from: i */
    public static final boolean f60684i;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f60677b = oh5.h.b(iVar, q1.f60645d);
        f60678c = oh5.h.b(iVar, t1.f60663d);
        f60679d = oh5.h.b(iVar, p1.f60640d);
        f60680e = oh5.h.b(iVar, o1.f60630d);
        f60681f = oh5.h.b(iVar, r1.f60649d);
        oh5.g gVarA = oh5.h.a(n1.f60543d);
        f60682g = gVarA;
        boolean z16 = false;
        boolean z17 = t2.a() && !((Boolean) ((oh5.n) gVarA).getValue()).booleanValue();
        f60683h = z17;
        if (z17 && nl.k.j(nl.k.S, null, 1, null)) {
            z16 = true;
        }
        f60684i = z16;
    }

    public static final ml4 b(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "<this>");
        ml4 ml4Var = new ml4();
        ml4Var.f405006d = u2.c(intent);
        ml4Var.f405007e = intent.getLongExtra("notfiy_recv_time", -1L);
        return ml4Var;
    }

    public static final ml4 e() {
        return (ml4) f60681f.getValue();
    }

    public final void a() {
        oh5.g gVar = f60677b;
        synchronized (((List) gVar.getValue())) {
            if (!((List) gVar.getValue()).isEmpty()) {
                ph5.h0.A((List) gVar.getValue(), i1.f60487d);
            }
        }
    }

    public final void c(Intent intent) {
        boolean z16 = false;
        int intExtra = intent.getIntExtra("notify_option_type", 0);
        if (intExtra == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PushToMain.NotifyReceiver", "receiveImp invalid opcode.", null);
            return;
        }
        if (!rg0.j1.a() || rg0.m.s()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PushToMain.NotifyReceiver", "receiveImp hasSetuin:%b  isHold:%b  opcode:%d", Boolean.valueOf(rg0.j1.a()), Boolean.valueOf(rg0.m.s()), Integer.valueOf(intExtra));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.NotifyReceiver", "doNotify: " + u2.a(intent), null);
        if (rg0.j1.d().f66669d == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.NotifyReceiver", "doNotify getDispatcher == null", null);
            rg0.j1.d().w(true);
        }
        if (intExtra == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.NotifyReceiver", "dealWithNetworkAvailable", null);
            if (!rg0.j1.a() || rg0.m.s()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.NotifyReceiver", "skip: accHasRead=" + rg0.j1.a() + ", isHeld=" + rg0.m.s(), null);
                return;
            }
            if (!rg0.j1.d().f66676n) {
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                if (context != null && !w4.x(w4.i(context))) {
                    z16 = true;
                }
                if (z16) {
                    rg0.j1.d().g(new dv0.v0(b(intent)));
                    return;
                }
            }
            ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().h(2);
            return;
        }
        if (intExtra != 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PushToMain.NotifyReceiver", "invalid opCode:" + intExtra, null);
            return;
        }
        long jC = u2.c(intent);
        int iB = u2.b(intent);
        ml4 ml4VarB = b(intent);
        byte[] byteArrayExtra = intent.getByteArrayExtra("notify_respBuf");
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("notify_skey");
        StringBuilder sb6 = new StringBuilder("dispatchNotify: func=");
        sb6.append(iB);
        sb6.append(", rcvTime=");
        sb6.append(ml4VarB.f405007e);
        sb6.append(", respBuf=");
        sb6.append(byteArrayExtra != null ? byteArrayExtra.length : -1);
        sb6.append(", sessionKey=");
        sb6.append(byteArrayExtra2 != null ? byteArrayExtra2.length : -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.NotifyReceiver", sb6.toString(), null);
        if (x8.M0(byteArrayExtra2) && iB != 3941) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PushToMain.NotifyReceiver", "illegal notify: sessionKey=" + byteArrayExtra2 + " func=" + iB, null);
            return;
        }
        if (!intent.getBooleanExtra("notify_kernel_pending", false) && !intent.getBooleanExtra("notify_service_pending", false) && intent.getIntExtra("notify_service_retry", 0) <= 0) {
            ((ti1.q0) ((co4.q) bv4.n0.c(co4.q.class))).da(intent, "dispatchNotify");
        }
        nl.w.i(iB);
        if (iB == 39) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.NotifyReceiver", "dispatch rtNEWSYNCCHECK", null);
            rg0.j1.d().g(new dv0.v0(ml4VarB));
            return;
        }
        if (iB == 138) {
            int iA = byteArrayExtra == null ? 7 : rj.u.a(byteArrayExtra, 0);
            int i16 = byteArrayExtra == null ? 2 : 1;
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(iA);
            objArr[1] = Integer.valueOf(i16);
            objArr[2] = Integer.valueOf(byteArrayExtra != null ? byteArrayExtra.length : -1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.NotifyReceiver", "dispatch MMFunc_NewSync selector:%d scnen:%d  respBuf:%d ", objArr);
            ((rd5.t0) rd5.t0.f344539d).C(new j1(iA, i16, ml4VarB));
            return;
        }
        if (iB != 268369921) {
            if (iB != 1000000205) {
                if (iB != 2147480001) {
                    ((rd5.t0) rd5.t0.f344539d).B(new m1(jC, iB, byteArrayExtra, byteArrayExtra2, ml4VarB));
                    return;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.NotifyReceiver", "dispatch MM_PKT_FCM_NOTIFY", null);
                    ((rd5.t0) rd5.t0.f344539d).C(new k1(ml4VarB));
                    return;
                }
            }
            StringBuilder sb7 = new StringBuilder("dispatch MM_PKT_NEW_SYNC_CHECK2_RESP, notify=");
            sb7.append(byteArrayExtra != null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.NotifyReceiver", sb7.toString(), null);
            vh vhVar = new vh();
            try {
                vhVar.fromProtoBuf(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PushToMain.NotifyReceiver", e16, null, new Object[0]);
            }
            ((rd5.t0) rd5.t0.f344539d).C(new l1(vhVar, ml4VarB));
            return;
        }
        if (!x8.M0(byteArrayExtra)) {
            kotlin.jvm.internal.o.d(byteArrayExtra);
            if (byteArrayExtra.length > 8) {
                int iA2 = rj.u.a(byteArrayExtra, 0);
                int iA3 = rj.u.a(byteArrayExtra, 4);
                if (iA3 != byteArrayExtra.length - 8) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PushToMain.NotifyReceiver", "respBuf length error len:" + byteArrayExtra.length, null);
                    return;
                } else {
                    byte[] bArr = new byte[iA3];
                    System.arraycopy(byteArrayExtra, 8, bArr, 0, iA3);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.NotifyReceiver", "dispatch MMFunc_ClientdefDataPush flag:%d bufLen:%d respBuf:%d recvTime:%d", Integer.valueOf(iA2), Integer.valueOf(iA3), Integer.valueOf(byteArrayExtra.length), Long.valueOf(ml4VarB.f405007e));
                    dv0.b1.a(iA2, bArr, byteArrayExtra2, ml4VarB);
                    return;
                }
            }
        }
        StringBuilder sb8 = new StringBuilder("respBuf error: ");
        sb8.append(byteArrayExtra != null ? byteArrayExtra.length : -1);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PushToMain.NotifyReceiver", sb8.toString(), null);
    }

    public final LinkedList d() {
        return (LinkedList) f60680e.getValue();
    }
}

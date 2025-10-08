package dv0;

import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import nt0.kc;
import wq4.b20;
import wq4.c20;
import wq4.d66;
import wq4.ml4;
import wq4.qk4;
import wq4.v56;

/* loaded from: classes11.dex */
public final class i2 extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f216343d;

    public i2(j2 j2Var) {
        this.f216343d = j2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        v56 v56Var;
        d66 d66Var;
        oh5.f0 f0Var;
        v56 v56Var2;
        boolean zEncode;
        LinkedList linkedList;
        w wVar;
        LinkedList linkedList2;
        c20 c20Var;
        LinkedList linkedList3;
        c20 c20Var2;
        LinkedList linkedList4;
        LinkedList linkedList5;
        if (!rg0.j1.a() || rg0.m.s() || rg0.j1.u() == null || rg0.j1.u().d() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncServiceHandler", "processResp accready:%s hold:%s accstg:%s ", Boolean.valueOf(rg0.j1.a()), Boolean.valueOf(rg0.m.s()), rg0.j1.u());
            return;
        }
        int iStartPerformance = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcReceiveMsgEnable(), WXHardCoderJNI.getInstance().getHcReceiveMsgDelay(), WXHardCoderJNI.getInstance().getHcReceiveMsgCPU(), WXHardCoderJNI.getInstance().getHcReceiveMsgIO(), WXHardCoderJNI.getInstance().getHcReceiveMsgThr() ? rg0.j1.e().c() : 0, WXHardCoderJNI.getInstance().getHcReceiveMsgTimeout(), 201, WXHardCoderJNI.getInstance().getHcReceiveMsgAction(), "MicroMsg.SyncServiceHandler");
        long jC = kc.c();
        synchronized (this.f216343d.f216359d) {
            byte[] bArrDecodeBytes = e2.f216291a.b().decodeBytes("process_data_list");
            if (bArrDecodeBytes != null) {
                v56Var = new v56();
                try {
                    v56Var.parseFrom(bArrDecodeBytes);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SyncServiceHandler", e16, "process parse data queue 1", new Object[0]);
                }
            } else {
                v56Var = null;
            }
            d66Var = (v56Var == null || (linkedList5 = v56Var.f412283d) == null) ? null : (d66) ph5.n0.X(linkedList5);
        }
        if (d66Var != null) {
            j2 j2Var = this.f216343d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "ProcessSyncData syncData", null);
            com.tencent.mm.plugin.zero.b1 b1Var = new com.tencent.mm.plugin.zero.b1();
            b1Var.b(new x(d66Var));
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            qk4 qk4Var = d66Var.f397192d;
            int size = (qk4Var == null || (c20Var2 = qk4Var.f408359e) == null || (linkedList4 = c20Var2.f396095e) == null) ? 0 : linkedList4.size();
            qk4 qk4Var2 = d66Var.f397192d;
            if (qk4Var2 != null && (c20Var = qk4Var2.f408359e) != null && (linkedList3 = c20Var.f396095e) != null) {
                int i16 = 0;
                for (Object obj : linkedList3) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    b20 b20Var = (b20) obj;
                    nl.w.h("SyncServiceHandler", b20Var);
                    nl.h hVar = nl.h.f312545a;
                    kotlin.jvm.internal.o.d(d66Var.f397192d);
                    System.currentTimeMillis();
                    x xVar = new x(d66Var);
                    ml4 ml4VarE = d66Var.f397202q;
                    if (ml4VarE == null) {
                        ml4VarE = com.tencent.mm.booter.w1.e();
                    }
                    if (!b1Var.d(xVar, i16, size, b20Var, false, ml4VarE, 2)) {
                        ql3.f.INSTANCE.idkeyStat(99L, 46L, 1L, false);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "processResp Single Cmd NetSync[%s] time:%s size:%s index:%s", Integer.valueOf(d66Var.f397197i), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(size), Integer.valueOf(i16));
                    i16 = i17;
                }
            }
            b1Var.a(new x(d66Var));
            synchronized (j2Var.f216359d) {
                byte[] bArrDecodeBytes2 = e2.f216291a.b().decodeBytes("process_data_list");
                if (bArrDecodeBytes2 != null) {
                    v56Var2 = new v56();
                    try {
                        v56Var2.parseFrom(bArrDecodeBytes2);
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SyncServiceHandler", e17, "process parse data queue 2", new Object[0]);
                    }
                } else {
                    v56Var2 = null;
                }
                d66 d66Var2 = (v56Var2 == null || (linkedList2 = v56Var2.f412283d) == null) ? null : (d66) ph5.h0.B(linkedList2);
                if (kotlin.jvm.internal.o.b(d66Var2 != null ? d66Var2.f397198m : null, d66Var.f397198m)) {
                    try {
                        zEncode = e2.f216291a.b().encode("process_data_list", v56Var2 != null ? v56Var2.toByteArray() : null);
                    } catch (Exception e18) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SyncServiceHandler", e18, "process save data queue", new Object[0]);
                        zEncode = false;
                    }
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("process save data queue saveResult:");
                    sb6.append(zEncode);
                    sb6.append(" QueueSize: ");
                    sb6.append((v56Var2 == null || (linkedList = v56Var2.f412283d) == null) ? null : Integer.valueOf(linkedList.size()));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", sb6.toString(), null);
                }
                wVar = (w) j2Var.f216358c.remove(Integer.valueOf(d66Var.f397197i));
            }
            j2Var.c(d66Var);
            if (d66Var.f397199n == 1) {
                ql3.f.INSTANCE.idkeyStat(99L, 104L, 1L, false);
            } else {
                ql3.f.INSTANCE.idkeyStat(99L, 105L, 1L, false);
            }
            ((h2) j2Var.f216356a).b(d66Var, wVar);
            int iStopPerformance = WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcReceiveMsgEnable(), iStartPerformance);
            ((rd5.t0) rd5.t0.f344539d).h(new i2(j2Var), j2.f216355f);
            j2Var.a(d66Var, g.f216319h);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "sync data process finish costTime:" + (kc.c() - jC) + " startPerformance:" + iStartPerformance + " stopPerformance:" + iStopPerformance, null);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "no sync data process", null);
        }
    }
}

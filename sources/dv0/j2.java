package dv0;

import android.os.PowerManager;
import com.tencent.mm.autogen.events.BypNewSyncEvent;
import com.tencent.mm.autogen.events.FinderSyncEvent;
import com.tencent.mm.autogen.events.OpenIMSyncEvent;
import com.tencent.mm.autogen.events.SnsSyncEvent;
import com.tencent.mm.autogen.events.StorySyncEvent;
import com.tencent.mm.plugin.appbrand.jsapi.mc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import nt0.kc;
import tq4.ci;
import wq4.c20;
import wq4.d66;
import wq4.nh5;
import wq4.qk4;
import wq4.v56;

/* loaded from: classes11.dex */
public final class j2 {

    /* renamed from: e */
    public static final ee5.b f216354e;

    /* renamed from: f */
    public static final String f216355f;

    /* renamed from: a */
    public final u f216356a;

    /* renamed from: b */
    public final LinkedList f216357b;

    /* renamed from: c */
    public final HashMap f216358c;

    /* renamed from: d */
    public final Object f216359d;

    static {
        ee5.b bVarA = ee5.b.a("SyncProcessorThreadTag");
        f216354e = bVarA;
        f216355f = bVarA.f220770a;
    }

    public j2(u finishCmdCallback) {
        kotlin.jvm.internal.o.g(finishCmdCallback, "finishCmdCallback");
        this.f216356a = finishCmdCallback;
        this.f216357b = new LinkedList();
        this.f216358c = new HashMap();
        this.f216359d = new Object();
    }

    public final void a(d66 d66Var, g gVar) {
        synchronized (this.f216357b) {
            LinkedList linkedList = this.f216357b;
            String str = d66Var.f397198m;
            if (str == null) {
                str = "";
            }
            if (linkedList.contains(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "already sync dataId " + d66Var.f397198m, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "onContinueSync dataId:" + d66Var.f397198m, null);
                LinkedList linkedList2 = this.f216357b;
                String str2 = d66Var.f397198m;
                if (str2 == null) {
                    str2 = "";
                }
                linkedList2.add(str2);
                ((h2) this.f216356a).a(d66Var, gVar);
            }
            if (this.f216357b.size() > 5) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "remove first dataId " + ((String) this.f216357b.removeFirst()), null);
            }
        }
    }

    public final void b(d66 syncData, w processor) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean zBooleanValue;
        v56 v56Var;
        boolean z16;
        int size;
        LinkedList linkedList;
        LinkedList linkedList2;
        kotlin.jvm.internal.o.g(syncData, "syncData");
        kotlin.jvm.internal.o.g(processor, "processor");
        long jC = kc.c();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(processor.hashCode());
        sb6.append('_');
        sb6.append(jC);
        syncData.f397198m = sb6.toString();
        syncData.f397197i = processor.hashCode();
        if (syncData.f397199n == 1) {
            ql3.f.INSTANCE.idkeyStat(99L, 100L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(99L, 101L, 1L, false);
        }
        if (!rg0.j1.a() || rg0.m.s() || rg0.j1.u() == null || rg0.j1.u().d() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncServiceHandler", "Error CmdProcHandler " + processor + " accHasReady:" + rg0.j1.a() + " hold:" + rg0.m.s() + " accstg:" + rg0.j1.u(), null);
            c(syncData);
            ((h2) this.f216356a).b(syncData, processor);
            ((h2) this.f216356a).a(syncData, g.f216315d);
            return;
        }
        qk4 qk4Var = syncData.f397192d;
        if (qk4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncServiceHandler", "Error SyncResponse " + processor + " accHasReady:" + rg0.j1.a() + " hold:" + rg0.m.s() + " accstg:" + rg0.j1.u(), null);
            ((h2) this.f216356a).b(syncData, processor);
            ((h2) this.f216356a).a(syncData, g.f216316e);
            return;
        }
        nl.h hVar = nl.h.f312545a;
        String from = "SyncServiceHandler-".concat(processor.getClass().getName());
        kotlin.jvm.internal.o.g(from, "from");
        c20 c20Var = qk4Var.f408359e;
        boolean zEncode = false;
        int size2 = (c20Var == null || (linkedList2 = c20Var.f396095e) == null) ? 0 : linkedList2.size();
        kotlin.jvm.internal.o.e(ql3.f.w(size2, new int[]{0, 1, 2, 3, 5, 10}, new Integer[]{Integer.valueOf(mc.CTRL_INDEX), 248, 247, 246, 245, 244, 243}), "null cannot be cast to non-null type kotlin.Int");
        ql3.f.INSTANCE.idkeyStat(99L, x8.q1((Integer) r0), 1L, false);
        try {
            Method method = PowerManager.class.getMethod("isScreenOn", new Class[0]);
            Object systemService = a3.f181960a.getSystemService("power");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            Object objInvoke = method.invoke((PowerManager) systemService, new Object[0]);
            kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            zBooleanValue = ((Boolean) objInvoke).booleanValue();
        } catch (Exception e16) {
            ql3.f.INSTANCE.idkeyStat(99L, 45L, 1L, false);
            Boolean bool = Boolean.TRUE;
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncServiceHandler", "reflectScreenOn invoke ERROR use isScreenOn:%s e:%s", bool, c4.c(e16));
            zBooleanValue = true;
        }
        if (!zBooleanValue) {
            ql3.f.INSTANCE.idkeyStat(99L, size2 > 0 ? 221L : 218L, 1L, false);
        } else if (vs4.c.f385905a) {
            ql3.f.INSTANCE.idkeyStat(99L, size2 > 0 ? 219L : 216L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(99L, size2 > 0 ? 220L : 217L, 1L, false);
        }
        long j16 = qk4Var.f408364m;
        if (String.valueOf(j16).length() == 10) {
            j16 *= 1000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j17 = jCurrentTimeMillis - j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "client time is:%s,server time is:%s,diff time is:%s, diff second time is:%s,just save millisecond diff time", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j17 / 1000));
        kc.g(j16);
        rg0.j1.b().E(qk4Var.f408362h, qk4Var.f408363i);
        rg0.m.B(qk4Var.f408362h);
        c20 c20Var2 = qk4Var.f408359e;
        if ((c20Var2 == null || (linkedList = c20Var2.f396095e) == null || !linkedList.isEmpty()) ? false : true) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "Empty CmdList " + syncData.toJSON(), null);
            d(syncData.f397193e, qk4Var, processor);
            c(syncData);
            ((h2) this.f216356a).b(syncData, processor);
            ((h2) this.f216356a).a(syncData, g.f216317f);
            return;
        }
        synchronized (this.f216359d) {
            this.f216358c.put(Integer.valueOf(syncData.f397197i), processor);
            byte[] bArrDecodeBytes = e2.f216291a.b().decodeBytes("process_data_list");
            if (bArrDecodeBytes != null) {
                v56Var = new v56();
                try {
                    v56Var.parseFrom(bArrDecodeBytes);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SyncServiceHandler", e17, "parse data queue", new Object[0]);
                }
            } else {
                v56Var = new v56();
            }
            z16 = v56Var.f412283d.size() < 4;
            v56Var.f412283d.add(syncData);
            size = v56Var.f412283d.size();
            try {
                zEncode = e2.f216291a.b().encode("process_data_list", v56Var.toByteArray());
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SyncServiceHandler", e18, "save data queue", new Object[0]);
            }
            if (zEncode) {
                d(syncData.f397193e, qk4Var, processor);
            } else {
                ql3.f.INSTANCE.idkeyStat(99L, 53L, 1L, false);
            }
            if (syncData.f397199n == 1) {
                ql3.f.INSTANCE.idkeyStat(99L, 102L, 1L, false);
            } else {
                ql3.f.INSTANCE.idkeyStat(99L, 103L, 1L, false);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "doProcessCmd: saveResult:" + zEncode + " continueSync:" + z16 + " costTime:" + (kc.a() - jC) + " queueSize:" + size + " netSceneMap:" + this.f216358c.size() + " syncData:" + syncData.toJSON(), null);
        ((rd5.t0) rd5.t0.f344539d).h(new i2(this), f216355f);
        if (z16) {
            a(syncData, g.f216318g);
        }
    }

    public final void c(d66 syncData) {
        kotlin.jvm.internal.o.g(syncData, "syncData");
        qk4 qk4Var = syncData.f397192d;
        if (qk4Var != null) {
            rg0.j1.u().d().w(8196, Long.valueOf(qk4Var.f408360f));
            boolean z16 = (qk4Var.f408360f & syncData.f397195g) != 0;
            if (!z16) {
                co4.u uVar = com.tencent.mm.plugin.zero.b1.f178411b != null ? (co4.u) com.tencent.mm.plugin.zero.b1.f178411b.get() : null;
                x xVar = new x(syncData);
                if (uVar != null) {
                    boolean z17 = xVar instanceof a1;
                    com.tencent.mm.plugin.messenger.foundation.i2 i2Var = com.tencent.mm.plugin.messenger.foundation.m2.f139902b;
                    if (!z17 && (xVar instanceof String) && xVar.equals("NetSceneInit")) {
                        i2Var.B(xVar);
                    } else {
                        i2Var.B(xVar);
                    }
                }
            }
            if (!z16 && (qk4Var.f408360f & 256) != 0) {
                SnsSyncEvent snsSyncEvent = new SnsSyncEvent();
                snsSyncEvent.f52182g.f214506a = 3;
                snsSyncEvent.e();
            }
            if (!z16 && (qk4Var.f408360f & 2097152) != 0) {
                new OpenIMSyncEvent().e();
            }
            if (!z16 && (qk4Var.f408360f & 128) != 0) {
                new StorySyncEvent().e();
            }
            if (!z16 && (qk4Var.f408360f & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0) {
                new FinderSyncEvent().e();
            }
            if (z16 || (qk4Var.f408360f & 32) == 0) {
                return;
            }
            new BypNewSyncEvent().e();
        }
    }

    public final void d(boolean z16, qk4 qk4Var, Object obj) {
        d2 d2Var = e2.f216291a;
        byte[] bArrA = d2Var.a();
        byte[] bArrD = yy0.j1.d(qk4Var.f408361g);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "mergeSyncBuf processResp %s synckey req:%s  shouldMerge:%s", obj, ci.d(bArrA), Boolean.valueOf(z16));
        nh5 nh5Var = qk4Var.f408361g;
        if (nh5Var != null) {
            if ((nh5Var != null ? nh5Var.f405658d : 0) > 0) {
                if (z16) {
                    byte[] bArrC = ci.c(bArrA, bArrD);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "processResp synckey merge:%s", ci.d(bArrC));
                    if (bArrC != null) {
                        if (!(bArrC.length == 0)) {
                            bArrD = bArrC;
                        }
                    }
                    qk4Var.f408361g = yy0.j1.a(bArrD);
                }
                byte[] bArrD2 = yy0.j1.d(qk4Var.f408361g);
                if (Arrays.equals(bArrA, bArrD2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncServiceHandler", "processResp %s  Sync Key Not change, not save", obj);
                    return;
                } else {
                    d2Var.d(bArrD2, true);
                    return;
                }
            }
        }
        ql3.f.INSTANCE.idkeyStat(99L, 47L, 1L, false);
    }
}

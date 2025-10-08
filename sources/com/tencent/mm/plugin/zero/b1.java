package com.tencent.mm.plugin.zero;

import com.tencent.mm.plugin.messenger.foundation.h2;
import com.tencent.mm.plugin.messenger.foundation.i2;
import com.tencent.mm.plugin.messenger.foundation.m2;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import r53.i3;
import r53.j4;
import r53.l4;
import wq4.b20;
import wq4.ml4;

/* loaded from: classes7.dex */
public class b1 {

    /* renamed from: b */
    public static volatile ma5.d f178411b;

    /* renamed from: a */
    public final co4.u f178412a;

    public b1() {
        if (f178411b != null) {
            this.f178412a = (co4.u) f178411b.get();
        } else {
            this.f178412a = null;
        }
    }

    public void a(Object obj) {
        co4.u uVar = this.f178412a;
        if (uVar != null) {
            m2 m2Var = (m2) uVar;
            m2Var.getClass();
            boolean z16 = obj instanceof dv0.a1;
            i2 i2Var = m2.f139902b;
            if (z16) {
                m2Var.f139903a.b();
                ((u1) ((i3) rg0.j1.s(i3.class))).Ka().ob(((dv0.a1) obj).f216240d);
                i2Var.z(obj);
            } else if ((obj instanceof String) && obj.equals("NetSceneInit")) {
                m2Var.f139903a.b();
                ((u1) ((i3) rg0.j1.s(i3.class))).Ka().ob((String) obj);
                i2Var.z(obj);
            } else if (obj instanceof dv0.w) {
                m2Var.f139903a.b();
                ((u1) ((i3) rg0.j1.s(i3.class))).Ka().ob(obj.toString());
                i2Var.z(obj);
            }
        }
    }

    public void b(Object obj) {
        co4.u uVar = this.f178412a;
        if (uVar != null) {
            m2 m2Var = (m2) uVar;
            m2Var.getClass();
            ma5.d dVar = l4.f342408b;
            if (dVar != null) {
                m2Var.f139903a = (j4) dVar.get();
            }
            if (m2Var.f139903a == null) {
                m2Var.f139903a = new h2();
            }
            boolean z16 = obj instanceof dv0.a1;
            i2 i2Var = m2.f139902b;
            if (z16) {
                ((u1) ((i3) rg0.j1.s(i3.class))).Ka().Sa(((dv0.a1) obj).f216240d);
                i2Var.A(obj);
            } else {
                if (obj instanceof String) {
                    if (obj.equals("NetSceneInit")) {
                        ((u1) ((i3) rg0.j1.s(i3.class))).Ka().Sa((String) obj);
                        i2Var.A(obj);
                        return;
                    }
                    return;
                }
                if (obj instanceof dv0.w) {
                    ((u1) ((i3) rg0.j1.s(i3.class))).Ka().Sa(obj.toString());
                    i2Var.A(obj);
                }
            }
        }
    }

    public void c(Object obj) {
        co4.u uVar = this.f178412a;
        if (uVar != null) {
            ((m2) uVar).getClass();
            if (obj instanceof dv0.a1) {
                ((u1) ((i3) rg0.j1.s(i3.class))).Ka().ob(((dv0.a1) obj).f216240d);
            }
        }
    }

    public boolean d(Object obj, int i16, int i17, b20 b20Var, boolean z16, ml4 ml4Var, int i18) {
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncDoCmdDelegate", "account storage disabled, discard all commands", null);
            return false;
        }
        boolean z17 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrD = yy0.j1.d(b20Var.f395257e);
        Object[] objArr = new Object[5];
        objArr[0] = Long.valueOf(jCurrentTimeMillis);
        objArr[1] = Integer.valueOf(b20Var.f395256d);
        objArr[2] = Integer.valueOf(bArrD == null ? -1 : bArrD.length);
        objArr[3] = Long.valueOf(Thread.currentThread().getId());
        objArr[4] = Integer.valueOf(i18);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncDoCmdDelegate", "doCmd %d cmdid:%d buf:%d thr:[%d] callSource:%s", objArr);
        if (x8.M0(bArrD)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncDoCmdDelegate", "docmd: no protobuf found.", null);
            return false;
        }
        try {
            co4.u uVar = this.f178412a;
            if (uVar != null) {
                ((m2) uVar).a(obj, i16, i17, b20Var, bArrD, z16, ml4Var);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncDoCmdDelegate", "doCmd FIN %d cmdid:%d Time:%d", Long.valueOf(jCurrentTimeMillis), Integer.valueOf(b20Var.f395256d), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return true;
        } catch (Error | Exception e16) {
            dv0.l.f216365a.b(b20Var, e16, i18);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SyncDoCmdDelegate", e16, "", new Object[0]);
            return false;
        }
    }
}

package com.tencent.mm.plugin.messenger.foundation;

import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.autogen.mmdata.rpt.CmdProcFailedStruct;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.LinkedList;
import java.util.Map;
import nt0.g9;
import r53.g4;
import r53.i3;
import r53.j4;
import wq4.b20;
import wq4.b4;
import wq4.m80;
import wq4.ml4;
import wq4.u80;

/* loaded from: classes7.dex */
public class n1 implements g4 {
    static {
        new LinkedList();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.modelbase.q0 b(com.tencent.mm.modelbase.p0 r35, wq4.ml4 r36, r53.j4 r37) {
        /*
            Method dump skipped, instructions count: 1125
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.messenger.foundation.n1.b(com.tencent.mm.modelbase.p0, wq4.ml4, r53.j4):com.tencent.mm.modelbase.q0");
    }

    @Override // r53.g4
    public void a(Object obj, b20 b20Var, int i16, byte[] bArr, boolean z16, ml4 source, j4 j4Var) {
        Object obj2;
        int i17 = b20Var.f395256d;
        Object obj3 = null;
        if (i17 == 5) {
            if (v55.c1.f378898a.i(v55.y.RepairerConfig_Global_NOTALLOWNEWSYNC_Int, 0) == 0) {
                nl.w.e("MessageSync");
                b4 add = (b4) new b4().parseFrom(bArr);
                nl.h hVar = nl.h.f312545a;
                kotlin.jvm.internal.o.g(add, "add");
                kotlin.jvm.internal.o.g(source, "source");
                if (((Boolean) ((oh5.n) nl.j.f312555a).getValue()).booleanValue()) {
                    oh5.g gVar = nl.h.f312546b;
                    synchronized (((Map) gVar.getValue())) {
                        Map map = (Map) gVar.getValue();
                        Long lValueOf = Long.valueOf(add.f395294r);
                        obj2 = map.get(lValueOf);
                        if (obj2 == null) {
                            obj2 = new byte[0];
                            map.put(lValueOf, obj2);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.proc.MsgTracker", "lockAddMsg: add=" + hVar.c(add) + ':' + add.hashCode() + ", id=" + add.f395283d + ':' + add.f395294r + "; lock=" + obj2.hashCode(), null);
                    }
                    obj3 = obj2;
                }
                if (obj3 == null) {
                    c(add, obj, i16, source, j4Var);
                    return;
                }
                synchronized (obj3) {
                    c(add, obj, i16, source, j4Var);
                    hVar.a(add);
                }
                return;
            }
            return;
        }
        if (i17 != 8) {
            if (i17 != 9) {
                return;
            }
            u80 u80Var = (u80) new u80().parseFrom(bArr);
            int i18 = u80Var.f411397e;
            LinkedList linkedList = u80Var.f411398f;
            for (int i19 = 0; i19 < linkedList.size(); i19++) {
                g9.g(yy0.j1.g(u80Var.f411396d), ((Integer) linkedList.get(i19)).intValue());
            }
            return;
        }
        m80 m80Var = (m80) new m80().parseFrom(bArr);
        long j16 = m80Var.f404753f;
        String strG = yy0.j1.g(m80Var.f404751d);
        int i26 = m80Var.f404752e;
        Map map2 = g9.f314231b;
        k8 k8VarKa = ((u1) ((i3) rg0.j1.s(i3.class))).Ka();
        long j17 = i26;
        i8 i8VarH2 = k8VarKa.H2(strG, j17);
        nh5.a.g(null, strG.equals(i8VarH2.V0()));
        Cursor cursorL = k8VarKa.f183579r.l(k8VarKa.ya(strG), null, "createTime<=? AND" + k8VarKa.Ba(strG), new String[]{"" + i8VarH2.getCreateTime()}, null, null, null);
        if (cursorL.moveToFirst()) {
            while (!cursorL.isAfterLast()) {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorL);
                g9.e(i8Var, true);
                cursorL.moveToNext();
            }
        }
        cursorL.close();
        k8 k8VarKa2 = ((u1) ((i3) rg0.j1.s(i3.class))).Ka();
        k8VarKa2.getClass();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "deleteByTalkerFrom :%s  :%d stack:%s", strG, Integer.valueOf(i26), c4.b(true));
        i8 i8VarH22 = k8VarKa2.H2(strG, j17);
        nh5.a.g(null, strG.equals(i8VarH22.V0()));
        k8VarKa2.t0(k8VarKa2.ya(strG), "createTime<=? AND" + k8VarKa2.Ba(strG), new String[]{"" + i8VarH22.getCreateTime()});
        int iDelete = k8VarKa2.f183579r.delete(k8VarKa2.ya(strG), "createTime<=? AND" + k8VarKa2.Ba(strG), new String[]{"" + i8VarH22.getCreateTime()});
        if (iDelete != 0) {
            k8VarKa2.doNotify();
            k8VarKa2.e0(new s53.d0(strG, "delete", null, 0, iDelete));
        }
    }

    public final void c(b4 b4Var, Object obj, int i16, ml4 ml4Var, j4 j4Var) {
        i8 i8Var;
        if (b4Var == null) {
            return;
        }
        com.tencent.mm.modelbase.p0 p0Var = new com.tencent.mm.modelbase.p0(b4Var, false, false, false);
        com.tencent.mm.modelbase.q0 q0VarB = b(p0Var, ml4Var, j4Var);
        if (q0VarB != null && (i8Var = q0VarB.f66650a) != null && i8Var.getMsgId() < 0) {
            CmdProcFailedStruct cmdProcFailedStruct = new CmdProcFailedStruct();
            cmdProcFailedStruct.f52972e = i8Var.P0();
            cmdProcFailedStruct.f52971d = i8Var.getType();
            cmdProcFailedStruct.f52974g = 1000 - i8Var.getMsgId();
            cmdProcFailedStruct.f52973f = cmdProcFailedStruct.b(AppMeasurement.CRASH_ORIGIN, "processAddMsg insert db error", true);
            cmdProcFailedStruct.k();
        }
        if (p0Var.f66636b) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new m1(this, obj, i16, b4Var));
    }
}

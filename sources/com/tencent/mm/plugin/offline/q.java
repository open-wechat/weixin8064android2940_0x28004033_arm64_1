package com.tencent.mm.plugin.offline;

import android.database.Cursor;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import ht4.i0;
import java.util.HashSet;
import rg0.j1;

/* loaded from: classes10.dex */
public class q {

    /* renamed from: c */
    public static final int f143677c;

    /* renamed from: d */
    public static int f143678d = 5000;

    /* renamed from: a */
    public final u0 f143679a;

    /* renamed from: b */
    public e4 f143680b;

    static {
        int iIntValue;
        j1.i();
        Object objM = j1.u().d().m(y2.BUSINESS_OFFLINE_GETMSG_INTERVAL_INT, null);
        if (objM != null) {
            int iIntValue2 = ((Integer) objM).intValue();
            f143678d = iIntValue2;
            if (iIntValue2 == 0) {
                f143678d = 5000;
            }
        }
        j1.i();
        Object objM2 = j1.u().d().m(y2.BUSINESS_OFFLINE_GETMSG_MAX_POS_TIME_INT, 0);
        if (objM2 == null || (iIntValue = ((Integer) objM2).intValue()) == 0) {
            return;
        }
        f143677c = iIntValue;
    }

    public q() {
        o oVar = new o(this);
        this.f143679a = oVar;
        this.f143680b = new e4(new p(this), false);
        j1.i();
        j1.n().f345592b.a(385, oVar);
    }

    public static void a(String str, int i16) {
        if (x8.K0(str)) {
            return;
        }
        nd3.q qVarO0 = c0.da().ga().O0(str);
        if (qVarO0 != null) {
            b(qVarO0, i16);
            return;
        }
        nd3.q qVar = new nd3.q();
        qVar.field_reqkey = str;
        qVar.field_status = i16;
        c0.da().ga().d1(qVar);
    }

    public static boolean b(nd3.q qVar, int i16) {
        if (i16 == 4) {
            i16 = 20000;
        }
        boolean zC = c(qVar.field_status, i16);
        m2.j("MicroMsg.OfflineGetMsgLogic", "in changeStatus: isallow=%b; old status = %d; new status = %d", Boolean.valueOf(zC), Integer.valueOf(qVar.field_status), Integer.valueOf(i16));
        if (zC) {
            qVar.field_status = i16;
            c0.da().ga().d1(qVar);
        }
        return zC;
    }

    public static boolean c(int i16, int i17) {
        m2.j("MicroMsg.OfflineGetMsgLogic", "checkStatus from=" + i16 + ";to=" + i17, null);
        if (i16 == i17) {
            return false;
        }
        if (i16 == 0) {
            return true;
        }
        if (i16 == 24) {
            return i17 != 24;
        }
        if (i16 == 6) {
            return i17 == 20000;
        }
        if (i16 == 5) {
            return i17 == 20000;
        }
        if (i16 == 4) {
            return i17 == 20000;
        }
        if (i16 == 20) {
            return i17 == 20000;
        }
        if (i16 == 8 || i16 == 23) {
            return i17 == 6 || i17 == 20000;
        }
        if (i16 == 10001) {
            return i17 == 6 || i17 == 20000;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0280  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d(java.lang.String r34, java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.offline.q.d(java.lang.String, java.lang.String):boolean");
    }

    public static void e() {
        long j16;
        m2.j("MicroMsg.OfflineGetMsgLogic", "endAllOldOrder", null);
        od3.a aVarGa = c0.da().ga();
        m2.j("MicroMsg.OfflineOrderStatusStorage", "end all orders to final status. orders count: %d, latest 3 orders: %s", Integer.valueOf(aVarGa.R0()), aVarGa.G0(3));
        String str = String.format("SELECT %s FROM %s ORDER BY %s DESC LIMIT 1;", "rowid", "OfflineOrderStatus", "rowid");
        i0 i0Var = aVarGa.f318768d;
        Cursor cursorA = i0Var.a(str, null, 2);
        if (cursorA == null) {
            m2.e("MicroMsg.OfflineOrderStatusStorage", "removeOlderOrders: error. cursor is null \n", null);
            j16 = 0;
        } else {
            cursorA.moveToFirst();
            j16 = (cursorA.isAfterLast() || cursorA.getColumnCount() <= 0) ? 0L : cursorA.getLong(0);
            cursorA.close();
        }
        long j17 = j16 - 10;
        if (j17 > 0) {
            String str2 = String.format("DELETE FROM %s WHERE %s < %d;", "OfflineOrderStatus", "rowid", Long.valueOf(j17));
            m2.j("MicroMsg.OfflineOrderStatusStorage", "removeOlderOrders. latestRowId is %d. sql: %s", Long.valueOf(j16), str2);
            i0Var.i("OfflineOrderStatus", str2);
        } else {
            m2.j("MicroMsg.OfflineOrderStatusStorage", "removeOlderOrders. latestRowId is %d. do nothing", Long.valueOf(j16));
        }
        i0Var.i("OfflineOrderStatus", "UPDATE OfflineOrderStatus SET status=20000 where status!=20000");
    }

    public static boolean f(nd3.q qVar) {
        if (qVar != null) {
            m2.j("MicroMsg.OfflineGetMsgLogic", "isOrderClosed lastest status req_key=" + qVar.field_reqkey, null);
        }
        HashSet hashSet = new HashSet();
        hashSet.add(20000);
        hashSet.add(6);
        hashSet.add(5);
        hashSet.add(4);
        hashSet.add(-1);
        if (qVar != null && !hashSet.contains(Integer.valueOf(qVar.field_status))) {
            m2.j("MicroMsg.OfflineGetMsgLogic", "isOrderClosed false", null);
            m2.j("MicroMsg.OfflineGetMsgLogic", "status=" + qVar.field_status + ";req_key=" + qVar.field_reqkey, null);
            return false;
        }
        StringBuilder sb6 = new StringBuilder("isOrderClosed true;status==null?");
        sb6.append(qVar == null);
        m2.j("MicroMsg.OfflineGetMsgLogic", sb6.toString(), null);
        if (qVar != null) {
            m2.j("MicroMsg.OfflineGetMsgLogic", "isOrderClosed status.field_status=" + qVar.field_status, null);
        }
        return true;
    }

    public void g() {
        m2.j("MicroMsg.OfflineGetMsgLogic", "OFFLINEGETMSGLOGIN STOP; IS stopped=" + this.f143680b.e(), null);
        if (this.f143680b.e()) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(135L, 62L, 1L, true);
        this.f143680b.d();
    }
}

package com.tencent.mm.plugin.remittance.model;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import nt0.g9;
import r53.i3;

/* loaded from: classes10.dex */
public class t1 {

    /* renamed from: b */
    public final HashMap f147715b = new HashMap();

    /* renamed from: a */
    public final Object f147714a = new Object();

    public void a(String str) {
        List listB = b();
        ArrayList arrayList = (ArrayList) listB;
        arrayList.add(str);
        if (arrayList.size() > 50) {
            listB = arrayList.subList(arrayList.size() - 50, arrayList.size());
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = listB.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            sb6.append((String) it.next());
            if (i16 != listB.size() - 1) {
                sb6.append(",");
            }
            i16++;
        }
        rg0.j1.u().d().x(y2.USERINFO_WALLET_REMITTANCE_PAYMSGID_STRING_SYNC, sb6.toString());
    }

    public final List b() {
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_WALLET_REMITTANCE_PAYMSGID_STRING_SYNC, "");
        ArrayList arrayList = new ArrayList();
        if (!x8.K0(str)) {
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length > 0) {
                arrayList.addAll(Arrays.asList(strArrSplit));
            }
        }
        return arrayList;
    }

    public boolean c(String str, String str2, String str3, String str4) {
        boolean z16;
        rn0.q qVarU;
        boolean zO0;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.RemittanceLocalMsgMgr", "msgxml or toUserName or antiRepeatid is null", null);
            return false;
        }
        synchronized (this) {
            if (x8.K0(str) ? false : ((ArrayList) b()).contains(str)) {
                m2.j("MicroMsg.RemittanceLocalMsgMgr", "it is a duplicate msg", null);
                z16 = false;
            } else {
                a(str);
                z16 = true;
            }
        }
        if (!z16) {
            return false;
        }
        i8 i8Var = new i8();
        i8Var.g1(str2);
        i8Var.C1(2);
        i8Var.G1(str3);
        i8Var.h1(g9.o(str3));
        i8Var.p1(1);
        i8Var.setType(419430449);
        long jKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Ka(i8Var);
        if (jKa < 0) {
            m2.e("MicroMsg.RemittanceLocalMsgMgr", eo.k.c() + "insert msg failed :" + jKa, null);
            ArrayList arrayList = (ArrayList) b();
            arrayList.remove(str);
            StringBuilder sb6 = new StringBuilder();
            Iterator it = arrayList.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                sb6.append((String) it.next());
                if (i16 != arrayList.size() - 1) {
                    sb6.append(",");
                }
                i16++;
            }
            rg0.j1.u().d().x(y2.USERINFO_WALLET_REMITTANCE_PAYMSGID_STRING_SYNC, sb6.toString());
            return false;
        }
        i8Var.setMsgId(jKa);
        if (i8Var.n2()) {
            j50.v vVar = (j50.v) bv4.n0.c(j50.v.class);
            int iA = rn0.u.a(i8Var);
            ((i50.a) vVar).getClass();
            com.tencent.mm.modelstat.h.f67379f.e(i8Var, iA);
        } else {
            ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).getClass();
            com.tencent.mm.modelstat.h.f67379f.f(i8Var);
        }
        rn0.t tVar = new rn0.t();
        tVar.field_xml = i8Var.j();
        if (str2 != null) {
            qVarU = rn0.q.u(i8Var.X1());
            if (qVarU != null) {
                tVar.field_title = qVarU.f347423f;
                tVar.field_description = qVarU.f347427g;
            }
        } else {
            qVarU = null;
        }
        tVar.field_type = 2000;
        tVar.field_msgId = jKa;
        tVar.field_msgTalker = i8Var.V0();
        tVar.field_msgSvrId = i8Var.P0();
        rn0.t tVarX0 = ((com.tencent.mm.pluginsdk.model.app.g0) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).da()).x0(str3, jKa);
        if (tVarX0 == null || tVarX0.field_msgId != jKa) {
            zO0 = ((com.tencent.mm.pluginsdk.model.app.g0) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).da()).O0(tVar);
            if (!zO0) {
                m2.e("MicroMsg.RemittanceLocalMsgMgr", "PinOpenApi.getAppMessageStorage().insert msg failed id:" + jKa, null);
            }
        } else {
            zO0 = ((com.tencent.mm.pluginsdk.model.app.g0) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).da()).S0(tVar, new String[0]);
        }
        if (qVarU != null) {
            yk3.c cVar = new yk3.c();
            cVar.field_locaMsgId = i8Var.getMsgId();
            cVar.field_transferId = qVarU.K0;
            cVar.field_receiveStatus = -1;
            cVar.field_isSend = true;
            cVar.field_talker = str3;
            cVar.field_receiverName = str4;
            rk3.p.da().ma().replace(cVar);
        }
        return zO0;
    }

    public boolean d(String str, String str2, String str3) {
        String str4 = (String) this.f147715b.get(str);
        if (!x8.K0(str4)) {
            return c(str, str4, str2, str3);
        }
        m2.s("MicroMsg.RemittanceLocalMsgMgr", "empty transid: %s", str);
        return false;
    }

    public boolean e(String str, String str2, long j16) {
        i8 i8Var = new i8();
        i8Var.p1(0);
        i8Var.C1(6);
        i8Var.G1(str);
        i8Var.g1(str2);
        if (j16 > 0) {
            i8Var.h1(j16);
        } else {
            i8Var.h1(g9.o(str));
        }
        i8Var.setType(10000);
        long jKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Ka(i8Var);
        m2.j("MicroMsg.RemittanceLocalMsgMgr", "sendLocalSysMsg msgId:" + jKa, null);
        return jKa >= 0;
    }
}

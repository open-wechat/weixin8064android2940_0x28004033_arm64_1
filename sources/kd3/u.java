package kd3;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.w8;
import java.util.ArrayList;
import java.util.Iterator;
import r53.i3;
import rg0.j1;
import s53.a0;
import s53.d0;
import s53.e0;

/* loaded from: classes7.dex */
public class u implements a0 {
    @Override // s53.a0
    public void T0(e0 e0Var, d0 d0Var) {
        ArrayList arrayList;
        i8 i8VarP1;
        w8 w8Var;
        String strG0;
        if (vs4.c.f385908d) {
            return;
        }
        un0.e eVarAa = ((jd3.e) n0.c(jd3.e.class)).aa();
        if (eVarAa == null) {
            m2.e("MicroMsg.NotifyMsgChangeListener", "get message notify storage return null", null);
            return;
        }
        if (e0Var == null || (arrayList = d0Var.f351946c) == null || arrayList.isEmpty()) {
            if ("delete".equals(d0Var.f351945b)) {
                String str = d0Var.f351944a;
                if ("notifymessage".equals(str) && ((u1) ((i3) j1.s(i3.class))).Ka().V8(str) == 0) {
                    m2.j("MicroMsg.NotifyMsgChangeListener", "clear service notify record", null);
                    ((w8) eVarAa).execSQL("NotifyMessageRecord", "DELETE FROM NotifyMessageRecord");
                    return;
                }
                return;
            }
            return;
        }
        Iterator it = d0Var.f351946c.iterator();
        while (it.hasNext()) {
            i8 i8Var = (i8) it.next();
            if (i8Var != null && "notifymessage".equals(d0Var.f351944a) && (i8VarP1 = i8.P1(i8Var)) != null) {
                w8Var = (w8) eVarAa;
                String strS0 = w8Var.S0(i8Var);
                strG0 = w8Var.G0(i8Var);
                if (x8.K0(strS0)) {
                    m2.j("MicroMsg.NotifyMsgChangeListener", "username is null or nil", null);
                } else {
                    i8VarP1.G1(strS0);
                }
                String str2 = d0Var.f351945b;
                str2.getClass();
                switch (str2) {
                    case "delete":
                        w8Var.x0(i8VarP1);
                        break;
                    case "insert":
                        w8Var.d1(i8VarP1, strG0);
                        break;
                    case "update":
                        w8Var.r1(i8VarP1, strG0);
                        break;
                }
            }
        }
    }
}

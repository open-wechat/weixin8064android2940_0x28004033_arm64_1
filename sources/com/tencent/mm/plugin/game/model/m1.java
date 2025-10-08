package com.tencent.mm.plugin.game.model;

import android.database.Cursor;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class m1 implements Runnable {
    public m1(i1 i1Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        vv2.z3 z3Var;
        if (com.tencent.mm.plugin.game.commlib.i.e() != null) {
            z3Var = com.tencent.mm.plugin.game.commlib.i.f130976a.MessageDBStrategy;
        } else {
            com.tencent.mm.plugin.game.commlib.i.s();
            z3Var = null;
        }
        if (z3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageService", "getGameMessageDBStrategy fail,gameMessageDBStrategy is null", null);
            return;
        }
        int iD1 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().d1(65536);
        wv2.a.c(1000, iD1, 0, "", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageService", "gamelog.clean, start clean, record count:%d", Integer.valueOf(iD1));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = z3Var.f386945f.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            vv2.y yVar = (vv2.y) it.next();
            if (yVar.f386893d == 0 && yVar.f386895f == 0) {
                yVar.f386895f = 14;
            }
            if (yVar.f386895f != 0) {
                ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().x0(yVar.f386893d, System.currentTimeMillis() - (yVar.f386895f * 86400000));
                if (yVar.f386893d == 0) {
                    z16 = true;
                }
            }
            if (yVar.f386894e != 0) {
                o1 o1VarGa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga();
                int i16 = yVar.f386893d;
                int i17 = yVar.f386894e;
                o1VarGa.getClass();
                Cursor cursorRawQuery = o1VarGa.rawQuery("select count(*) from GameRawMessage where showType = " + i16, new String[0]);
                if (cursorRawQuery != null) {
                    if (cursorRawQuery.moveToFirst() && cursorRawQuery.getInt(0) > i17) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageStorage", "delMessageByMsgTypeAndQuantity  ret:%s", Boolean.valueOf(o1VarGa.execSQL("GameRawMessage", "delete from GameRawMessage where msgId < (" + ("select msgId from GameRawMessage where showType = " + i16 + " order by msgId desc limit 1 offset " + i17) + ") and showType = " + i16)));
                    }
                    cursorRawQuery.close();
                }
            }
        }
        if (!z16) {
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().x0(0, System.currentTimeMillis() - 1209600000);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageService", "delExpiredMessage costTime:" + jCurrentTimeMillis2, null);
        wv2.a.c(1001, jCurrentTimeMillis2, 0, "", 0);
    }
}

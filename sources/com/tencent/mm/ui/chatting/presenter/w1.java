package com.tencent.mm.ui.chatting.presenter;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.o3;
import java.util.Date;
import java.util.LinkedList;
import nt0.n8;
import nt0.w6;
import nt0.x7;
import r53.i3;

/* loaded from: classes7.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f190037d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c2 f190038e;

    public w1(c2 c2Var, boolean z16) {
        this.f190038e = c2Var;
        this.f190037d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        rn0.q qVarU;
        LinkedList linkedList = new LinkedList();
        s53.e0 e0VarV = n8.b().v();
        c2 c2Var = this.f190038e;
        boolean z16 = false;
        Cursor cursorG1 = ((k8) e0VarV).g1(c2Var.f189996e, 0, c2Var.f189877p);
        if (cursorG1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MusicHistoryListPresenter", "[loadData] cursor is null!", null);
            return;
        }
        com.tencent.mm.storage.e2 e2VarG0 = com.tencent.mm.storage.d3.E4(c2Var.f189996e) ? ((com.tencent.mm.storage.f2) n8.b().m()).G0(c2Var.f189996e) : null;
        long j16 = 0;
        while (cursorG1.moveToNext()) {
            try {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorG1);
                String strJ = i8Var.j();
                if (strJ != null && (qVarU = rn0.q.u(strJ)) != null) {
                    int i16 = qVarU.f347435i;
                    if ((3 == i16 || i16 == 76 || i16 == 92) ? true : z16) {
                        long jA = com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(i8Var.getCreateTime()));
                        if (j16 != jA) {
                            linkedList.add(new com.tencent.mm.ui.chatting.adapter.g0(i8Var.getCreateTime()));
                        }
                        String strJ2 = c2Var.j(i8Var, com.tencent.mm.storage.d3.E4(c2Var.f189996e), z16);
                        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(strJ2, true);
                        String strI0 = e2VarG0 != null ? e2VarG0.I0(strJ2) : "";
                        com.tencent.mm.plugin.fav.ui.o1.d(qVarU.f347455n);
                        String strV = vz1.o1.v(c2Var.f189995d, qVarU.f347487v);
                        com.tencent.mm.storage.d3 d3VarN2 = ((o3) n8.b().r()).n(qVarU.f347487v, true);
                        if (d3VarN2 == null || !d3VarN2.h1().equals(qVarU.f347487v)) {
                            ((w6) x7.a()).a(qVarU.f347487v, "", null);
                        } else {
                            strV = d3VarN2.l2();
                        }
                        a2 a2Var = new a2(this.f190038e, i8Var.getCreateTime(), qVarU.f347435i, qVarU.f347423f, i8Var.getMsgId(), d3VarN.h1(), d3VarN.k2(), d3VarN.F0(), strI0);
                        if (x8.K0(strV)) {
                            strV = qVarU.f347427g;
                        }
                        a2Var.f189859k = strV;
                        a2Var.f189858j = qVarU.f347415d;
                        a2Var.f189860l = i8Var.I0();
                        linkedList.add(a2Var);
                        j16 = jA;
                    }
                }
                z16 = false;
            } catch (Throwable th6) {
                cursorG1.close();
                throw th6;
            }
        }
        cursorG1.close();
        c2Var.f190000i.addAll(linkedList);
        c2Var.f190001m = c2Var.f190000i;
        linkedList.clear();
        x3.h(new v1(this));
    }
}

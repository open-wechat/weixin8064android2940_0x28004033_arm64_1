package com.tencent.mm.ui.chatting.presenter;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import nt0.n8;
import r53.i3;

/* loaded from: classes7.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f190034d;

    /* renamed from: e */
    public final /* synthetic */ c0 f190035e;

    public w(c0 c0Var, boolean z16) {
        this.f190035e = c0Var;
        this.f190034d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        rn0.q qVarU;
        LinkedList linkedList = new LinkedList();
        s53.e0 e0VarV = n8.b().v();
        c0 c0Var = this.f190035e;
        boolean z16 = false;
        Cursor cursorG1 = ((k8) e0VarV).g1(c0Var.f189996e, 0, c0Var.f189874p);
        if (cursorG1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileHistoryListPresenter", "[loadData] cursor is null!", null);
            return;
        }
        com.tencent.mm.storage.e2 e2VarG0 = com.tencent.mm.storage.d3.E4(c0Var.f189996e) ? ((com.tencent.mm.storage.f2) n8.b().m()).G0(c0Var.f189996e) : null;
        long j16 = 0;
        while (cursorG1.moveToNext()) {
            try {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorG1);
                String strJ = i8Var.j();
                if (strJ != null && (qVarU = rn0.q.u(strJ)) != null) {
                    if (6 == qVarU.f347435i ? true : z16) {
                        long jA = com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(i8Var.getCreateTime()));
                        if (j16 != jA) {
                            linkedList.add(new com.tencent.mm.ui.chatting.adapter.g0(i8Var.getCreateTime()));
                        }
                        String strJ2 = c0Var.j(i8Var, com.tencent.mm.storage.d3.E4(c0Var.f189996e), z16);
                        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(strJ2, true);
                        String strI0 = e2VarG0 != null ? e2VarG0.I0(strJ2) : "";
                        int iD = com.tencent.mm.plugin.fav.ui.o1.d(qVarU.f347455n);
                        a0 a0Var = new a0(this.f190035e, i8Var.getCreateTime(), qVarU.f347435i, qVarU.f347423f, i8Var.getMsgId(), d3VarN.h1(), d3VarN.k2(), d3VarN.F0(), strI0);
                        a0Var.f189855j = iD;
                        a0Var.f189856k = x8.e0(qVarU.f347447l);
                        linkedList.add(a0Var);
                        if (linkedList.size() % 20 == 0) {
                            if (c0Var.f190000i.size() > 0) {
                                ArrayList arrayList = c0Var.f190000i;
                                if (((com.tencent.mm.ui.chatting.adapter.f0) arrayList.get(arrayList.size() - 1)).a() == 2147483646) {
                                    ArrayList arrayList2 = c0Var.f190000i;
                                    arrayList2.remove(arrayList2.size() - 1);
                                }
                            }
                            c0Var.f190000i.addAll(linkedList);
                            c0Var.f190000i.add(new com.tencent.mm.ui.chatting.adapter.k0());
                            c0Var.f190001m = c0Var.f190000i;
                            linkedList.clear();
                            x3.h(new u(this));
                        }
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
        if (c0Var.f190000i.size() > 0) {
            ArrayList arrayList3 = c0Var.f190000i;
            if (((com.tencent.mm.ui.chatting.adapter.f0) arrayList3.get(arrayList3.size() - 1)).a() == 2147483646) {
                ArrayList arrayList4 = c0Var.f190000i;
                arrayList4.remove(arrayList4.size() - 1);
            }
        }
        c0Var.f190000i.addAll(linkedList);
        c0Var.f190001m = c0Var.f190000i;
        linkedList.clear();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileHistoryListPresenter", "[loadData] data:%s", Integer.valueOf(c0Var.f190000i.size()));
        x3.h(new v(this));
    }
}

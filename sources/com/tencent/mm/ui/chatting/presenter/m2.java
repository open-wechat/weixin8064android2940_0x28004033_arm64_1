package com.tencent.mm.ui.chatting.presenter;

import android.database.Cursor;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import nt0.n8;
import r53.i3;
import wq4.ln2;
import wq4.vi2;

/* loaded from: classes7.dex */
public class m2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f189960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t2 f189961e;

    public m2(t2 t2Var, boolean z16) {
        this.f189961e = t2Var;
        this.f189960d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        rn0.q qVarU;
        LinkedList linkedList = new LinkedList();
        s53.e0 e0VarV = n8.b().v();
        t2 t2Var = this.f189961e;
        boolean z16 = false;
        Cursor cursorG1 = ((k8) e0VarV).g1(t2Var.f189996e, 0, t2Var.f190012p);
        if (cursorG1 == null) {
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShopAndProductListPresenter", "[loadData] cursor is null!", null);
            return;
        }
        com.tencent.mm.storage.e2 e2VarG0 = com.tencent.mm.storage.d3.E4(this.f189961e.f189996e) ? ((com.tencent.mm.storage.f2) n8.b().m()).G0(this.f189961e.f189996e) : null;
        long j16 = 0;
        while (cursorG1.moveToNext()) {
            try {
                try {
                    i8 i8Var = new i8();
                    i8Var.convertFrom(cursorG1);
                    String strJ = i8Var.j();
                    if (strJ != null && (qVarU = rn0.q.u(strJ)) != null) {
                        t2 t2Var2 = this.f189961e;
                        int i17 = qVarU.f347435i;
                        t2Var2.getClass();
                        if ((i17 == 111 || i17 == 82) ? true : z16) {
                            long jA = com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(i8Var.getCreateTime()));
                            if (j16 != jA) {
                                linkedList.add(new com.tencent.mm.ui.chatting.adapter.g0(i8Var.getCreateTime()));
                                this.f189961e.getClass();
                            }
                            t2 t2Var3 = this.f189961e;
                            String strJ2 = t2Var3.j(i8Var, com.tencent.mm.storage.d3.E4(t2Var3.f189996e), z16);
                            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(strJ2, true);
                            r2 r2Var = new r2(this.f189961e, i8Var.getCreateTime(), qVarU.f347435i, qVarU.f347423f, i8Var.getMsgId(), d3VarN.h1(), d3VarN.k2(), d3VarN.F0(), e2VarG0 != null ? e2VarG0.I0(strJ2) : "");
                            int i18 = qVarU.f347435i;
                            if (i18 == 82) {
                                vi2 vi2Var = ((pp2.l) qVarU.x(pp2.l.class)).f329499b;
                                r2Var.f189992k = vi2Var.getString(8);
                                r2Var.f186766c = vi2Var.getString(9);
                                r2Var.f189993l = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.nuu, new DecimalFormat("#.##").format(vi2Var.getInteger(11) / 100.0f), vi2Var.getString(13));
                                r2Var.f189991j = q2.PRODUCT;
                            } else if (i18 == 111) {
                                ln2 ln2Var = ((pp2.m) qVarU.x(pp2.m.class)).f329506b;
                                r2Var.f189992k = ln2Var.getString(1);
                                r2Var.f186766c = ln2Var.getString(2);
                                r2Var.f189993l = this.f189961e.f189995d.getString(R.string.me9);
                                r2Var.f189991j = q2.SHOP;
                            }
                            linkedList.add(r2Var);
                            j16 = jA;
                        }
                    }
                    z16 = false;
                } catch (Exception e16) {
                    int i19 = uk.b.f373543a;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ShopAndProductListPresenter", e16, "read data failed", new Object[0]);
                }
            } catch (Throwable th6) {
                cursorG1.close();
                throw th6;
            }
        }
        cursorG1.close();
        if (this.f189961e.f190000i.size() > 0) {
            ArrayList arrayList = this.f189961e.f190000i;
            if (((com.tencent.mm.ui.chatting.adapter.f0) arrayList.get(arrayList.size() - 1)).a() == 2147483646) {
                ArrayList arrayList2 = this.f189961e.f190000i;
                arrayList2.remove(arrayList2.size() - 1);
            }
        }
        this.f189961e.f190000i.addAll(linkedList);
        t2 t2Var4 = this.f189961e;
        t2Var4.f190001m = t2Var4.f190000i;
        linkedList.clear();
        x3.h(new l2(this));
    }
}

package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import r53.i3;
import rg0.j1;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f90157d;

    /* renamed from: e */
    public final /* synthetic */ boolean f90158e;

    /* renamed from: f */
    public final /* synthetic */ l f90159f;

    public j(l lVar, String str, boolean z16) {
        this.f90159f = lVar;
        this.f90157d = str;
        this.f90158e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        rn0.q qVarU;
        LinkedList linkedList = new LinkedList();
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        l lVar = this.f90159f;
        Cursor cursorG1 = k8VarKa.g1(lVar.f90146a, 0, -1);
        if (cursorG1 == null) {
            m2.e("MicroMsg.ChooseMsgFileListUIController", "[loadData] cursor is null!", null);
            return;
        }
        List listE = go1.d.e(this.f90157d);
        long j16 = 0;
        while (cursorG1.moveToNext()) {
            try {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorG1);
                String strJ = i8Var.j();
                if (strJ != null && (qVarU = rn0.q.u(strJ)) != null && qVarU.f347435i == 6) {
                    fo1.k kVar = new fo1.k(lVar.f90163d, i8Var, lVar.f90146a);
                    ArrayList arrayList = (ArrayList) listE;
                    boolean z16 = true;
                    if (arrayList.size() != 0) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z16 = false;
                                break;
                            } else if (kVar.d().endsWith((String) it.next())) {
                                break;
                            }
                        }
                    }
                    if (z16) {
                        long jA = com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(i8Var.getCreateTime()));
                        if (j16 != jA) {
                            linkedList.add(new fo1.i(lVar.f90163d, i8Var.getCreateTime()));
                        }
                        linkedList.add(kVar);
                        j16 = jA;
                    }
                }
            } catch (Throwable th6) {
                cursorG1.close();
                throw th6;
            }
        }
        cursorG1.close();
        ((ArrayList) lVar.f90164e).addAll(linkedList);
        linkedList.clear();
        m2.j("MicroMsg.ChooseMsgFileListUIController", "[loadData] data:%s", Integer.valueOf(((ArrayList) lVar.f90164e).size()));
        x3.h(new i(this));
    }
}

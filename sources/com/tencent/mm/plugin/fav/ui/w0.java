package com.tencent.mm.plugin.fav.ui;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f95829d;

    public w0(x0 x0Var) {
        this.f95829d = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        x0 x0Var = this.f95829d;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = x0Var.f95904f.f95932d.f95958a.f94768f;
        List list = x0Var.f95902d;
        if (cVar.f94915m != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = cVar.f94915m.iterator();
            while (true) {
                boolean z17 = true;
                if (!it.hasNext()) {
                    break;
                }
                vz1.d2 d2Var = (vz1.d2) it.next();
                if (d2Var != null) {
                    Iterator it5 = list.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z17 = false;
                            break;
                        }
                        vz1.d2 d2Var2 = (vz1.d2) it5.next();
                        if (d2Var2 != null && d2Var.field_localId == d2Var2.field_localId) {
                            break;
                        }
                    }
                    if (!z17) {
                        arrayList.add(d2Var);
                    }
                }
            }
            cVar.f94915m = arrayList;
            ArrayList arrayList2 = new ArrayList();
            for (Long l16 : cVar.f94918p) {
                Iterator it6 = list.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        z16 = false;
                        break;
                    }
                    vz1.d2 d2Var3 = (vz1.d2) it6.next();
                    if (d2Var3 != null && l16.equals(Long.valueOf(d2Var3.field_localId))) {
                        z16 = true;
                        break;
                    }
                }
                if (!z16) {
                    arrayList2.add(l16);
                }
            }
            cVar.f94918p = arrayList2;
        }
        x0Var.f95904f.f95932d.f95958a.f94768f.notifyDataSetChanged();
        x0Var.f95904f.f95932d.f95958a.f94775p.c();
        x0Var.f95903e.dismiss();
    }

    public String toString() {
        return super.toString() + "|batchDelFavItems";
    }
}

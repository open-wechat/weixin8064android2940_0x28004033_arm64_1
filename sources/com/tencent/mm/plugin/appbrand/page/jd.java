package com.tencent.mm.plugin.appbrand.page;

import android.util.SparseIntArray;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class jd extends m {

    /* renamed from: f, reason: collision with root package name */
    public final SparseIntArray f81694f;

    public jd(ce ceVar) {
        super(ceVar);
        this.f81694f = new SparseIntArray();
    }

    public boolean e(String str) {
        String strA = ue.a0.a(str);
        Iterator it = iterator();
        ae aeVar = null;
        while (true) {
            if (!((ue.g) it).hasNext()) {
                break;
            }
            n nVar = (n) it;
            ae aeVar2 = (ae) nVar.next();
            boolean z16 = this.f81694f.get(aeVar2.f81368c, 0) == 1;
            if (ym5.l.c(strA, aeVar2.f81367b) && z16) {
                nVar.remove();
                aeVar = aeVar2;
            } else if (!z16) {
                nVar.remove();
            }
        }
        if (aeVar == null) {
            return false;
        }
        this.f81754e.addLast(aeVar);
        return true;
    }

    public boolean g(String str, int i16, long j16) {
        Iterator it = iterator();
        while (true) {
            boolean zHasNext = ((ue.g) it).hasNext();
            SparseIntArray sparseIntArray = this.f81694f;
            if (!zHasNext) {
                ae aeVar = new ae(ue.a0.a(str), i16, j16);
                v(aeVar);
                sparseIntArray.put(aeVar.f81368c, 1);
                return true;
            }
            n nVar = (n) it;
            if (sparseIntArray.get(((ae) nVar.next()).f81368c, 0) != 1) {
                nVar.remove();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.m, com.tencent.mm.plugin.appbrand.page.be
    public int size() {
        SparseIntArray sparseIntArray;
        Iterator it = this.f81754e.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            sparseIntArray = this.f81694f;
            if (!zHasNext) {
                break;
            }
            if (sparseIntArray.get(((ae) it.next()).f81368c, 0) != 1) {
                i16++;
            }
        }
        return sparseIntArray.size() > 0 ? i16 + 1 : i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.m, com.tencent.mm.plugin.appbrand.page.be
    public void v(ae aeVar) {
        if (this.f81754e.isEmpty()) {
            this.f81694f.put(aeVar.f81368c, 1);
        }
        super.v(aeVar);
    }
}

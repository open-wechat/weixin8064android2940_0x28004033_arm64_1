package com.tencent.mm.plugin.appbrand.ui;

import android.util.SparseArray;

/* loaded from: classes3.dex */
public class ba implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f84351d;

    /* renamed from: e */
    public final /* synthetic */ String f84352e;

    /* renamed from: f */
    public final /* synthetic */ fa f84353f;

    public ba(fa faVar, int i16, String str) {
        this.f84353f = faVar;
        this.f84351d = i16;
        this.f84352e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        fa faVar = this.f84353f;
        faVar.getClass();
        SparseArray sparseArray = com.tencent.mm.plugin.appbrand.performance.n.f82271b;
        int i16 = this.f84351d;
        Integer num = (Integer) sparseArray.get(i16);
        if (num == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUIPerformancePanel", "insertPerformanceData no such performance type: %d", Integer.valueOf(i16));
            return;
        }
        String string = faVar.getContext().getString(num.intValue());
        SparseArray sparseArray2 = faVar.f84486g;
        ea eaVar = (ea) sparseArray2.get(i16);
        if (eaVar == null) {
            eaVar = new ea(faVar, faVar.getContext());
            eaVar.f84458d = string;
            eaVar.a();
            int i17 = (i16 / 100) - 1;
            if (i17 >= 4) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUIPerformancePanel", "insertPerformanceLabelView group index is invalid.", null);
                eaVar = null;
            } else {
                if (i17 == 3) {
                    faVar.addView(eaVar);
                } else {
                    faVar.addView(eaVar, faVar.indexOfChild(faVar.f84484e[i17 + 1]));
                }
                sparseArray2.put(i16, eaVar);
            }
        }
        if (eaVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUIPerformancePanel", "insertPerformanceData label view is null.", null);
        } else {
            eaVar.f84459e = this.f84352e;
            eaVar.a();
        }
    }
}

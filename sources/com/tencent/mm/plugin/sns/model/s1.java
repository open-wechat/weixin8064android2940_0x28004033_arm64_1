package com.tencent.mm.plugin.sns.model;

import android.util.SparseArray;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class s1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SparseArray f154898d;

    /* renamed from: e */
    public final /* synthetic */ SparseArray f154899e;

    /* renamed from: f */
    public final /* synthetic */ SparseArray f154900f;

    /* renamed from: g */
    public final /* synthetic */ String f154901g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.storage.w6 f154902h;

    /* renamed from: i */
    public final /* synthetic */ int f154903i;

    /* renamed from: m */
    public final /* synthetic */ i1 f154904m;

    public s1(i1 i1Var, SparseArray sparseArray, SparseArray sparseArray2, SparseArray sparseArray3, String str, com.tencent.mm.storage.w6 w6Var, int i16) {
        this.f154904m = i1Var;
        this.f154898d = sparseArray;
        this.f154899e = sparseArray2;
        this.f154900f = sparseArray3;
        this.f154901g = str;
        this.f154902h = w6Var;
        this.f154903i = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SparseArray sparseArray;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$4");
        SparseArray sparseArray2 = this.f154898d;
        int size = sparseArray2.size();
        int i16 = 0;
        while (true) {
            sparseArray = this.f154900f;
            if (i16 >= size) {
                break;
            }
            int iKeyAt = sparseArray2.keyAt(i16);
            q84 q84Var = (q84) sparseArray2.get(iKeyAt);
            if (!i1.c(this.f154904m, 0, q84Var, true)) {
                pw3.q0 q0Var = new pw3.q0(q84Var);
                q0Var.d(0);
                q0Var.e(q84Var.f408099d);
                this.f154899e.put(iKeyAt, q0Var);
                sparseArray.put(iKeyAt, q84Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "setSnsMultiImg put %s to downloadList", q84Var.f408099d);
            }
            i16++;
        }
        if (sparseArray.size() > 0) {
            l4.Zb().b(this.f154901g, this.f154900f, this.f154899e, this.f154902h, this.f154903i, 2);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$4");
    }
}

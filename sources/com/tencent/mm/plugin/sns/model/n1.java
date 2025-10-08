package com.tencent.mm.plugin.sns.model;

import android.content.res.Resources;
import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f154723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o1 f154724e;

    public n1(o1 o1Var, Bitmap bitmap) {
        this.f154724e = o1Var;
        this.f154723d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$13$1");
        Bitmap bitmap = this.f154723d;
        boolean zF = pw3.x0.f(bitmap);
        o1 o1Var = this.f154724e;
        if (zF) {
            i1.b(o1Var.f154786r, o1Var.f154776e, o1Var.f154777f, false, -1, o1Var.f154778g, bitmap.getWidth(), bitmap.getHeight());
        } else {
            i1.b(o1Var.f154786r, o1Var.f154776e, o1Var.f154777f, false, -1, o1Var.f154778g, -1, -1);
        }
        if (pw3.x0.f(bitmap)) {
            i1.a(o1Var.f154786r).b(o1Var.f154777f, new WeakReference(bitmap));
        } else if (o1Var.f154779h) {
            int i16 = o1Var.f154780i;
            if (i16 == 2) {
                l4.Zb().e(o1Var.f154781m, 10, null, o1Var.f154782n, o1Var.f154783o);
            } else if (i16 == 1) {
                l4.Zb().e(o1Var.f154781m, 11, null, o1Var.f154782n, o1Var.f154783o);
            } else {
                l4.Zb().e(o1Var.f154781m, o1Var.f154784p ? 8 : 2, null, o1Var.f154782n, o1Var.f154783o);
            }
        }
        c2 c2Var = o1Var.f154785q;
        if (c2Var != null) {
            c2Var.a(bitmap);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$13$1");
    }
}

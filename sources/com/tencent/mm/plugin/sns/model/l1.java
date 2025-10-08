package com.tencent.mm.plugin.sns.model;

import android.content.res.Resources;
import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f154618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m1 f154619e;

    public l1(m1 m1Var, Bitmap bitmap) {
        this.f154619e = m1Var;
        this.f154618d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$12$1");
        Bitmap bitmap = this.f154618d;
        boolean zF = pw3.x0.f(bitmap);
        m1 m1Var = this.f154619e;
        if (zF) {
            i1.b(m1Var.f154709q, m1Var.f154700e, m1Var.f154701f, false, -1, m1Var.f154702g, bitmap.getWidth(), bitmap.getHeight());
        } else {
            i1.b(m1Var.f154709q, m1Var.f154700e, m1Var.f154701f, false, -1, m1Var.f154702g, -1, -1);
        }
        if (pw3.x0.f(bitmap)) {
            i1.a(m1Var.f154709q).b(m1Var.f154701f, new WeakReference(bitmap));
        } else if (m1Var.f154703h) {
            l4.Zb().e(m1Var.f154704i, m1Var.f154705m ? 8 : 2, null, m1Var.f154706n, m1Var.f154707o);
        }
        c2 c2Var = m1Var.f154708p;
        if (c2Var != null) {
            c2Var.a(bitmap);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$12$1");
    }
}

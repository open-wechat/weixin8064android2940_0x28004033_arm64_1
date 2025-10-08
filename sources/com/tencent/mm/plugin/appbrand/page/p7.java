package com.tencent.mm.plugin.appbrand.page;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class p7 extends qe1.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h7 f81893a;

    public p7(h7 h7Var) {
        this.f81893a = h7Var;
    }

    @Override // qe1.z
    public void a(Bitmap bitmap, qe1.y yVar) {
        super.a(bitmap, yVar);
        rd1.b bVar = this.f81893a.H;
        o7 o7Var = new o7(this);
        bVar.getClass();
        bVar.post(new rd1.d(bVar, bitmap, o7Var));
    }
}

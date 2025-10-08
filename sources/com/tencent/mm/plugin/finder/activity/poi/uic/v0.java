package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class v0 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ b1 f96300a;

    /* renamed from: b */
    public final /* synthetic */ l22.c f96301b;

    public v0(b1 b1Var, l22.c cVar) {
        this.f96300a = b1Var;
        this.f96301b = cVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        if (((Bitmap) obj) == null) {
            b1 b1Var = this.f96300a;
            b1Var.getClass();
            m2.j(b1Var.f96213d, "handleFail: " + this.f96301b.f295300d, null);
        }
    }
}

package com.tencent.mm.plugin.finder.activity.uic;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class g1 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ String f96385a;

    /* renamed from: b */
    public final /* synthetic */ h1 f96386b;

    public g1(String str, h1 h1Var) {
        this.f96385a = str;
        this.f96386b = h1Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ah0.v.V(new f1(this.f96386b));
            m2.j(d05.o.TAG, "[handleActivityProfileCover] [" + bitmap.getWidth() + ':' + bitmap.getHeight() + "] allocationByteCount=" + x8.e0(bitmap.getAllocationByteCount()) + " coverUrl=" + this.f96385a, null);
        }
    }
}

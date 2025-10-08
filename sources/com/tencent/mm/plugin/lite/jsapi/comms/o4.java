package com.tencent.mm.plugin.lite.jsapi.comms;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class o4 implements d30.y {

    /* renamed from: a */
    public final /* synthetic */ n4 f135138a;

    public o4(n4 n4Var) {
        this.f135138a = n4Var;
    }

    @Override // d30.y
    public void a(Bitmap bitmap, byte[] bArr) {
        n4 n4Var = this.f135138a;
        String strA = n4Var.A(n4Var.f135112g, "[pushThumbToCache] download http picture error");
        if (bitmap == null || bitmap.isRecycled()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(23449, strA);
        }
    }
}

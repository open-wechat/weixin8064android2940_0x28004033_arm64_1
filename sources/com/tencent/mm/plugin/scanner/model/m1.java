package com.tencent.mm.plugin.scanner.model;

import android.graphics.Bitmap;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public final class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final n1 f149665d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.p f149666e;

    public m1(n1 info, di5.p callback) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f149665d = info;
        this.f149666e = callback;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        n1 n1Var = this.f149665d;
        String str = n1Var.f149667a;
        String str2 = n1Var.f149667a;
        n1Var.f149669c = 1;
        Bitmap bitmapF = null;
        if (w6.k(str)) {
            try {
                bitmapF = com.tencent.mm.sdk.platformtools.x.F(str2, null);
                if (bitmapF == null || bitmapF.isRecycled()) {
                    n1Var.f149668b = 3;
                } else {
                    n1Var.f149668b = 0;
                }
                if (bitmapF != null) {
                    bitmapF.getAllocationByteCount();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanGoodsResourceManager", e16, "decodeImage exception", new Object[0]);
                n1Var.f149668b = 3;
            }
            n1Var.f149669c = 2;
            if (bitmapF != null && !bitmapF.isRecycled()) {
                s1.f149697d.put(str2, bitmapF);
            }
        } else {
            n1Var.f149668b = 2;
            n1Var.f149669c = 2;
        }
        this.f149666e.invoke(n1Var, bitmapF);
    }
}

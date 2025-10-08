package com.tencent.mm.ui.conversation;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public final class c9 implements Runnable {

    /* renamed from: d */
    public rn0.q f194714d;

    /* renamed from: e */
    public String f194715e;

    /* renamed from: f */
    public String f194716f;

    /* renamed from: g */
    public String f194717g;

    /* renamed from: h */
    public String f194718h;

    /* renamed from: i */
    public String f194719i;

    /* renamed from: m */
    public boolean f194720m;

    /* renamed from: n */
    public byte[] f194721n;

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmapF;
        byte[] byteArray;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f194716f)) {
            bitmapF = wt0.d0.f417016a.f(this.f194717g, null);
        } else {
            bitmapF = wt0.d0.f417016a.f("file://" + this.f194716f, null);
            if (bitmapF == null || bitmapF.isRecycled()) {
                bitmapF = com.tencent.mm.sdk.platformtools.x.d0(this.f194717g);
                if (this.f194720m) {
                    com.tencent.mm.vfs.w6.h(this.f194716f);
                }
            }
        }
        if (bitmapF == null || bitmapF.isRecycled()) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(this.f194721n != null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenImKefuQuickBubbleDefaultHandler", "thumb image is null sendMessageDefaultImg:%b", objArr);
            byteArray = this.f194721n;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuQuickBubbleDefaultHandler", "thumb image is not null ", null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapF.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
        }
        com.tencent.mm.pluginsdk.model.app.t0.I(this.f194714d, this.f194715e, this.f194719i, this.f194718h, null, byteArray);
    }
}

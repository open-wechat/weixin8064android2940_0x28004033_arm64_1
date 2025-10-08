package com.tencent.mm.ui.conversation;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public final class z8 implements Runnable {

    /* renamed from: d */
    public rn0.q f195358d;

    /* renamed from: e */
    public String f195359e;

    /* renamed from: f */
    public String f195360f;

    /* renamed from: g */
    public String f195361g;

    /* renamed from: h */
    public String f195362h;

    /* renamed from: i */
    public String f195363i;

    /* renamed from: m */
    public boolean f195364m;

    /* renamed from: n */
    public byte[] f195365n;

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmapF;
        byte[] byteArray;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f195360f)) {
            bitmapF = wt0.d0.f417016a.f(this.f195361g, null);
        } else {
            bitmapF = wt0.d0.f417016a.f("file://" + this.f195360f, null);
            if (bitmapF == null || bitmapF.isRecycled()) {
                bitmapF = com.tencent.mm.sdk.platformtools.x.d0(this.f195361g);
                if (this.f195364m) {
                    com.tencent.mm.vfs.w6.h(this.f195360f);
                }
            }
        }
        if (bitmapF == null || bitmapF.isRecycled()) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(this.f195365n != null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenImKefuQuickBubbleDefaultHandler", "thumb image is null sendMessageDefaultImg:%b", objArr);
            byteArray = this.f195365n;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuQuickBubbleDefaultHandler", "thumb image is not null ", null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapF.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
        }
        com.tencent.mm.pluginsdk.model.app.t0.I(this.f195358d, this.f195359e, this.f195363i, this.f195362h, null, byteArray);
    }
}

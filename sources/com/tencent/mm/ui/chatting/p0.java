package com.tencent.mm.ui.chatting;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public rn0.q f189819d;

    /* renamed from: e, reason: collision with root package name */
    public String f189820e;

    /* renamed from: f, reason: collision with root package name */
    public String f189821f;

    /* renamed from: g, reason: collision with root package name */
    public String f189822g;

    /* renamed from: h, reason: collision with root package name */
    public String f189823h;

    /* renamed from: i, reason: collision with root package name */
    public String f189824i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f189825m;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f189826n;

    public p0(k0 k0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmapF;
        byte[] byteArray;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f189821f)) {
            bitmapF = wt0.d0.f417016a.f(this.f189822g, null);
        } else {
            bitmapF = wt0.d0.f417016a.f("file://" + this.f189821f, null);
            if (bitmapF == null || bitmapF.isRecycled()) {
                bitmapF = com.tencent.mm.sdk.platformtools.x.d0(this.f189822g);
                if (this.f189825m) {
                    com.tencent.mm.vfs.w6.h(this.f189821f);
                }
            }
        }
        if (bitmapF == null || bitmapF.isRecycled()) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(this.f189826n != null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceChattingUI", "thumb image is null sendMessageDefaultImg:%b", objArr);
            byteArray = this.f189826n;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceChattingUI", "thumb image is not null ", null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapF.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
        }
        com.tencent.mm.pluginsdk.model.app.t0.I(this.f189819d, this.f189820e, this.f189824i, this.f189823h, null, byteArray);
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class a3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f190576d;

    /* renamed from: e */
    public final /* synthetic */ b3 f190577e;

    public a3(b3 b3Var, Bitmap bitmap) {
        this.f190577e = b3Var;
        this.f190576d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap = this.f190576d;
        if (bitmap.isRecycled()) {
            return;
        }
        this.f190577e.f190628a.U.setImageBitmap(bitmap);
    }
}

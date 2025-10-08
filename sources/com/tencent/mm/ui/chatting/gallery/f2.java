package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public class f2 implements rj.h {
    public f2(n2 n2Var) {
    }

    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        Bitmap bitmap = (Bitmap) obj2;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryLazyLoader", "recycle bitmap:%s", bitmap.toString());
        bitmap.recycle();
    }
}

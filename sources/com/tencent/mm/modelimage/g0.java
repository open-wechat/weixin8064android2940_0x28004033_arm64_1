package com.tencent.mm.modelimage;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public class g0 implements rj.h {
    public g0(o0 o0Var) {
    }

    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        Bitmap bitmap = (Bitmap) obj2;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "[preRemoveCallback] key:%s remove bitmap without recycle! :%s size:%s", str, bitmap.toString(), Integer.valueOf(bitmap.getByteCount()));
    }
}

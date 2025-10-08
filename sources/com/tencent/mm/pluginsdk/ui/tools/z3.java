package com.tencent.mm.pluginsdk.ui.tools;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class z3 implements rj.h {
    public z3(i4 i4Var) {
    }

    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        Bitmap bitmap = (Bitmap) obj2;
        synchronized (i4.class) {
            if (bitmap != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageEngine", "recycle bitmap:%s", bitmap.toString());
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        }
    }
}

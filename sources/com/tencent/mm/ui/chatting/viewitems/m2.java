package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class m2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f191756d;

    /* renamed from: e */
    public final /* synthetic */ n2 f191757e;

    public m2(n2 n2Var, Bitmap bitmap) {
        this.f191757e = n2Var;
        this.f191756d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap = this.f191756d;
        if (bitmap.isRecycled()) {
            return;
        }
        this.f191757e.f191849a.U.setImageBitmap(bitmap);
    }
}

package com.tencent.mm.plugin.game.ui;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes9.dex */
public class z4 implements aw2.x {

    /* renamed from: a */
    public final /* synthetic */ String f133443a;

    /* renamed from: b */
    public final /* synthetic */ b5 f133444b;

    public z4(b5 b5Var, String str) {
        this.f133444b = b5Var;
        this.f133443a = str;
    }

    @Override // aw2.x
    public void a(View view, Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f133444b.B.put(this.f133443a, bitmap);
    }

    @Override // aw2.x
    public void b(String str, View view) {
    }
}

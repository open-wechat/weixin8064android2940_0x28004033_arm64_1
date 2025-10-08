package com.tencent.mm.plugin.game.ui.message;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes9.dex */
public class z0 implements aw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f133213a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f133214b;

    public z0(c1 c1Var, String str) {
        this.f133214b = c1Var;
        this.f133213a = str;
    }

    @Override // aw2.x
    public void a(View view, Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        ((mn0.h) this.f133214b.X1).put(this.f133213a, bitmap);
    }

    @Override // aw2.x
    public void b(String str, View view) {
    }
}

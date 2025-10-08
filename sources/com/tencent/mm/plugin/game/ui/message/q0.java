package com.tencent.mm.plugin.game.ui.message;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes9.dex */
public class q0 implements aw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f133170a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f133171b;

    public q0(t0 t0Var, String str) {
        this.f133171b = t0Var;
        this.f133170a = str;
    }

    @Override // aw2.x
    public void a(View view, Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        ((mn0.h) this.f133171b.X1).put(this.f133170a, bitmap);
    }

    @Override // aw2.x
    public void b(String str, View view) {
    }
}

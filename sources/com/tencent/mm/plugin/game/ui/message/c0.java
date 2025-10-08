package com.tencent.mm.plugin.game.ui.message;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes9.dex */
public class c0 implements aw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f133090a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InteractiveMsgMRecycleView f133091b;

    public c0(InteractiveMsgMRecycleView interactiveMsgMRecycleView, String str) {
        this.f133091b = interactiveMsgMRecycleView;
        this.f133090a = str;
    }

    @Override // aw2.x
    public void a(View view, Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        ((mn0.h) this.f133091b.f133054b2).put(this.f133090a, bitmap);
    }

    @Override // aw2.x
    public void b(String str, View view) {
    }
}

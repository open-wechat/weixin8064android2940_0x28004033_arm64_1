package com.tencent.mm.plugin.game.ui;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes9.dex */
public class e5 implements aw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f132935a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GameMessageListUserIconView f132936b;

    public e5(GameMessageListUserIconView gameMessageListUserIconView, String str) {
        this.f132936b = gameMessageListUserIconView;
        this.f132935a = str;
    }

    @Override // aw2.x
    public void a(View view, Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f132936b.f132498f.put(this.f132935a, bitmap);
    }

    @Override // aw2.x
    public void b(String str, View view) {
    }
}

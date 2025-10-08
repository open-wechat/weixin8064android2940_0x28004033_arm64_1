package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public final class v9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164397d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(TextStatusEditActivity textStatusEditActivity) {
        super(1);
        this.f164397d = textStatusEditActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "setForegroundPic requestEffect effectBitmap:" + bitmap, null);
        h7 h7Var = TextStatusEditActivity.f163629p2;
        this.f164397d.A7(bitmap);
        return oh5.f0.f319900a;
    }
}

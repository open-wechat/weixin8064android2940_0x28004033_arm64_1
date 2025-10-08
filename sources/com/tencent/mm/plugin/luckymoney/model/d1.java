package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public class d1 implements q2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f136557a;

    public d1(r2 r2Var, ImageView imageView) {
        this.f136557a = imageView;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.q2
    public void a(Bitmap bitmap, int i16, String str) {
        if (bitmap == null || bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "load error: %s, %s", Integer.valueOf(i16), str);
        } else {
            r2.sb(new c1(this, bitmap));
        }
    }
}

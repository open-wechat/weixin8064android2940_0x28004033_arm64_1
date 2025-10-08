package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public class e2 implements q2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f136579a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.w1 f136580b;

    public e2(r2 r2Var, ImageView imageView, com.tencent.mm.sdk.platformtools.w1 w1Var) {
        this.f136579a = imageView;
        this.f136580b = w1Var;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.q2
    public void a(Bitmap bitmap, int i16, String str) {
        if (bitmap == null || bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "load error: %s, %s", Integer.valueOf(i16), str);
            return;
        }
        d2 d2Var = new d2(this, str, bitmap);
        com.tencent.mm.sdk.platformtools.w1 w1Var = this.f136580b;
        if (w1Var != null) {
            ((com.tencent.mm.sdk.platformtools.f4) w1Var).a(d2Var);
        } else {
            r2.sb(d2Var);
        }
    }
}

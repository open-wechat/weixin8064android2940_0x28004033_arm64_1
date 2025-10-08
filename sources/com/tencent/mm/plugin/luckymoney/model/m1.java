package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class m1 implements q2 {

    /* renamed from: a */
    public final /* synthetic */ i13.e f136791a;

    /* renamed from: b */
    public final /* synthetic */ int f136792b;

    /* renamed from: c */
    public final /* synthetic */ int f136793c;

    /* renamed from: d */
    public final /* synthetic */ ImageView f136794d;

    public m1(r2 r2Var, i13.e eVar, int i16, int i17, ImageView imageView) {
        this.f136791a = eVar;
        this.f136792b = i16;
        this.f136793c = i17;
        this.f136794d = imageView;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.q2
    public void a(Bitmap bitmap, int i16, String str) {
        if (bitmap != null && !bitmap.isRecycled()) {
            ((rd5.t0) rd5.t0.f344539d).g(new l1(this, bitmap, i16, str));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "load error: %s, %s", Integer.valueOf(i16), str);
            i13.e eVar = this.f136791a;
            if (eVar != null) {
                eVar.onComplete(false);
            }
        }
    }
}

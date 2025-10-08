package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class g1 implements q2 {

    /* renamed from: a */
    public final /* synthetic */ i13.e f136663a;

    /* renamed from: b */
    public final /* synthetic */ int f136664b;

    /* renamed from: c */
    public final /* synthetic */ int f136665c;

    /* renamed from: d */
    public final /* synthetic */ ImageView f136666d;

    public g1(r2 r2Var, i13.e eVar, int i16, int i17, ImageView imageView) {
        this.f136663a = eVar;
        this.f136664b = i16;
        this.f136665c = i17;
        this.f136666d = imageView;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.q2
    public void a(Bitmap bitmap, int i16, String str) {
        if (bitmap != null && !bitmap.isRecycled()) {
            ((rd5.t0) rd5.t0.f344539d).g(new f1(this, bitmap, str));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[loadThumbView] load error: %s, %s", Integer.valueOf(i16), str);
            i13.e eVar = this.f136663a;
            if (eVar != null) {
                eVar.onComplete(false);
            }
        }
    }
}

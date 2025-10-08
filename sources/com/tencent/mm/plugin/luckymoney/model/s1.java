package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class s1 implements q2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f136864a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f136865b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f136866c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f136867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.w1 f136868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r2 f136869f;

    public s1(r2 r2Var, int i16, int i17, boolean z16, ImageView imageView, com.tencent.mm.sdk.platformtools.w1 w1Var) {
        this.f136869f = r2Var;
        this.f136864a = i16;
        this.f136865b = i17;
        this.f136866c = z16;
        this.f136867d = imageView;
        this.f136868e = w1Var;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.q2
    public void a(Bitmap bitmap, int i16, String str) {
        if (bitmap == null || bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "load error: %s, %s", Integer.valueOf(i16), str);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new r1(this, bitmap, i16, str));
    }
}

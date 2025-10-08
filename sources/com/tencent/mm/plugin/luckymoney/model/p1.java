package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class p1 implements q2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f136826a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f136827b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f136828c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f136829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f136830e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.q3 f136831f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r2 f136832g;

    public p1(r2 r2Var, int i16, int i17, boolean z16, ImageView imageView, long j16, com.tencent.mm.sdk.platformtools.q3 q3Var) {
        this.f136832g = r2Var;
        this.f136826a = i16;
        this.f136827b = i17;
        this.f136828c = z16;
        this.f136829d = imageView;
        this.f136830e = j16;
        this.f136831f = q3Var;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.q2
    public void a(Bitmap bitmap, int i16, String str) {
        if (bitmap == null || bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "load error: %s, %s", Integer.valueOf(i16), str);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new o1(this, bitmap, i16, str));
    }
}

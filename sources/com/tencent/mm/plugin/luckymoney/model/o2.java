package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class o2 implements q2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f136820a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r2 f136821b;

    public o2(r2 r2Var, long j16) {
        this.f136821b = r2Var;
        this.f136820a = j16;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.q2
    public void a(Bitmap bitmap, int i16, String str) {
        r2.aa(this.f136821b, null, str, 3, i16, this.f136820a);
    }
}

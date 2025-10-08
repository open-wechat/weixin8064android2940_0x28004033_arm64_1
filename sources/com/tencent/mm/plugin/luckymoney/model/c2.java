package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class c2 implements q2 {

    /* renamed from: a */
    public final /* synthetic */ i13.e f136548a;

    public c2(r2 r2Var, i13.e eVar) {
        this.f136548a = eVar;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.q2
    public void a(Bitmap bitmap, int i16, String str) {
        i13.e eVar = this.f136548a;
        if (bitmap == null || bitmap.isRecycled()) {
            eVar.onComplete(false);
        } else {
            eVar.onComplete(true);
        }
    }
}

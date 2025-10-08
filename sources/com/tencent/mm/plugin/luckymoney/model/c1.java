package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f136546d;

    /* renamed from: e */
    public final /* synthetic */ d1 f136547e;

    public c1(d1 d1Var, Bitmap bitmap) {
        this.f136547e = d1Var;
        this.f136546d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f136547e.f136557a.setImageBitmap(this.f136546d);
    }
}

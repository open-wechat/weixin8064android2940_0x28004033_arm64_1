package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class k3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f168218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f168219e;

    public k3(l3 l3Var, Bitmap bitmap) {
        this.f168219e = l3Var;
        this.f168218d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        l3 l3Var = this.f168219e;
        if (l3Var.f168239d == null || l3Var.f168240e.f167966p.getTag() == null || !l3Var.f168240e.f167966p.getTag().equals(l3Var.f168239d.field_bindSerial)) {
            return;
        }
        l3Var.f168240e.f167966p.setImageBitmap(this.f168218d);
    }
}

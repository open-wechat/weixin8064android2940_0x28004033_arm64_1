package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class d2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f190780d;

    /* renamed from: e */
    public final /* synthetic */ e2 f190781e;

    public d2(e2 e2Var, Bitmap bitmap) {
        this.f190781e = e2Var;
        this.f190780d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f190781e.f190863a.f190496f.setImageBitmap(this.f190780d);
    }
}

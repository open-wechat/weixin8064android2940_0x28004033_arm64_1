package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class f2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f190974d;

    /* renamed from: e */
    public final /* synthetic */ g2 f190975e;

    public f2(g2 g2Var, Bitmap bitmap) {
        this.f190975e = g2Var;
        this.f190974d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f190975e.f191065a.f190496f.setImageBitmap(this.f190974d);
    }
}

package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f189043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k2 f189044e;

    public j2(k2 k2Var, Bitmap bitmap) {
        this.f189044e = k2Var;
        this.f189043d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        k2 k2Var = this.f189044e;
        ((mn0.h) k2Var.f189065e.f189182p).put(k2Var.f189064d + "", this.f189043d);
    }
}

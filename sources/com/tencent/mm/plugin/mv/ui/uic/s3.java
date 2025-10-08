package com.tencent.mm.plugin.mv.ui.uic;

import android.widget.ImageView;

/* loaded from: classes6.dex */
public final class s3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f142621d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f142622e;

    public s3(ImageView imageView, di5.l lVar) {
        this.f142621d = imageView;
        this.f142622e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.f142621d;
        imageView.animate().alpha(1.0f).setDuration(200L).withEndAction(new r3(imageView, this.f142622e)).start();
    }
}

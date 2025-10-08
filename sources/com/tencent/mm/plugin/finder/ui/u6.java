package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes3.dex */
public final class u6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mj0.n f122145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f122146e;

    public u6(mj0.n nVar, Bitmap bitmap) {
        this.f122145d = nVar;
        this.f122146e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewB = this.f122145d.b();
        if (viewB != null) {
            MultiTouchImageView multiTouchImageView = (MultiTouchImageView) viewB;
            Bitmap bitmap = this.f122146e;
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            multiTouchImageView.f186055o = width;
            multiTouchImageView.f186056p = height;
            multiTouchImageView.i();
        }
    }
}

package com.tencent.mm.plugin.finder.live.view;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class x7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f110382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f110383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMiniView f110384f;

    public x7(Bitmap bitmap, ImageView imageView, FinderLiveMiniView finderLiveMiniView) {
        this.f110382d = bitmap;
        this.f110383e = imageView;
        this.f110384f = finderLiveMiniView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bitmap bitmap = this.f110382d;
        ah0.v.V(new w7(this.f110383e, this.f110384f, com.tencent.mm.sdk.platformtools.x.N(bitmap, bitmap.getHeight(), (int) (bitmap.getHeight() / (oj.h(com.tencent.mm.sdk.platformtools.a3.f181960a).y / oj.h(com.tencent.mm.sdk.platformtools.a3.f181960a).x)), true, false)));
    }
}

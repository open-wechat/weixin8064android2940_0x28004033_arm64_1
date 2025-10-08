package com.tencent.mm.plugin.finder.live.view;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class w7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f110355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMiniView f110356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f110357f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(ImageView imageView, FinderLiveMiniView finderLiveMiniView, Bitmap bitmap) {
        super(0);
        this.f110355d = imageView;
        this.f110356e = finderLiveMiniView;
        this.f110357f = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveMiniView finderLiveMiniView = this.f110356e;
        this.f110355d.setImageDrawable(new BitmapDrawable(finderLiveMiniView.getContext().getResources(), this.f110357f));
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveMiniView.getTAG(), "loadBackgroundImage success!", null);
        return oh5.f0.f319900a;
    }
}

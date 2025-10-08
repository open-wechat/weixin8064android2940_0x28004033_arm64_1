package com.tencent.mm.plugin.finder.live.view;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes.dex */
public final class e9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMRoundCornerImageView f109913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f109914e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(MMRoundCornerImageView mMRoundCornerImageView, Bitmap bitmap) {
        super(0);
        this.f109913d = mMRoundCornerImageView;
        this.f109914e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        this.f109913d.setImageBitmap(this.f109914e);
        return oh5.f0.f319900a;
    }
}

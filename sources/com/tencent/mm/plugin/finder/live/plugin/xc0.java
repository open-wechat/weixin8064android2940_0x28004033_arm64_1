package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;

/* loaded from: classes.dex */
public final class xc0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f108990d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f108991e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc0(View view, Bitmap bitmap) {
        super(0);
        this.f108990d = view;
        this.f108991e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f108990d;
        view.setBackground(new BitmapDrawable(view.getContext().getResources(), this.f108991e));
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.profile.uic;

import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class bk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f116644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(ImageView imageView) {
        super(0);
        this.f116644d = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f116644d;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        return oh5.f0.f319900a;
    }
}

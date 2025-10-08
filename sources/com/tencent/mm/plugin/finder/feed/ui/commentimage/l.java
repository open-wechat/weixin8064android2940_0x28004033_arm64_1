package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.view.View;

/* loaded from: classes2.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f104099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f104100e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f104101f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(View view, View view2, float f16) {
        super(0);
        this.f104099d = view;
        this.f104100e = view2;
        this.f104101f = f16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f104099d.setTranslationY(0.0f);
        this.f104100e.setTranslationY(-this.f104101f);
        return oh5.f0.f319900a;
    }
}

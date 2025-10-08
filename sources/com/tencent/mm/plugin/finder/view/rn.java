package com.tencent.mm.plugin.finder.view;

import android.content.Context;

/* loaded from: classes2.dex */
public final class rn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f124956d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout) {
        super(0);
        this.f124956d = horizontalVideoPreviewLayout;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f124956d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new HorizontalVideoSeekBarLayout(context);
    }
}

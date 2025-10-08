package com.tencent.mm.plugin.finder.view;

import android.view.ViewConfiguration;

/* loaded from: classes2.dex */
public final class yn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f125392d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout) {
        super(0);
        this.f125392d = horizontalVideoPreviewLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(ViewConfiguration.get(this.f125392d.getContext()).getScaledTouchSlop());
    }
}

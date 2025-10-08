package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes2.dex */
public final class xm extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f125346d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout) {
        super(1);
        this.f125346d = horizontalVideoPreviewLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).floatValue();
        HorizontalVideoPreviewLayout horizontalVideoPreviewLayout = this.f125346d;
        FinderThumbPlayerProxy finderThumbPlayerProxy = horizontalVideoPreviewLayout.f123698t;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.setVideoViewFocused(true);
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy2 = horizontalVideoPreviewLayout.f123698t;
        if (finderThumbPlayerProxy2 != null) {
            finderThumbPlayerProxy2.play();
        }
        horizontalVideoPreviewLayout.n(true, 3);
        return oh5.f0.f319900a;
    }
}

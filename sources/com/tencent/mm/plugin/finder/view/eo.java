package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class eo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ HorizontalVideoSeekBarLayout f124155d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo(HorizontalVideoSeekBarLayout horizontalVideoSeekBarLayout) {
        super(0);
        this.f124155d = horizontalVideoSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f124155d.getContentView().findViewById(R.id.kx3);
    }
}

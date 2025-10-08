package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class go extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ HorizontalVideoSeekBarLayout f124268d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go(HorizontalVideoSeekBarLayout horizontalVideoSeekBarLayout) {
        super(0);
        this.f124268d = horizontalVideoSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f124268d.getContentView().findViewById(R.id.t57);
    }
}

package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;

/* renamed from: com.tencent.mm.plugin.finder.view.do */
/* loaded from: classes2.dex */
public final class Cdo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ HorizontalVideoSeekBarLayout f124071d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cdo(HorizontalVideoSeekBarLayout horizontalVideoSeekBarLayout) {
        super(0);
        this.f124071d = horizontalVideoSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f124071d.getContentView().findViewById(R.id.fsk);
    }
}

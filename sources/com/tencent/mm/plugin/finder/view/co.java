package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderHorizontalLongVideoPlayerSeekBar;

/* loaded from: classes2.dex */
public final class co extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ HorizontalVideoSeekBarLayout f123949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co(HorizontalVideoSeekBarLayout horizontalVideoSeekBarLayout) {
        super(0);
        this.f123949d = horizontalVideoSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderHorizontalLongVideoPlayerSeekBar) this.f123949d.getContentView().findViewById(R.id.p08);
    }
}

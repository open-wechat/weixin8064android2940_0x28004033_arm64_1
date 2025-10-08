package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar;

/* loaded from: classes2.dex */
public final class n9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMediaPreviewUI f121851d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(FinderMediaPreviewUI finderMediaPreviewUI) {
        super(0);
        this.f121851d = finderMediaPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderLongVideoPlayerSeekBar) this.f121851d.findViewById(R.id.p08);
    }
}

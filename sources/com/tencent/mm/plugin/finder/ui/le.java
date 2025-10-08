package com.tencent.mm.plugin.finder.ui;

import android.widget.SeekBar;

/* loaded from: classes7.dex */
public final class le extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121786d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le(FinderSelectCoverUI finderSelectCoverUI) {
        super(0);
        this.f121786d = finderSelectCoverUI;
    }

    @Override // di5.a
    public Object invoke() {
        SeekBar seekBar = this.f121786d.C;
        if (seekBar != null) {
            seekBar.setEnabled(false);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("seekBar");
        throw null;
    }
}

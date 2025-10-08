package com.tencent.mm.plugin.finder.view;

import android.widget.SeekBar;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class kg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderProgressBar f124497d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg(FinderProgressBar finderProgressBar) {
        super(0);
        this.f124497d = finderProgressBar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProgressBar finderProgressBar = this.f124497d;
        SeekBar seekBar = (SeekBar) finderProgressBar.findViewById(R.id.mhc);
        seekBar.setOnSeekBarChangeListener(finderProgressBar);
        return seekBar;
    }
}

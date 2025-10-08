package com.tencent.mm.plugin.finder.ui;

import android.widget.SeekBar;

/* loaded from: classes10.dex */
public final class vd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f122190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f122191e;

    public vd(FinderSelectCoverUI finderSelectCoverUI, long j16) {
        this.f122190d = finderSelectCoverUI;
        this.f122191e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderSelectCoverUI finderSelectCoverUI = this.f122190d;
        long longExtra = finderSelectCoverUI.getIntent().getLongExtra("cover_time_ms", 0L);
        if (longExtra > 0) {
            if (finderSelectCoverUI.C == null) {
                kotlin.jvm.internal.o.o("seekBar");
                throw null;
            }
            long max = (r3.getMax() * longExtra) / this.f122191e;
            SeekBar seekBar = finderSelectCoverUI.C;
            if (seekBar != null) {
                seekBar.setProgress((int) max);
            } else {
                kotlin.jvm.internal.o.o("seekBar");
                throw null;
            }
        }
    }
}

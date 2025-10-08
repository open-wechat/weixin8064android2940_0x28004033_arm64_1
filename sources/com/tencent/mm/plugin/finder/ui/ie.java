package com.tencent.mm.plugin.finder.ui;

import android.widget.SeekBar;
import wq4.q04;

/* loaded from: classes13.dex */
public final class ie implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final di5.p f121689d;

    /* renamed from: e, reason: collision with root package name */
    public long f121690e = -1;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121691f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q04 f121692g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f121693h;

    public ie(FinderSelectCoverUI finderSelectCoverUI, q04 q04Var, long j16) {
        this.f121691f = finderSelectCoverUI;
        this.f121692g = q04Var;
        this.f121693h = j16;
        this.f121689d = new he(finderSelectCoverUI, q04Var);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        FinderSelectCoverUI finderSelectCoverUI = this.f121691f;
        if (finderSelectCoverUI.C == null) {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
        long max = (long) ((i16 / r6.getMax()) * this.f121693h);
        xm2.l9 l9VarY6 = finderSelectCoverUI.Y6();
        if (l9VarY6 != null) {
            l9VarY6.seekTo(max);
        }
        if (j42.e0.b(this.f121692g)) {
            return;
        }
        l65.k kVar = finderSelectCoverUI.R;
        if (kVar != null) {
            kVar.b(this.f121690e);
        }
        l65.k kVar2 = finderSelectCoverUI.R;
        if (kVar2 != null) {
            kVar2.a(ph5.b0.c(Long.valueOf(max)), this.f121689d);
        }
        this.f121690e = max;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}

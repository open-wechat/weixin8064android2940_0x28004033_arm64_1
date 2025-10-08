package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.widget.SeekBar;
import wq4.q04;

/* loaded from: classes13.dex */
public final class ke extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f121755e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f121756f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q04 f121757g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke(FinderSelectCoverUI finderSelectCoverUI, long j16, long j17, q04 q04Var) {
        super(0);
        this.f121754d = finderSelectCoverUI;
        this.f121755e = j16;
        this.f121756f = j17;
        this.f121757g = q04Var;
    }

    @Override // di5.a
    public Object invoke() {
        l65.k kVar;
        FinderSelectCoverUI finderSelectCoverUI = this.f121754d;
        SeekBar seekBar = finderSelectCoverUI.C;
        if (seekBar == null) {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
        seekBar.setEnabled(true);
        View view = finderSelectCoverUI.D;
        if (view == null) {
            kotlin.jvm.internal.o.o("selectBtn");
            throw null;
        }
        view.setEnabled(true);
        View view2 = finderSelectCoverUI.K;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("previewBtn");
            throw null;
        }
        view2.setEnabled(true);
        SeekBar seekBar2 = finderSelectCoverUI.C;
        if (seekBar2 == null) {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
        q04 q04Var = this.f121757g;
        long j16 = this.f121756f;
        seekBar2.setOnSeekBarChangeListener(new ie(finderSelectCoverUI, q04Var, j16));
        xm2.l9 l9VarY6 = finderSelectCoverUI.Y6();
        if (l9VarY6 != null) {
            l9VarY6.seekTo(0L);
        }
        long j17 = this.f121755e;
        if (j17 > 0) {
            if (finderSelectCoverUI.C == null) {
                kotlin.jvm.internal.o.o("seekBar");
                throw null;
            }
            long max = (r1.getMax() * j17) / j16;
            SeekBar seekBar3 = finderSelectCoverUI.C;
            if (seekBar3 == null) {
                kotlin.jvm.internal.o.o("seekBar");
                throw null;
            }
            seekBar3.setProgress((int) max);
        }
        if (!j42.e0.b(q04Var) && (kVar = finderSelectCoverUI.R) != null) {
            kVar.a(ph5.b0.c(0L), new je(finderSelectCoverUI, q04Var));
        }
        return oh5.f0.f319900a;
    }
}

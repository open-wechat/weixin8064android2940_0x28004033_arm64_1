package com.tencent.mm.plugin.finder.convert;

import android.widget.SeekBar;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class wl implements xm2.p9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99192d;

    public wl(c75.s0 s0Var) {
        this.f99192d = s0Var;
    }

    @Override // xm2.p9
    public void onVideoPause() {
    }

    @Override // xm2.p9
    public void onVideoPlay() {
    }

    @Override // xm2.p9
    public void x2(long j16, long j17) {
        SeekBar seekBar;
        if (j17 <= 0 || (seekBar = (SeekBar) this.f99192d.n(R.id.f43684oy0)) == null) {
            return;
        }
        seekBar.setProgress(fi5.d.b((j16 * 1000.0f) / j17));
    }
}

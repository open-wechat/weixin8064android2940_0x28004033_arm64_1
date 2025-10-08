package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.mm.transvoice.ui.SoundWaveView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes13.dex */
public final class e3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l3 f174376d;

    public e3(l3 l3Var) {
        this.f174376d = l3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l3 l3Var = this.f174376d;
        WeImageView weImageView = l3Var.f174495y;
        kotlin.jvm.internal.o.d(weImageView);
        weImageView.setVisibility(8);
        SoundWaveView soundWaveView = l3Var.f174484n;
        kotlin.jvm.internal.o.d(soundWaveView);
        soundWaveView.setVisibility(0);
    }
}

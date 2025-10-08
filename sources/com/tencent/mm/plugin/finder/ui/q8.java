package com.tencent.mm.plugin.finder.ui;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class q8 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShareProductUI f121999d;

    public q8(FinderLiveShareProductUI finderLiveShareProductUI) {
        this.f121999d = finderLiveShareProductUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        new Handler(Looper.getMainLooper()).postDelayed(new p8(this.f121999d), 200L);
    }
}

package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class i1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151652d;

    public i1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f151652d = colorfulSelfQRCodeUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co.a.makeText(this.f151652d.getContext(), R.string.i87, 1).show();
    }
}

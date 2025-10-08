package com.tencent.mm.plugin.remittance.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class n8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SelectRemittanceContactUI f148538d;

    public n8(SelectRemittanceContactUI selectRemittanceContactUI) {
        this.f148538d = selectRemittanceContactUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = SelectRemittanceContactUI.f148282J;
        this.f148538d.getContentView().findViewById(R.id.og6).sendAccessibilityEvent(128);
    }
}

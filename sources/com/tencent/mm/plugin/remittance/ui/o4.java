package com.tencent.mm.plugin.remittance.ui;

import com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI;

/* loaded from: classes10.dex */
public class o4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI.AnonymousClass3 f148547d;

    public o4(RemittanceDetailUI.AnonymousClass3 anonymousClass3) {
        this.f148547d = anonymousClass3;
    }

    @Override // java.lang.Runnable
    public void run() {
        RemittanceDetailUI.this.finish();
    }
}

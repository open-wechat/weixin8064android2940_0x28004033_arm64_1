package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes3.dex */
public final class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f164236d;

    public p3(TextStatusCardFeedsActivity textStatusCardFeedsActivity) {
        this.f164236d = textStatusCardFeedsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextStatusCardFeedsActivity textStatusCardFeedsActivity = this.f164236d;
        if (textStatusCardFeedsActivity.isFinishing()) {
            return;
        }
        textStatusCardFeedsActivity.Q6();
    }
}

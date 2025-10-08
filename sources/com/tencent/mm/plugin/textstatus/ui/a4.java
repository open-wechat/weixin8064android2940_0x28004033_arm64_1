package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class a4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f163770d;

    public a4(TextStatusCardFeedsActivity textStatusCardFeedsActivity) {
        this.f163770d = textStatusCardFeedsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x54.i iVar = this.f163770d.f163549n;
        if (iVar != null) {
            iVar.n();
        }
    }
}

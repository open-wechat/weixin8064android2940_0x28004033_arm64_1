package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class m3 implements s44.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f164168a;

    public m3(TextStatusCardFeedsActivity textStatusCardFeedsActivity) {
        this.f164168a = textStatusCardFeedsActivity;
    }

    @Override // s44.m0
    public void a(int i16, Object obj) {
        if (i16 == 1) {
            this.f164168a.onBackPressed();
        }
    }
}

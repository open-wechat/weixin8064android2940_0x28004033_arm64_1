package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes7.dex */
public final class u5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164377d;

    public u5(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f164377d = textStatusDoWhatActivityV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164377d;
        textStatusDoWhatActivityV2.f163606p = false;
        textStatusDoWhatActivityV2.finish();
    }
}

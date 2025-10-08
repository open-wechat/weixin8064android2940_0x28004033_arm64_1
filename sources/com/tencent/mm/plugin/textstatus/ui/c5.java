package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes7.dex */
public final class c5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextStatusDoWhatActivity f163824d;

    public c5(TextStatusDoWhatActivity textStatusDoWhatActivity) {
        this.f163824d = textStatusDoWhatActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextStatusDoWhatActivity textStatusDoWhatActivity = this.f163824d;
        textStatusDoWhatActivity.f163580n = false;
        textStatusDoWhatActivity.finish();
    }
}

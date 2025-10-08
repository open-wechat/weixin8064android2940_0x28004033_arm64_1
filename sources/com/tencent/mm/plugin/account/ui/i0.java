package com.tencent.mm.plugin.account.ui;

/* loaded from: classes6.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69591d;

    public i0(BaseLoginVoiceUI baseLoginVoiceUI) {
        this.f69591d = baseLoginVoiceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseLoginVoiceUI baseLoginVoiceUI = this.f69591d;
        baseLoginVoiceUI.finish();
        baseLoginVoiceUI.overridePendingTransition(-1, -1);
    }
}

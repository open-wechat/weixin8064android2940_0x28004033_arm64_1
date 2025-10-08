package com.tencent.mm.plugin.brandservice.ui.timeline;

/* loaded from: classes4.dex */
public final class a4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BizTimeLineSettingUI f88680d;

    public a4(BizTimeLineSettingUI bizTimeLineSettingUI) {
        this.f88680d = bizTimeLineSettingUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizTimeLineSettingUI bizTimeLineSettingUI = this.f88680d;
        if (!bizTimeLineSettingUI.f88672o || bizTimeLineSettingUI.isFinishing()) {
            return;
        }
        BizTimeLineSettingUI.M6(bizTimeLineSettingUI);
    }
}

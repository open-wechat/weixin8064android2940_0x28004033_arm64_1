package com.tencent.mm.plugin.sns.ui;

import android.media.AudioManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e9 implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ SightVideoFullScreenView f158469d;

    public e9(SightVideoFullScreenView sightVideoFullScreenView) {
        this.f158469d = sightVideoFullScreenView;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i16) {
        SnsMethodCalculate.markStartTimeMs("onAudioFocusChange", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$AudioFocusChangeListener");
        int i17 = SightVideoFullScreenView.f156910x0;
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        this.f158469d.getClass();
        SnsMethodCalculate.markStartTimeMs("onAudioFocusChanged", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "onAudioFocusChanged is called, focusChange is " + i16, null);
        SnsMethodCalculate.markEndTimeMs("onAudioFocusChanged", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onAudioFocusChange", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$AudioFocusChangeListener");
    }
}

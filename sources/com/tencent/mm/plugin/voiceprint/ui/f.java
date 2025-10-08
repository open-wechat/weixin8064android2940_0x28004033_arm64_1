package com.tencent.mm.plugin.voiceprint.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseVoicePrintUI f166189d;

    public f(BaseVoicePrintUI baseVoicePrintUI) {
        this.f166189d = baseVoicePrintUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseVoicePrintUI baseVoicePrintUI = this.f166189d;
        baseVoicePrintUI.f166110i.setErr(R.string.k_4);
        baseVoicePrintUI.f166110i.c();
        VoicePrintVolumeMeter voicePrintVolumeMeter = baseVoicePrintUI.f166109h;
        voicePrintVolumeMeter.f166165q = false;
        voicePrintVolumeMeter.f166164p = -1.0f;
        voicePrintVolumeMeter.f166166r = false;
        voicePrintVolumeMeter.f166163o = 0.0f;
        voicePrintVolumeMeter.postInvalidate();
        voicePrintVolumeMeter.f166166r = false;
        voicePrintVolumeMeter.f166160i.d();
        voicePrintVolumeMeter.postInvalidate();
    }
}

package com.tencent.mm.plugin.luckymoney.story;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeStoryVideoManager f137200d;

    public l0(EnvelopeStoryVideoManager envelopeStoryVideoManager) {
        this.f137200d = envelopeStoryVideoManager;
    }

    @Override // java.lang.Runnable
    public void run() {
        EnvelopeStoryVideoManager envelopeStoryVideoManager = this.f137200d;
        MMActivity mMActivity = envelopeStoryVideoManager.f137113d;
        if (mMActivity == null) {
            return;
        }
        mMActivity.getSupportActionBar().j().setOnTouchListener(new t0(envelopeStoryVideoManager));
    }
}

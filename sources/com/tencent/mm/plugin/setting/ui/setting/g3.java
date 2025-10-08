package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PreviewLastHdHeadImg f151593d;

    public g3(PreviewLastHdHeadImg previewLastHdHeadImg) {
        this.f151593d = previewLastHdHeadImg;
    }

    @Override // java.lang.Runnable
    public void run() {
        PreviewLastHdHeadImg previewLastHdHeadImg = this.f151593d;
        co.a.makeText(previewLastHdHeadImg.getContext(), previewLastHdHeadImg.getContext().getString(R.string.i87), 1).show();
    }
}

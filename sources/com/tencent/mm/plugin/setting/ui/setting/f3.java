package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PreviewLastHdHeadImg f151554d;

    public f3(PreviewLastHdHeadImg previewLastHdHeadImg) {
        this.f151554d = previewLastHdHeadImg;
    }

    @Override // java.lang.Runnable
    public void run() {
        PreviewLastHdHeadImg previewLastHdHeadImg = this.f151554d;
        if (!com.tencent.mm.vfs.w6.k(previewLastHdHeadImg.f150797i)) {
            co.a.makeText(previewLastHdHeadImg.getContext(), previewLastHdHeadImg.getContext().getString(R.string.ipv), 1).show();
            return;
        }
        String str = mt4.c.d() + "hdImg_" + rj.k.g(previewLastHdHeadImg.f150796h.getBytes()) + System.currentTimeMillis() + ResourcesUtils.JPG;
        com.tencent.mm.vfs.w6.c(previewLastHdHeadImg.f150797i, str);
        mt4.c.f(str, previewLastHdHeadImg.getContext());
        co.a.makeText(previewLastHdHeadImg.getContext(), previewLastHdHeadImg.getContext().getString(R.string.frx, mt4.c.d()), 1).show();
    }
}

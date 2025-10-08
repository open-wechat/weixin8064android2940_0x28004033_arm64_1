package com.tencent.mm.ui.tools;

import android.widget.ImageView;

/* loaded from: classes13.dex */
public class c2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropImageNewUI f197056d;

    public c2(CropImageNewUI cropImageNewUI) {
        this.f197056d = cropImageNewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        CropImageNewUI cropImageNewUI = this.f197056d;
        if (cropImageNewUI.getIntent().getBooleanExtra("CropImage_DirectlyIntoFilter", false)) {
            cropImageNewUI.finish();
            return;
        }
        cropImageNewUI.f196778g.setVisibility(8);
        cropImageNewUI.f196779h.setVisibility(0);
        ImageView imageView = cropImageNewUI.f196781m;
        imageView.setVisibility(((Integer) imageView.getTag()).intValue());
        cropImageNewUI.f196780i.setVisibility(0);
    }
}

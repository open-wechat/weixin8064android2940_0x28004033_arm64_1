package com.tencent.mm.plugin.topstory.ui.home;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class d2 implements xu0.h {
    public d2(TopStoryUploadUI topStoryUploadUI) {
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        Bitmap bitmap;
        com.tencent.mm.sdk.platformtools.m2.s("micromsg.topstory.TopStoryUploadUI", "onProcessBitmap url = " + str, null);
        if (bVar == null || (bitmap = bVar.f439715d) == null || bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.s("micromsg.topstory.TopStoryUploadUI", "onProcessBitmap bitmap is null", null);
            return null;
        }
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("micromsg.topstory.TopStoryUploadUI", "onProcessBitmap url is null", null);
            return null;
        }
        if (!(view instanceof ImageView)) {
            com.tencent.mm.sdk.platformtools.m2.s("micromsg.topstory.TopStoryUploadUI", "onProcessBitmap view not ImageView", null);
            return null;
        }
        if (bVar.f439715d.getWidth() < bVar.f439715d.getHeight()) {
            ((ImageView) view).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) view).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}

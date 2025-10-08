package com.tencent.mm.plugin.music.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes4.dex */
public final class f implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FloatBallMusicViewNew f141918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f141919e;

    public f(FloatBallMusicViewNew floatBallMusicViewNew, String str) {
        this.f141918d = floatBallMusicViewNew;
        this.f141919e = str;
    }

    @Override // wt0.u
    public void b() {
        int i16 = FloatBallMusicViewNew.f141856i;
        this.f141918d.a();
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return this.f141919e;
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        FloatBallMusicViewNew floatBallMusicViewNew = this.f141918d;
        if (bitmap == null || bitmap.isRecycled()) {
            int i16 = FloatBallMusicViewNew.f141856i;
            floatBallMusicViewNew.a();
            return;
        }
        ImageView imageView = floatBallMusicViewNew.f141857d;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = floatBallMusicViewNew.f141857d;
        if (imageView2 != null) {
            imageView2.setPadding(0, 0, 0, 0);
        }
        ImageView imageView3 = floatBallMusicViewNew.f141857d;
        if (imageView3 != null) {
            imageView3.setImageBitmap(bitmap);
        }
    }
}

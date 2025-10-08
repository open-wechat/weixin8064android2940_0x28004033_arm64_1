package com.tencent.mm.plugin.fts;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes9.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f129212d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f129213e;

    /* renamed from: f */
    public final /* synthetic */ i f129214f;

    public h(i iVar, String str, Bitmap bitmap) {
        this.f129214f = iVar;
        this.f129212d = str;
        this.f129213e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f129214f;
        if (this.f129212d.equals(iVar.f129218a.getTag())) {
            is2.m mVar = new is2.m(iVar.f129219b.getResources(), this.f129213e);
            ImageView imageView = iVar.f129218a;
            imageView.setImageDrawable(mVar);
            imageView.postInvalidate();
        }
    }
}

package com.tencent.mm.pluginsdk.ui.tools;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes12.dex */
public class b4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageView f181081d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f181082e;

    public b4(c4 c4Var, ImageView imageView, Bitmap bitmap) {
        this.f181081d = imageView;
        this.f181082e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        g4.a(this.f181081d, this.f181082e);
    }
}

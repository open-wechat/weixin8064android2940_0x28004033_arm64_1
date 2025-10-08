package com.tencent.mm.pluginsdk.ui.tools;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes12.dex */
public class c4 implements yy0.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i4 f181111d;

    public c4(i4 i4Var) {
        this.f181111d = i4Var;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        i4 i4Var = this.f181111d;
        i4Var.f181257g.put(str, bitmap);
        ImageView imageView = (ImageView) i4Var.f181255e.get(str);
        if (imageView != null) {
            i4Var.f181256f.remove(imageView);
            i4Var.f181254d.post(new b4(this, imageView, bitmap));
        }
        i4Var.f181255e.remove(str);
    }
}

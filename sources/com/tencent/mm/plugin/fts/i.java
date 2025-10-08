package com.tencent.mm.plugin.fts;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes9.dex */
public class i implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f129218a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f129219b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f129220c;

    public i(n nVar, ImageView imageView, Context context) {
        this.f129220c = nVar;
        this.f129218a = imageView;
        this.f129219b = context;
    }

    public void a(k kVar, String str, boolean z16) {
        n nVar = this.f129220c;
        nVar.f129542j.remove(str);
        if (z16) {
            Bitmap bitmapE = nVar.e(str);
            if (str.equals(this.f129218a.getTag())) {
                nVar.f129537e.post(new h(this, str, bitmapE));
            }
        }
    }
}

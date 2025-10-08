package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class xu implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ av f109053a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f109054b;

    public xu(av avVar, int i16) {
        this.f109053a = avVar;
        this.f109054b = i16;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            av avVar = this.f109053a;
            ArrayList arrayList = avVar.f106026y;
            int i16 = this.f109054b;
            synchronized (arrayList) {
                int i17 = xi0.i.f423960a;
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i17, i17, true);
                kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                avVar.f106026y.add(bitmapCreateScaledBitmap);
                avVar.f106027z.add(Integer.valueOf(i16));
            }
        }
    }
}

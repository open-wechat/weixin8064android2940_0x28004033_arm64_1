package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import com.tencent.mapsdk.internal.lk;

/* loaded from: classes11.dex */
public class rb extends kh {

    /* renamed from: h, reason: collision with root package name */
    private static lk.a f32574h = new lk.a(Bitmap.Config.ARGB_8888);

    public rb() {
        kh.a(f32574h);
    }

    @Override // com.tencent.mapsdk.internal.kh
    public final boolean f() throws SecurityException {
        Bitmap bitmap = this.f31519c;
        if (bitmap != null && !bitmap.isRecycled() && this.f31518b.get() <= 0) {
            synchronized (this.f31523g) {
                this.f31519c.recycle();
            }
            lb.a(kx.f31656s).a("tileBitmap recycle out");
        }
        this.f31520d = null;
        Bitmap bitmap2 = this.f31519c;
        return bitmap2 == null || bitmap2.isRecycled();
    }

    public rb(byte[] bArr) {
        super(bArr);
        kh.a(f32574h);
    }
}

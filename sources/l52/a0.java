package l52;

import android.graphics.Bitmap;

/* loaded from: classes6.dex */
public final class a0 extends wh1.t {

    /* renamed from: m, reason: collision with root package name */
    public Bitmap f295858m;

    @Override // wh1.t, wh1.w
    public Bitmap getBitmap() {
        Bitmap bitmap = this.f295858m;
        if (bitmap != null) {
            return bitmap;
        }
        Bitmap bitmap2 = super.getBitmap();
        kotlin.jvm.internal.o.f(bitmap2, "getBitmap(...)");
        return bitmap2;
    }

    @Override // wh1.t, wh1.w
    public void q(boolean z16) {
        super.q(z16);
        this.f295858m = null;
    }
}

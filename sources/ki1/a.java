package ki1;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public class a implements wt0.r {

    /* renamed from: d, reason: collision with root package name */
    public static final a f289686d = new a();

    @Override // wt0.r
    public Bitmap c(Bitmap bitmap) {
        return (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) ? bitmap : com.tencent.mm.sdk.platformtools.x.p0(bitmap, false, bitmap.getWidth() / 2, false, null);
    }

    @Override // wt0.i0
    public String key() {
        return "FloatBallIcon";
    }
}

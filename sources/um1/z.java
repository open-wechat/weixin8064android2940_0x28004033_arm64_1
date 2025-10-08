package um1;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class z implements s20.e {

    /* renamed from: d */
    public final /* synthetic */ String f374324d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f374325e;

    /* renamed from: f */
    public final /* synthetic */ boolean f374326f;

    public z(String str, ImageView imageView, boolean z16) {
        this.f374324d = str;
        this.f374325e = imageView;
        this.f374326f = z16;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        String str2 = this.f374324d;
        if (str2 == null || bitmap == null || bitmap.isRecycled() || !str.equals(str2)) {
            return;
        }
        this.f374325e.post(new y(this, bitmap));
    }
}

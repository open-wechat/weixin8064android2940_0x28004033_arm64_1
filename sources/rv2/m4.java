package rv2;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes6.dex */
public class m4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageView f349904d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f349905e;

    public m4(n4 n4Var, ImageView imageView, Bitmap bitmap) {
        this.f349904d = imageView;
        this.f349905e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f349904d.setImageBitmap(this.f349905e);
    }
}

package xf4;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class j2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f423082d;

    /* renamed from: e */
    public final /* synthetic */ k2 f423083e;

    public j2(k2 k2Var, Bitmap bitmap) {
        this.f423083e = k2Var;
        this.f423082d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        k2 k2Var = this.f423083e;
        k2Var.f423086a.f170704m.setScaleType(ImageView.ScaleType.CENTER_CROP);
        k2Var.f423086a.f170704m.setImageBitmap(this.f423082d);
    }
}

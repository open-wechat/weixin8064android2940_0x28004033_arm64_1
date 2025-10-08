package um1;

import android.graphics.Bitmap;
import android.graphics.PorterDuff;

/* loaded from: classes10.dex */
public class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f374289d;

    /* renamed from: e */
    public final /* synthetic */ d0 f374290e;

    public c0(d0 d0Var, Bitmap bitmap) {
        this.f374290e = d0Var;
        this.f374289d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        d0 d0Var = this.f374290e;
        d0Var.f374291a.setImageBitmap(this.f374289d);
        d0Var.f374291a.setColorFilter(d0Var.f374292b, PorterDuff.Mode.SRC_IN);
    }
}

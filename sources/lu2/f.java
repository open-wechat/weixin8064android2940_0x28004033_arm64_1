package lu2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes9.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f300640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f300641e;

    public f(h hVar, Bitmap bitmap) {
        this.f300640d = hVar;
        this.f300641e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gu2.b bVarB = this.f300640d.B();
        bVarB.f256112b.setBackground(new BitmapDrawable(this.f300641e));
    }
}

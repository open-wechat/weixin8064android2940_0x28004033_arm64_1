package wd3;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f391231d;

    /* renamed from: e */
    public final /* synthetic */ n f391232e;

    public m(n nVar, Bitmap bitmap) {
        this.f391232e = nVar;
        this.f391231d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f391232e.f391233d.setImageBitmap(this.f391231d);
    }
}

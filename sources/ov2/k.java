package ov2;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes9.dex */
public class k implements aw2.x {

    /* renamed from: a */
    public final /* synthetic */ String f322642a;

    /* renamed from: b */
    public final /* synthetic */ m f322643b;

    public k(m mVar, String str) {
        this.f322643b = mVar;
        this.f322642a = str;
    }

    @Override // aw2.x
    public void a(View view, Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        ((mn0.h) this.f322643b.f322657g.f131555c2).put(this.f322642a, bitmap);
    }

    @Override // aw2.x
    public void b(String str, View view) {
    }
}

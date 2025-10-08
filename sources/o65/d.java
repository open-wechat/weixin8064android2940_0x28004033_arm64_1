package o65;

import android.graphics.Bitmap;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: b */
    public int f316905b;

    /* renamed from: c */
    public int f316906c;

    /* renamed from: d */
    public Bitmap f316907d;

    /* renamed from: a */
    public final String f316904a = "BitmapEffector@" + hashCode();

    /* renamed from: e */
    public final p f316908e = new p();

    public final void a(di5.l callback) {
        int i16;
        kotlin.jvm.internal.o.g(callback, "callback");
        int i17 = this.f316905b;
        if (i17 <= 0 || (i16 = this.f316906c) <= 0) {
            r65.b.f(this.f316904a, "size error [" + this.f316905b + ", " + this.f316906c + ']', new Object[0]);
            callback.invoke(this.f316907d);
            return;
        }
        boolean z16 = qa5.k.f334117a;
        p pVar = this.f316908e;
        if (z16) {
            pVar.i(i17, i16);
            pVar.d();
            pVar.h(new b(callback));
        } else {
            callback.invoke(null);
        }
        pVar.e(new c(this));
    }

    public final void b(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        r65.b.c(this.f316904a, "setInputBitmap: " + bitmap + ", size:[" + bitmap.getWidth() + ',' + bitmap.getHeight() + ']', new Object[0]);
        this.f316907d = bitmap;
        this.f316908e.k(bitmap);
    }
}

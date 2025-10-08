package oi3;

import android.graphics.Bitmap;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f319988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f319989e;

    public f(d dVar, Bitmap bitmap) {
        this.f319988d = dVar;
        this.f319989e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.f319988d;
        dVar.getClass();
        Bitmap bitmap = this.f319989e;
        o.g(bitmap, "bitmap");
        dVar.f319984d.setImageBitmap(bitmap);
        dVar.f319986f = true;
    }
}

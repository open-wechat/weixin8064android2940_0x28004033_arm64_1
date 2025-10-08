package x15;

import android.graphics.Bitmap;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class h implements q43.b {

    /* renamed from: a, reason: collision with root package name */
    public final rj.j f419446a = new mn0.h(10, h.class);

    @Override // q43.b
    public void a(q43.f param, Bitmap bitmap) {
        o.g(param, "param");
        if (bitmap == null) {
            return;
        }
        ((mn0.h) this.f419446a).put(param.c(), bitmap);
    }

    @Override // q43.b
    public Bitmap b(q43.f param) {
        o.g(param, "param");
        return (Bitmap) ((mn0.h) this.f419446a).get(param.c());
    }
}

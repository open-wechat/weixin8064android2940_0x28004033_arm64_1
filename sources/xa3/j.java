package xa3;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes10.dex */
public final class j implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z10.a f421920a;

    public j(z10.a aVar) {
        this.f421920a = aVar;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        z10.a aVar = this.f421920a;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        kotlin.jvm.internal.o.d(bVar);
        Bitmap bitmap = bVar.f439715d;
        kotlin.jvm.internal.o.f(bitmap, "bitmap");
        return bitmap;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}

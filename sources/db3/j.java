package db3;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes4.dex */
public final class j implements xu0.h {

    /* renamed from: a */
    public final /* synthetic */ b0 f209789a;

    /* renamed from: b */
    public final /* synthetic */ ImageView f209790b;

    public j(b0 b0Var, ImageView imageView) {
        this.f209789a = b0Var;
        this.f209790b = imageView;
    }

    @Override // xu0.h
    public void a(String url, View view, yu0.b bVar) {
        kotlin.jvm.internal.o.g(url, "url");
        if ((bVar != null ? bVar.f439715d : null) == null || bVar.f439715d.isRecycled()) {
            return;
        }
        o65.d dVar = new o65.d();
        Bitmap bitmap = bVar.f439715d;
        kotlin.jvm.internal.o.f(bitmap, "bitmap");
        dVar.b(bitmap);
        b0 b0Var = this.f209789a;
        int iB = is4.a.B(b0Var.f209769e);
        int iK = is4.a.k(b0Var.f209769e);
        dVar.f316905b = iB;
        dVar.f316906c = iK;
        dVar.f316908e.f316957b.d();
        dVar.a(new i(this.f209790b));
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}

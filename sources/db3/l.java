package db3;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes4.dex */
public final class l implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f209793a;

    public l(ImageView imageView) {
        this.f209793a = imageView;
    }

    @Override // xu0.h
    public void a(String url, View view, yu0.b bVar) {
        Bitmap bitmapS;
        kotlin.jvm.internal.o.g(url, "url");
        if ((bVar != null ? bVar.f439715d : null) == null || bVar.f439715d.isRecycled() || (bitmapS = com.tencent.mm.sdk.platformtools.x.S(bVar.f439715d, 10)) == null) {
            return;
        }
        ah0.v.V(new k(this.f209793a, bitmapS));
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}

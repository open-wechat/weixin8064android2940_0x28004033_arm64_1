package mj0;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class d extends m {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f305574b;

    public d(n nVar) {
        super(nVar);
        this.f305574b = true;
    }

    @Override // mj0.f
    public int c() {
        return this.f305578a.f305594c;
    }

    @Override // mj0.f
    public void d(n nVar, fj0.h hVar) {
        if (nVar == null || hVar == null) {
            m2.s("MicroMsg.Loader.ImageViewShowTarget", "[ViewShowTarget] should show default view or options is null.", null);
            return;
        }
        ImageView imageView = (ImageView) nVar.b();
        if (imageView != null && this.f305574b) {
            Drawable drawable = hVar.f229644t;
            int i16 = hVar.f229642r;
            if (!(i16 > 0 || drawable != null)) {
                imageView.setImageBitmap(null);
            } else if (i16 == 0) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setImageResource(i16);
            }
        }
    }

    @Override // mj0.f
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean b(Bitmap bitmap, n nVar) {
        ImageView imageView = (ImageView) nVar.b();
        Object obj = nVar.f305593b.f356742a;
        if (imageView == null) {
            m2.e("MicroMsg.Loader.ImageViewShowTarget", "[onResourceReadyUI]  imageView is null", null);
            return true;
        }
        imageView.setImageMatrix(null);
        if (obj instanceof sj0.d) {
            imageView.addOnLayoutChangeListener(new c(this, obj, imageView));
        }
        imageView.setImageBitmap(bitmap);
        return true;
    }

    public d(n nVar, boolean z16) {
        super(nVar);
        this.f305574b = true;
        this.f305574b = z16;
    }
}

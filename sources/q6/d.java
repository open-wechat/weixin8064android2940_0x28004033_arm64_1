package q6;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import coil.size.Size;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import pl5.i0;

/* loaded from: classes12.dex */
public final class d implements g {

    /* renamed from: a, reason: collision with root package name */
    public final o6.h f333438a;

    public d(o6.h drawableDecoder) {
        o.g(drawableDecoder, "drawableDecoder");
        this.f333438a = drawableDecoder;
    }

    @Override // q6.g
    public boolean a(Object obj) {
        Drawable data = (Drawable) obj;
        o.g(data, "data");
        return true;
    }

    @Override // q6.g
    public Object b(l6.a aVar, Object obj, Size size, o6.k kVar, Continuation continuation) {
        Drawable bitmapDrawable = (Drawable) obj;
        i0 i0Var = z6.d.f442014a;
        o.g(bitmapDrawable, "<this>");
        boolean z16 = (bitmapDrawable instanceof o5.d) || (bitmapDrawable instanceof VectorDrawable);
        if (z16) {
            Bitmap bitmapA = this.f333438a.a(bitmapDrawable, kVar.f316775b, size, kVar.f316777d, kVar.f316778e);
            Resources resources = kVar.f316774a.getResources();
            o.f(resources, "context.resources");
            bitmapDrawable = new BitmapDrawable(resources, bitmapA);
        }
        return new e(bitmapDrawable, z16, o6.d.MEMORY);
    }

    @Override // q6.g
    public String c(Object obj) {
        Drawable data = (Drawable) obj;
        o.g(data, "data");
        return null;
    }
}

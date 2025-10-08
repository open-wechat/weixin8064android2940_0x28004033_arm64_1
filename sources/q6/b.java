package q6;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import coil.size.Size;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b implements g {
    @Override // q6.g
    public boolean a(Object obj) {
        Bitmap data = (Bitmap) obj;
        o.g(data, "data");
        return true;
    }

    @Override // q6.g
    public Object b(l6.a aVar, Object obj, Size size, o6.k kVar, Continuation continuation) {
        Resources resources = kVar.f316774a.getResources();
        o.f(resources, "context.resources");
        return new e(new BitmapDrawable(resources, (Bitmap) obj), false, o6.d.MEMORY);
    }

    @Override // q6.g
    public String c(Object obj) {
        Bitmap data = (Bitmap) obj;
        o.g(data, "data");
        return null;
    }
}

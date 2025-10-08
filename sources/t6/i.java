package t6;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes12.dex */
public final class i extends b0 {

    /* renamed from: a, reason: collision with root package name */
    public final l6.c f361689a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l6.c referenceCounter) {
        super(null);
        kotlin.jvm.internal.o.g(referenceCounter, "referenceCounter");
        this.f361689a = referenceCounter;
    }

    @Override // t6.b0
    public Object e(v6.q qVar, Continuation continuation) {
        Drawable drawableA = qVar.a();
        BitmapDrawable bitmapDrawable = drawableA instanceof BitmapDrawable ? (BitmapDrawable) drawableA : null;
        Bitmap bitmap = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
        if (bitmap != null) {
            this.f361689a.a(bitmap, false);
        }
        return f0.f319900a;
    }
}

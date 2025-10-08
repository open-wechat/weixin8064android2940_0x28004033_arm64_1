package w6;

import android.content.Context;
import android.util.DisplayMetrics;
import coil.size.PixelSize;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a implements h {

    /* renamed from: c, reason: collision with root package name */
    public final Context f389091c;

    public a(Context context) {
        o.g(context, "context");
        this.f389091c = context;
    }

    @Override // w6.h
    public Object a(Continuation continuation) {
        DisplayMetrics displayMetrics = this.f389091c.getResources().getDisplayMetrics();
        return new PixelSize(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                if (o.b(this.f389091c, ((a) obj).f389091c)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f389091c.hashCode();
    }

    public String toString() {
        return "DisplaySizeResolver(context=" + this.f389091c + ')';
    }
}

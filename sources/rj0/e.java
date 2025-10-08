package rj0;

import android.graphics.Bitmap;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public int f346456a;

    /* renamed from: b, reason: collision with root package name */
    public Object f346457b;

    public e(int i16, int i17, Object obj) {
        this.f346456a = i17;
        this.f346457b = obj;
    }

    public final boolean a() {
        Object obj = this.f346457b;
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Bitmap)) {
            return true;
        }
        o.e(obj, "null cannot be cast to non-null type android.graphics.Bitmap");
        return !((Bitmap) obj).isRecycled();
    }
}

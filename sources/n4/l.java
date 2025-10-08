package n4;

import android.view.View;

/* loaded from: classes15.dex */
public final class l extends q {
    public l(String str) {
        super(str, null);
    }

    @Override // n4.s
    public float a(Object obj) {
        return ((View) obj).getRotationX();
    }

    @Override // n4.s
    public void b(Object obj, float f16) {
        ((View) obj).setRotationX(f16);
    }
}

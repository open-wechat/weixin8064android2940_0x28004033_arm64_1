package n4;

import android.view.View;

/* loaded from: classes7.dex */
public final class k extends q {
    public k(String str) {
        super(str, null);
    }

    @Override // n4.s
    public float a(Object obj) {
        return ((View) obj).getRotation();
    }

    @Override // n4.s
    public void b(Object obj, float f16) {
        ((View) obj).setRotation(f16);
    }
}

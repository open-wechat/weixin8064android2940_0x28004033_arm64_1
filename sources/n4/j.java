package n4;

import android.view.View;

/* loaded from: classes15.dex */
public final class j extends q {
    public j(String str) {
        super(str, null);
    }

    @Override // n4.s
    public float a(Object obj) {
        return ((View) obj).getScaleY();
    }

    @Override // n4.s
    public void b(Object obj, float f16) {
        ((View) obj).setScaleY(f16);
    }
}

package hw4;

import android.view.View;
import kotlin.jvm.internal.o;
import n4.s;

/* loaded from: classes3.dex */
public final class f extends s {
    public f() {
        super("scale");
    }

    @Override // n4.s
    public float a(Object obj) {
        View view = (View) obj;
        o.g(view, "view");
        return view.getScaleX();
    }

    @Override // n4.s
    public void b(Object obj, float f16) {
        View view = (View) obj;
        o.g(view, "view");
        view.setScaleX(f16);
        view.setScaleY(f16);
    }
}

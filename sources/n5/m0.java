package n5;

import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class m0 extends s0 {
    public m0() {
        super(null);
    }

    @Override // n5.r0
    public float b(ViewGroup viewGroup, View view) {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        return g4.y0.d(viewGroup) == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
    }
}

package n5;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes12.dex */
public final class l0 extends s0 {
    public l0() {
        super(null);
    }

    @Override // n5.r0
    public float b(ViewGroup viewGroup, View view) {
        return view.getTranslationX() - viewGroup.getWidth();
    }
}

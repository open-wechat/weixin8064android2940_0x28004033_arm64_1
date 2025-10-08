package n5;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes12.dex */
public final class o0 extends s0 {
    public o0() {
        super(null);
    }

    @Override // n5.r0
    public float b(ViewGroup viewGroup, View view) {
        return view.getTranslationX() + viewGroup.getWidth();
    }
}

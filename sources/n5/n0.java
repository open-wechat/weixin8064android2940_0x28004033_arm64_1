package n5;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes12.dex */
public final class n0 extends t0 {
    public n0() {
        super(null);
    }

    @Override // n5.r0
    public float a(ViewGroup viewGroup, View view) {
        return view.getTranslationY() - viewGroup.getHeight();
    }
}

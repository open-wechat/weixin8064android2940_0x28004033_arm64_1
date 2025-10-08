package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes12.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        c0();
    }

    public final void c0() {
        b0(1);
        Y(new Fade(2));
        Y(new ChangeBounds());
        Y(new Fade(1));
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c0();
    }
}

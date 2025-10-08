package fd2;

import androidx.transition.ChangeBounds;
import androidx.transition.Fade;
import androidx.transition.TransitionSet;
import n5.d1;

/* loaded from: classes3.dex */
public final class e extends TransitionSet {
    public e(d1 d1Var) {
        b0(0);
        Y(new ChangeBounds());
        Y(new Fade(1));
        Y(new c());
        Y(new w());
        Y(new a0());
        Y(new x());
        if (d1Var != null) {
            U(d1Var);
        }
    }
}

package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;

/* loaded from: classes12.dex */
public class w2 extends Transition.EpicenterCallback {

    /* renamed from: a */
    public final /* synthetic */ Rect f7184a;

    public w2(x2 x2Var, Rect rect) {
        this.f7184a = rect;
    }

    @Override // android.transition.Transition.EpicenterCallback
    public Rect onGetEpicenter(Transition transition) {
        Rect rect = this.f7184a;
        if (rect == null || rect.isEmpty()) {
            return null;
        }
        return rect;
    }
}

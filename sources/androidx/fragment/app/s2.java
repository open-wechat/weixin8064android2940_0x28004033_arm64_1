package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;

/* loaded from: classes12.dex */
public class s2 extends Transition.EpicenterCallback {

    /* renamed from: a */
    public final /* synthetic */ Rect f7149a;

    public s2(x2 x2Var, Rect rect) {
        this.f7149a = rect;
    }

    @Override // android.transition.Transition.EpicenterCallback
    public Rect onGetEpicenter(Transition transition) {
        return this.f7149a;
    }
}

package y6;

import coil.target.ImageViewTarget;
import kotlin.coroutines.Continuation;
import oh5.f0;
import v6.l;
import v6.q;

/* loaded from: classes12.dex */
public final class d implements e {

    /* renamed from: b, reason: collision with root package name */
    public static final d f430137b = new d();

    @Override // y6.e
    public Object a(f fVar, l lVar, Continuation continuation) {
        if (lVar instanceof q) {
            ((ImageViewTarget) fVar).a(((q) lVar).f379214a);
        } else if (lVar instanceof v6.f) {
            ((ImageViewTarget) fVar).d(lVar.a());
        }
        return f0.f319900a;
    }

    public String toString() {
        return "coil.transition.NoneTransition";
    }
}

package tb4;

import android.view.MotionEvent;

/* loaded from: classes13.dex */
public final class k2 implements gk.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l2 f363167a;

    public k2(l2 l2Var) {
        this.f363167a = l2Var;
    }

    @Override // gk.f
    public final boolean a(MotionEvent motionEvent) {
        kotlin.jvm.internal.o.d(motionEvent);
        l2.z(this.f363167a, motionEvent);
        return false;
    }
}

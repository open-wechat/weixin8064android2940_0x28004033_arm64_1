package pi3;

import android.view.MotionEvent;

/* loaded from: classes3.dex */
public final class a2 implements gk.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q2 f327531a;

    public a2(q2 q2Var) {
        this.f327531a = q2Var;
    }

    @Override // gk.f
    public final boolean a(MotionEvent motionEvent) {
        kotlin.jvm.internal.o.d(motionEvent);
        q2.z(this.f327531a, motionEvent);
        return false;
    }
}

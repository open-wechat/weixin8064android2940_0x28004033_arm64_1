package ki3;

import android.view.MotionEvent;

/* loaded from: classes3.dex */
public final class l0 implements gk.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f290119a;

    public l0(p0 p0Var) {
        this.f290119a = p0Var;
    }

    @Override // gk.f
    public final boolean a(MotionEvent motionEvent) {
        kotlin.jvm.internal.o.d(motionEvent);
        p0.a(this.f290119a, motionEvent);
        return false;
    }
}

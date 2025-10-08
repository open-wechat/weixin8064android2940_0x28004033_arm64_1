package androidx.compose.ui.platform;

import android.view.Choreographer;

/* loaded from: classes8.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f6280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Choreographer.FrameCallback f6281e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(i1 i1Var, Choreographer.FrameCallback frameCallback) {
        super(1);
        this.f6280d = i1Var;
        this.f6281e = frameCallback;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i1 i1Var = this.f6280d;
        Choreographer.FrameCallback callback = this.f6281e;
        i1Var.getClass();
        kotlin.jvm.internal.o.g(callback, "callback");
        synchronized (i1Var.f6266g) {
            i1Var.f6268i.remove(callback);
        }
        return oh5.f0.f319900a;
    }
}

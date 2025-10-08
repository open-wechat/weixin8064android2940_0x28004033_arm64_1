package j1;

import android.view.Choreographer;

/* loaded from: classes12.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Choreographer.FrameCallback f275780d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(Choreographer.FrameCallback frameCallback) {
        super(1);
        this.f275780d = frameCallback;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        t1.f275796e.removeFrameCallback(this.f275780d);
        return oh5.f0.f319900a;
    }
}

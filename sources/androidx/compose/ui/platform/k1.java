package androidx.compose.ui.platform;

import android.view.Choreographer;

/* loaded from: classes12.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f6287d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Choreographer.FrameCallback f6288e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(m1 m1Var, Choreographer.FrameCallback frameCallback) {
        super(1);
        this.f6287d = m1Var;
        this.f6288e = frameCallback;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f6287d.f6315d.removeFrameCallback(this.f6288e);
        return oh5.f0.f319900a;
    }
}

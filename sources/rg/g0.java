package rg;

import android.view.Choreographer;

/* loaded from: classes10.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h0 f345284d;

    /* renamed from: e */
    public final /* synthetic */ Choreographer.FrameData f345285e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h0 h0Var, Choreographer.FrameData frameData) {
        super(0);
        this.f345284d = h0Var;
        this.f345285e = frameData;
    }

    @Override // di5.a
    public Object invoke() {
        this.f345284d.f345303a.onVsync(this.f345285e);
        return oh5.f0.f319900a;
    }
}

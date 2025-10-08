package vd4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f381151d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(c0 c0Var) {
        super(0);
        this.f381151d = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.PboSurfaceRender", "start set pauseRender", null);
        c0 c0Var = this.f381151d;
        c0Var.f380990h = true;
        c0Var.f380993k = false;
        return oh5.f0.f319900a;
    }
}

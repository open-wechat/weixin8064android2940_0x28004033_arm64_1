package tw2;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f367485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Surface f367486e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(m0 m0Var, Surface surface) {
        super(0);
        this.f367485d = m0Var;
        this.f367486e = surface;
    }

    @Override // di5.a
    public Object invoke() {
        Surface surface = null;
        m0 m0Var = this.f367485d;
        Surface surface2 = this.f367486e;
        if (surface2 != null) {
            m0.a(m0Var);
            if (surface2.isValid()) {
                m0Var.f367505n = um0.i.f374260a.i(m0Var.c().f374256a, surface2);
            } else {
                m2.s("MicroMsg.GameLiveRenderManager", "outputSurface is invalid, ignore!", null);
                m0Var.f367505n = null;
            }
            surface = surface2;
        } else {
            m0.a(m0Var);
            m0Var.f367505n = null;
        }
        m0Var.f367509r = surface;
        return oh5.f0.f319900a;
    }
}

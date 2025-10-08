package xm2;

import com.tencent.mm.plugin.xlabeffect.XEffectConfig;

/* loaded from: classes13.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xi3.b f424807d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ XEffectConfig f424808e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(xi3.b bVar, XEffectConfig xEffectConfig) {
        super(0);
        this.f424807d = bVar;
        this.f424808e = xEffectConfig;
    }

    @Override // di5.a
    public Object invoke() {
        xi3.b bVar = this.f424807d;
        if (bVar != null) {
            XEffectConfig it = this.f424808e;
            kotlin.jvm.internal.o.f(it, "$it");
            bVar.f424028x = it;
            wm4.k4 k4Var = bVar.f424026v;
            if (k4Var != null) {
                k4Var.G(it);
            }
        }
        return oh5.f0.f319900a;
    }
}

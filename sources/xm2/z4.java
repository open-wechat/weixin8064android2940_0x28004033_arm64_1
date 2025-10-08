package xm2;

import com.tencent.mm.plugin.xlabeffect.XEffectConfig;

/* loaded from: classes13.dex */
public final class z4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xi3.b f425317d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f425318e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(xi3.b bVar, boolean z16) {
        super(0);
        this.f425317d = bVar;
        this.f425318e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        wm4.k4 k4Var;
        xi3.b bVar = this.f425317d;
        if (bVar != null && (k4Var = bVar.f424026v) != null && !this.f425318e) {
            k4Var.G(new XEffectConfig());
        }
        return oh5.f0.f319900a;
    }
}

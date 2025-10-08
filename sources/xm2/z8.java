package xm2;

import com.tencent.mm.xeffect.effect.EffectManager;

/* loaded from: classes10.dex */
public final class z8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gk3.c f425327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EffectManager f425328e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(gk3.c cVar, EffectManager effectManager) {
        super(0);
        this.f425327d = cVar;
        this.f425328e = effectManager;
    }

    @Override // di5.a
    public Object invoke() {
        ((gk3.f) this.f425327d).a();
        this.f425328e.k();
        return oh5.f0.f319900a;
    }
}

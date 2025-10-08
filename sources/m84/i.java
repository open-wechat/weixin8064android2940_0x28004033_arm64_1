package m84;

import gf5.kc0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kc0 f303572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f303573e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(kc0 kc0Var, l lVar) {
        super(0);
        this.f303572d = kc0Var;
        this.f303573e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f303572d == kc0.Playing) {
            this.f303573e.z2(false);
        }
        return f0.f319900a;
    }
}

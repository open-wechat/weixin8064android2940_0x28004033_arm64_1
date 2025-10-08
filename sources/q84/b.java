package q84;

import gf5.kc0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kc0 f333693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f333694e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(kc0 kc0Var, e eVar) {
        super(0);
        this.f333693d = kc0Var;
        this.f333694e = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f333693d == kc0.Playing) {
            this.f333694e.z2(false);
        }
        return f0.f319900a;
    }
}

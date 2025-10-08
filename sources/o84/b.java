package o84;

import gf5.kc0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kc0 f317325d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f317326e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(kc0 kc0Var, e eVar) {
        super(0);
        this.f317325d = kc0Var;
        this.f317326e = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f317325d == kc0.Playing) {
            this.f317326e.z2(false);
        }
        return f0.f319900a;
    }
}

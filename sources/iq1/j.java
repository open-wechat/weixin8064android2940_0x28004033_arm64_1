package iq1;

import kotlin.jvm.internal.q;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.q3;
import kotlinx.coroutines.y0;

/* loaded from: classes9.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f272013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f272014e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(q2 q2Var, o0 o0Var) {
        super(0);
        this.f272013d = q2Var;
        this.f272014e = o0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return y0.a(new q3(this.f272013d).plus(this.f272014e));
    }
}

package a1;

import j1.d5;
import j1.u2;
import java.util.List;

/* loaded from: classes12.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f335d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f336e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(d5 d5Var, u2 u2Var) {
        super(0);
        this.f335d = d5Var;
        this.f336e = u2Var;
    }

    @Override // di5.a
    public Object invoke() {
        y0 y0Var = new y0();
        ((di5.l) this.f335d.getValue()).invoke(y0Var);
        androidx.compose.foundation.lazy.layout.d dVar = y0Var.f338b;
        List list = y0Var.f339c;
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        return new a0(dVar, list, (ji5.k) this.f336e.getValue());
    }
}

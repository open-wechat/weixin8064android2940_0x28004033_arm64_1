package g1;

import android.os.Build;
import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.f3;
import j1.u2;
import w0.h2;
import w0.i2;
import w0.j2;
import w0.w2;
import w0.x1;

/* loaded from: classes12.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3.f f234835d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f234836e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(i3.f fVar, u2 u2Var) {
        super(1);
        this.f234835d = fVar;
        this.f234836e = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v1.t tVarB;
        di5.a center = (di5.a) obj;
        kotlin.jvm.internal.o.g(center, "center");
        v1.p pVar = v1.p.f377778d;
        j2 style = j2.f387943d;
        e1 e1Var = new e1(center);
        f1 f1Var = new f1(this.f234835d, this.f234836e);
        u2.n0 n0Var = i2.f387932a;
        x1 x1Var = x1.f388087d;
        kotlin.jvm.internal.o.g(style, "style");
        e3 e3Var = e3.f6234d;
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 28) {
            if (!(i16 >= 28)) {
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
            }
            tVarB = v1.m.b(pVar, null, new h2(e1Var, x1Var, Float.NaN, f1Var, i16 == 28 ? w0.u2.f388064a : w2.f388083a, style), 1, null);
        } else {
            tVarB = pVar;
        }
        return f3.a(pVar, e3Var, tVarB);
    }
}

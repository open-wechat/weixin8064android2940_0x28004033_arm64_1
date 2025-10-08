package om2;

import kotlin.jvm.internal.e0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e0 f321012d;

    /* renamed from: e */
    public final /* synthetic */ x f321013e;

    /* renamed from: f */
    public final /* synthetic */ int f321014f;

    /* renamed from: g */
    public final /* synthetic */ int f321015g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(e0 e0Var, x xVar, int i16, int i17) {
        super(1);
        this.f321012d = e0Var;
        this.f321013e = xVar;
        this.f321014f = i16;
        this.f321015g = i17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        e0 e0Var = this.f321012d;
        if (fFloatValue - e0Var.f292774d > 0.1f) {
            this.f321013e.k(fFloatValue, this.f321014f, this.f321015g);
            e0Var.f292774d = fFloatValue;
        }
        return f0.f319900a;
    }
}

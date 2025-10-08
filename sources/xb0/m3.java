package xb0;

import dz0.w6;
import pp2.f5;

/* loaded from: classes3.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f422095d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.c0 f422096e;

    /* renamed from: f */
    public final /* synthetic */ yb0.n3 f422097f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, yb0.n3 n3Var) {
        super(1);
        this.f422095d = c0Var;
        this.f422096e = c0Var2;
        this.f422097f = n3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        kotlin.jvm.internal.c0 c0Var = this.f422095d;
        if (!zBooleanValue) {
            c0Var.f292771d = true;
        }
        if (!this.f422096e.f292771d && c0Var.f292771d) {
            ((w6) ((f5) bv4.n0.c(f5.class))).zf(zBooleanValue, this.f422097f.f433552a.hashCode(), false);
        }
        return oh5.f0.f319900a;
    }
}

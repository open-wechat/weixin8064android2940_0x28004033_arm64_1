package vi4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f382856d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(m0 m0Var) {
        super(0);
        this.f382856d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar;
        m0 m0Var = this.f382856d;
        if (m0Var.f382870p.f7280c.a(androidx.lifecycle.n.STARTED)) {
            vk4.g0 g0Var = m0Var.f382875u;
            int i16 = g0Var.f384001c;
            androidx.lifecycle.j0 j0Var = m0Var.f382876v;
            if (i16 == 2) {
                j0Var.postValue(y.f382926h);
            } else {
                double d16 = g0Var.f384000b;
                if (0.7d <= d16 && d16 <= 1.0d) {
                    yVar = y.f382923e;
                } else {
                    if (0.2d <= d16 && d16 <= 0.7d) {
                        yVar = y.f382925g;
                    } else {
                        yVar = 0.0d <= d16 && d16 <= 0.2d ? y.f382924f : y.f382922d;
                    }
                }
                j0Var.postValue(yVar);
            }
        } else {
            m2.s(m0Var.f382862e, "pageLogic is inActive!", null);
        }
        return oh5.f0.f319900a;
    }
}

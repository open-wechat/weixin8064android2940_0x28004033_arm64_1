package hr0;

import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import js0.h5;
import js0.m7;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c0 f264476d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(c0 c0Var) {
        super(1);
        this.f264476d = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
            MJBeautyAdjustmentDesc beautyDesc = this.f264476d.f264416g.S;
            m7 m7Var = (m7) l0Var;
            m7Var.getClass();
            kotlin.jvm.internal.o.g(beautyDesc, "beautyDesc");
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new h5(m7Var, beautyDesc, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}

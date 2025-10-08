package bb3;

import com.tencent.mm.plugin.mv.ui.uic.s6;
import com.tencent.mm.plugin.mv.ui.uic.t6;

/* loaded from: classes9.dex */
public final /* synthetic */ class f extends kotlin.jvm.internal.m implements di5.p {
    public f(Object obj) {
        super(2, obj, t6.class, "onVideoProgressUpdate", "onVideoProgressUpdate(JJ)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        t6 t6Var = (t6) this.receiver;
        t6Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).B(new s6(t6Var, jLongValue, jLongValue2));
        return oh5.f0.f319900a;
    }
}

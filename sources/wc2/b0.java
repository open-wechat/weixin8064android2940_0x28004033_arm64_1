package wc2;

import com.tencent.mm.R;
import oh5.f0;
import wq4.kf1;
import wq4.q02;

/* loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f390456d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(e0 e0Var) {
        super(1);
        this.f390456d = e0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kf1 kf1Var;
        long jLongValue = ((Number) obj).longValue();
        e0 e0Var = this.f390456d;
        q02 q02Var = e0Var.f390470i;
        if (q02Var != null && (kf1Var = (kf1) q02Var.getCustom(2)) != null) {
            kf1Var.set(1, Long.valueOf(jLongValue));
            e0Var.f390469h.setText(e0Var.f390462a.getResources().getString(R.string.ebm, Long.valueOf(jLongValue)));
            ((uc2.r) e0Var.f390463b).t1(kf1Var, false);
            e0Var.f390465d.invoke();
        }
        return f0.f319900a;
    }
}

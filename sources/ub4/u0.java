package ub4;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g1 f371984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(g1 g1Var) {
        super(0);
        this.f371984d = g1Var;
    }

    @Override // di5.a
    public Object invoke() {
        g1 g1Var = this.f371984d;
        LinearLayout linearLayout = (LinearLayout) g1Var.findViewById(R.id.dfp);
        g1Var.setOnClickListener(t0.f371981d);
        return linearLayout;
    }
}

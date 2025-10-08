package wd2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.dl0;

/* loaded from: classes3.dex */
public final class v5 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ z5 f391131d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(z5 z5Var) {
        super(4);
        this.f391131d = z5Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        View child = (View) obj2;
        ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(child, "child");
        z5 z5Var = this.f391131d;
        dl0 dl0Var = z5Var.f391213h;
        if (dl0Var != null) {
            dl0Var.e();
        }
        com.tencent.mm.plugin.finder.live.viewmodel.d3 d3Var = (com.tencent.mm.plugin.finder.live.viewmodel.d3) ph5.n0.Y(z5Var.f391211f.f110641d, iIntValue);
        dl0 dl0Var2 = d3Var != null ? d3Var.f110572b : null;
        z5Var.f391213h = dl0Var2;
        if (dl0Var2 != null) {
            dl0Var2.a();
        }
        return oh5.f0.f319900a;
    }
}

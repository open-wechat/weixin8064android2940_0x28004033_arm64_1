package wd2;

import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(x3 x3Var) {
        super(1);
        this.f390949d = x3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        x3 x3Var = this.f390949d;
        com.tencent.mm.sdk.platformtools.m2.j(x3Var.f391145d, "#showChargeSheet choose wecoin:" + iIntValue, null);
        RelativeLayout relativeLayout = (RelativeLayout) ((oh5.n) x3Var.Q).getValue();
        kotlin.jvm.internal.o.f(relativeLayout, "access$getPreSaleValueLayout(...)");
        relativeLayout.postDelayed(new k0(x3Var, relativeLayout), 50L);
        x3Var.f391174u1 = iIntValue;
        ((WeImageView) ((oh5.n) x3Var.P).getValue()).setVisibility(x3Var.f391174u1 > 0 ? 0 : 8);
        ((TextView) ((oh5.n) x3Var.R).getValue()).setText(String.valueOf(x3Var.f391174u1));
        return oh5.f0.f319900a;
    }
}

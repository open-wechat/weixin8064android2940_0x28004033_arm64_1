package t42;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundCornerLinearLayout;

/* loaded from: classes2.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j3 f360964e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f360965f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RoundCornerLinearLayout f360966g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(c75.s0 s0Var, j3 j3Var, y42.l0 l0Var, RoundCornerLinearLayout roundCornerLinearLayout) {
        super(1);
        this.f360963d = s0Var;
        this.f360964e = j3Var;
        this.f360965f = l0Var;
        this.f360966g = roundCornerLinearLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        float dimensionPixelSize = this.f360963d.f20431e.getResources().getDimensionPixelSize(R.dimen.f36550dv);
        this.f360964e.getClass();
        y42.l0 l0Var = this.f360965f;
        boolean z16 = l0Var != null && l0Var.f429628r == 2;
        RoundCornerLinearLayout roundCornerLinearLayout = this.f360966g;
        if (z16) {
            roundCornerLinearLayout.c(dimensionPixelSize, 0.0f, dimensionPixelSize, 0.0f);
        } else {
            roundCornerLinearLayout.setRadius(dimensionPixelSize);
        }
        roundCornerLinearLayout.setBackgroundColor(iIntValue);
        return oh5.f0.f319900a;
    }
}

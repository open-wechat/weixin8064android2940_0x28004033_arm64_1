package b92;

import android.widget.TextView;

/* loaded from: classes3.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f13345e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f13346f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(int i16, c1 c1Var, int i17) {
        super(0);
        this.f13344d = i16;
        this.f13345e = c1Var;
        this.f13346f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f13344d;
        boolean z16 = i16 < 85 && 70 <= i16;
        int i17 = this.f13346f;
        c1 c1Var = this.f13345e;
        if (z16) {
            c1Var.f13250v = 0;
            c1.g(c1Var, o0.f13339d, i17);
        } else if (i16 >= 85) {
            int i18 = c1Var.f13250v + 1;
            c1Var.f13250v = i18;
            TextView textView = c1Var.f13238j;
            if (i18 > 1) {
                textView.setText("x" + i18);
                textView.setVisibility(0);
                textView.setScaleX(0.2f);
                textView.setScaleY(0.2f);
                textView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(240L).start();
            } else {
                textView.setText("");
                textView.setVisibility(8);
            }
            c1.g(c1Var, o0.f13340e, i17);
        } else {
            c1Var.f13250v = 0;
        }
        return oh5.f0.f319900a;
    }
}

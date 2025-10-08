package vi3;

import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public final class f3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y3 f382537d;

    /* renamed from: e */
    public final /* synthetic */ int f382538e;

    /* renamed from: f */
    public final /* synthetic */ int f382539f;

    public f3(y3 y3Var, int i16, int i17) {
        this.f382537d = y3Var;
        this.f382538e = i16;
        this.f382539f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y3 y3Var = this.f382537d;
        ViewGroup.LayoutParams layoutParams = y3Var.g().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        int i16 = y3Var.f382780g;
        int i17 = this.f382539f;
        int i18 = this.f382538e;
        if (i16 == 1) {
            layoutParams2.removeRule(13);
            layoutParams2.addRule(14);
            layoutParams2.addRule(10);
            layoutParams2.topMargin = i18 + ((i17 - y3Var.g().getHeight()) / 2);
            y3Var.g().setLayoutParams(layoutParams2);
            return;
        }
        if (i16 == 2) {
            layoutParams2.addRule(13);
            layoutParams2.removeRule(14);
            layoutParams2.removeRule(10);
            y3Var.g().setLayoutParams(layoutParams2);
            return;
        }
        if (i16 != 3) {
            return;
        }
        layoutParams2.removeRule(13);
        layoutParams2.removeRule(14);
        layoutParams2.addRule(12);
        layoutParams2.topMargin = i18 + ((i17 - y3Var.g().getHeight()) / 2);
        y3Var.g().setLayoutParams(layoutParams2);
    }
}

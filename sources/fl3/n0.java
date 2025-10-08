package fl3;

import android.widget.TextView;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDBSelectDemoUI;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerDBSelectDemoUI f231433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f231434e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f231435f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(RepairerDBSelectDemoUI repairerDBSelectDemoUI, kotlin.jvm.internal.g0 g0Var, StringBuilder sb6) {
        super(0);
        this.f231433d = repairerDBSelectDemoUI;
        this.f231434e = g0Var;
        this.f231435f = sb6;
    }

    @Override // di5.a
    public Object invoke() {
        RepairerDBSelectDemoUI repairerDBSelectDemoUI = this.f231433d;
        TextView textView = repairerDBSelectDemoUI.g;
        if (textView != null) {
            textView.setText("Cost: " + this.f231434e.f292780d + " ms");
        }
        TextView textView2 = repairerDBSelectDemoUI.f;
        if (textView2 != null) {
            textView2.setText(this.f231435f);
        }
        return oh5.f0.f319900a;
    }
}

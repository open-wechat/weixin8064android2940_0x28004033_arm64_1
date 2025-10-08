package q52;

import android.widget.Button;
import android.widget.CompoundButton;

/* loaded from: classes6.dex */
public final class m0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ u0 f333237a;

    /* renamed from: b */
    public final /* synthetic */ Button f333238b;

    public m0(u0 u0Var, Button button) {
        this.f333237a = u0Var;
        this.f333238b = button;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        u0 u0Var = this.f333237a;
        if (z16) {
            u0Var.f333295n = true;
            u0Var.f333296o = true;
        } else {
            u0Var.f333295n = false;
            u0Var.f333296o = false;
        }
        this.f333238b.setEnabled(z16);
    }
}

package com.tencent.mm.plugin.profile.half_screen;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.tools.z3;

/* loaded from: classes.dex */
public final class f extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public z3 f144675d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        z3 z3Var = this.f144675d;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        z3 z3Var = this.f144675d;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        z3 z3Var = this.f144675d;
        if (z3Var != null) {
            z3Var.e();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        z3 z3Var;
        super.onWindowFocusChanged(z16);
        if (!z16 || (z3Var = this.f144675d) == null) {
            return;
        }
        z3Var.e();
    }
}

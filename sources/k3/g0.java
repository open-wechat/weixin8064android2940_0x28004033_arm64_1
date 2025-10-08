package k3;

import android.view.View;

/* loaded from: classes12.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h0 f285876d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h0 h0Var) {
        super(0);
        this.f285876d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = this.f285876d;
        View typedView$ui_release = h0Var.getTypedView$ui_release();
        if (typedView$ui_release != null) {
            h0Var.getUpdateBlock().invoke(typedView$ui_release);
        }
        return oh5.f0.f319900a;
    }
}

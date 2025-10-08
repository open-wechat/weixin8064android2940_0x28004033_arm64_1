package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class i extends l0.e0 {

    /* renamed from: m */
    public final /* synthetic */ q f5464m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(q qVar, Context context, l0.o0 o0Var, View view) {
        super(context, o0Var, view, false, R.attr.a_);
        this.f5464m = qVar;
        if (!((o0Var.G.D & 32) == 32)) {
            View view2 = qVar.f5530p;
            this.f294873f = view2 == null ? (View) qVar.f294863n : view2;
        }
        o oVar = qVar.E;
        this.f294876i = oVar;
        l0.c0 c0Var = this.f294877j;
        if (c0Var != null) {
            c0Var.g(oVar);
        }
    }

    @Override // l0.e0
    public void c() {
        q qVar = this.f5464m;
        qVar.B = null;
        qVar.F = 0;
        super.c();
    }
}

package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class n extends l0.e0 {

    /* renamed from: m */
    public final /* synthetic */ q f5514m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, Context context, l0.r rVar, View view, boolean z16) {
        super(context, rVar, view, z16, R.attr.a_);
        this.f5514m = qVar;
        this.f294874g = 8388613;
        o oVar = qVar.E;
        this.f294876i = oVar;
        l0.c0 c0Var = this.f294877j;
        if (c0Var != null) {
            c0Var.g(oVar);
        }
    }

    @Override // l0.e0
    public void c() {
        q qVar = this.f5514m;
        l0.r rVar = qVar.f294858f;
        if (rVar != null) {
            rVar.c(true);
        }
        qVar.A = null;
        super.c();
    }
}

package rn0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes4.dex */
public final class x implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f347545a;

    public x(Context context) {
        this.f347545a = context;
    }

    @Override // a65.a
    public Object call(Object obj) {
        r3 r3Var;
        e65.b bVarB = e65.u.b();
        r3 r3Var2 = e0.f347253a;
        if ((r3Var2 != null && r3Var2.isShowing()) && (r3Var = e0.f347253a) != null) {
            r3Var.dismiss();
        }
        Context context = this.f347545a;
        e0.f347253a = tw4.e1.P(context, context.getResources().getString(R.string.f46545yv), context.getResources().getString(R.string.f46576zq), true, true, new w(bVarB));
        e0.f347254b = true;
        return null;
    }
}

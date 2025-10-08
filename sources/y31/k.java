package y31;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.p5;
import wd1.g2;

/* loaded from: classes8.dex */
public final class k implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ j0 f428991a;

    /* renamed from: b */
    public final /* synthetic */ wd1.g1 f428992b;

    /* renamed from: c */
    public final /* synthetic */ p5 f428993c;

    public k(j0 j0Var, wd1.g1 g1Var, p5 p5Var) {
        this.f428991a = j0Var;
        this.f428992b = g1Var;
        this.f428993c = p5Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        this.f428991a.getClass();
        e65.b bVarB = e65.u.b();
        p5 p5Var = this.f428993c;
        String string = p5Var.getF139119d().getString(R.string.a3p);
        wd1.g1 g1Var = this.f428992b;
        g1Var.setMessage(string);
        g1Var.setOnCancelListener(new i0(bVarB));
        g2 dialogContainer = p5Var.getDialogContainer();
        if (dialogContainer != null) {
            dialogContainer.b(g1Var);
        }
        return new Object();
    }
}

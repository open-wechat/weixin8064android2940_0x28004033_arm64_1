package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import com.tencent.mm.plugin.appbrand.ui.ma;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes12.dex */
public class e0 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f86161d;

    public e0(p0 p0Var) {
        this.f86161d = p0Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        p0 p0Var;
        d4 d4Var;
        if (z16) {
            com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) this.f86161d.f86339o.get();
            p0 p0Var2 = this.f86161d;
            Map map = q1.f86370d;
            m.f86280a.d(p5Var, p0Var2);
        }
        p0 p0Var3 = this.f86161d;
        if (p0Var3.f86342r == null) {
            p0Var3.f86342r = p0Var3.n();
        }
        boolean z17 = false;
        if (z16) {
            p0Var3.B();
            if (p0Var3.f86338n.f237720u.booleanValue()) {
                com.tencent.mm.sdk.platformtools.x3.i(p0Var3.f86346v, 100L);
            }
        } else if (p0Var3.f86341q != null) {
            if (p0Var3.f86338n.T) {
                p0Var3.l(false);
                p0Var3.f86342r.f(p0Var3.f86341q);
                p0Var3.z(p0Var3.f86341q);
                p0Var3.f86341q.n();
                p0Var3.f86341q = null;
                ((HashSet) com.tencent.mm.plugin.appbrand.utils.s0.f85295a).remove(p0Var3);
            } else {
                if (p0Var3.f86337m == null) {
                    p0Var3.l(false);
                }
                p0Var3.f86341q.setFocusable(false);
                p0Var3.f86341q.setFocusableInTouchMode(false);
                p0Var3.f86342r.f(p0Var3.f86341q);
            }
        }
        if (z16 && (!this.f86161d.f86338n.T || ma.k(this.f86161d.f86341q))) {
            z17 = true;
        }
        if (!z17 || (d4Var = (p0Var = this.f86161d).f86341q) == null || p0Var.f86342r == null) {
            return;
        }
        d4Var.requestFocus();
        p0 p0Var4 = this.f86161d;
        p0Var4.f86342r.k(p0Var4.F);
        this.f86161d.f86342r.I();
    }
}

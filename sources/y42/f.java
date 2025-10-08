package y42;

import android.content.Context;
import android.view.View;
import java.io.IOException;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class f extends k {
    @Override // y42.k
    public void m() {
        l0 l0Var = this.f429587b;
        if (l0Var != null) {
            l0Var.f429634x = true;
            t2.f429717a.o0(l0Var);
        }
    }

    @Override // y42.k
    public void s(c75.s0 holder, View jumpView, l0 infoEx) throws JSONException, IOException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        t2 t2Var = t2.f429717a;
        int iJ = t2Var.j(0, infoEx.f429607a);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        t2.R(t2Var, context, infoEx, holder, iJ, false, false, 48, null);
    }

    @Override // y42.k
    public boolean u() {
        return true;
    }
}

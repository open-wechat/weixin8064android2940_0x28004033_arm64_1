package oa2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import gb2.x;
import kotlin.jvm.internal.o;
import v72.g0;
import wa2.m0;
import wa2.o0;

/* loaded from: classes3.dex */
public final class e extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    @Override // b75.c
    public void f() {
        super.f();
        this.f317503d.I();
    }

    @Override // oa2.b, b75.c
    public void g(int i16, View view) {
        o.g(view, "view");
        super.g(i16, view);
        if (view instanceof wa2.i) {
            ((wa2.i) view).l(be2.a.f14710q, b(i16));
        }
    }

    @Override // oa2.b
    public View h(l92.a data, int i16) {
        o.g(data, "data");
        o0 o0Var = this.f317503d;
        m0 m0Var = this.f317502c;
        Context context = this.f317501b;
        if (i16 == 1) {
            return new fb2.b(context, m0Var, o0Var);
        }
        if (i16 == 2) {
            return new fb2.c(context, m0Var, o0Var);
        }
        if (i16 != 3) {
            if (i16 == 4) {
                x xVar = new x(context, m0Var, o0Var);
                int iB = is4.a.b(xVar.getContext(), 24);
                g0 g0Var = xVar.f237130u;
                g0Var.f379723d.setTextSize(1, 12.0f);
                ViewGroup.LayoutParams layoutParams = g0Var.f379722c.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = iB;
                    layoutParams.height = iB;
                }
                return xVar;
            }
            if (i16 != 7) {
                return new View(context);
            }
        }
        return new fb2.a(context, m0Var, o0Var);
    }

    @Override // oa2.b
    public String l() {
        return "MicFocusRatioAdapter";
    }
}

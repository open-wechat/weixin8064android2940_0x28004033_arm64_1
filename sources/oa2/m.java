package oa2;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.o;
import wa2.m0;
import wa2.o0;

/* loaded from: classes3.dex */
public final class m extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, m0 pluginAbility, o0 service) {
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
            wa2.i iVar = (wa2.i) view;
            iVar.l(iVar instanceof hb2.o ? be2.a.f14705i : be2.a.f14708o, b(i16));
        }
    }

    @Override // oa2.b
    public View h(l92.a data, int i16) {
        o.g(data, "data");
        o0 o0Var = this.f317503d;
        m0 m0Var = this.f317502c;
        Context context = this.f317501b;
        if (i16 == 1) {
            return new hb2.g(context, m0Var, o0Var);
        }
        if (i16 == 2) {
            return new hb2.h(context, m0Var, o0Var);
        }
        if (i16 != 3) {
            if (i16 == 4) {
                return new hb2.o(context, m0Var, o0Var);
            }
            if (i16 != 7) {
                return new View(context);
            }
        }
        return new hb2.f(context, m0Var, o0Var);
    }

    @Override // oa2.b
    public String l() {
        return "MicNormalRatioAdapter";
    }
}

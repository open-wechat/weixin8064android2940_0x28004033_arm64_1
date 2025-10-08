package oa2;

import android.content.Context;
import android.view.View;
import gb2.u;
import kotlin.jvm.internal.o;
import wa2.m0;
import wa2.o0;

/* loaded from: classes3.dex */
public final class d extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, m0 pluginAbility, o0 service) {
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
            ((wa2.i) view).l(be2.a.f14702f, b(i16));
        }
    }

    @Override // oa2.b
    public View h(l92.a data, int i16) {
        o.g(data, "data");
        o0 o0Var = this.f317503d;
        m0 m0Var = this.f317502c;
        Context context = this.f317501b;
        return i16 != 1 ? i16 != 2 ? i16 != 5 ? i16 != 6 ? new View(context) : new db2.a(context, m0Var, o0Var) : new db2.b(context, m0Var, o0Var) : new u(context, m0Var, o0Var) : new gb2.d(context, m0Var, o0Var);
    }

    @Override // oa2.b
    public String l() {
        return "MicFullNormalRatioAdapter";
    }
}

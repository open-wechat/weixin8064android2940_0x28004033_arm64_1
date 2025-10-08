package oa2;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.o;
import wa2.m0;
import wa2.o0;

/* loaded from: classes3.dex */
public final class k extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, m0 pluginAbility, o0 service) {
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
            iVar.l(iVar instanceof hb2.j ? be2.a.f14705i : be2.a.f14709p, b(i16));
        }
    }

    @Override // oa2.b
    public View h(l92.a data, int i16) {
        o.g(data, "data");
        o0 o0Var = this.f317503d;
        m0 m0Var = this.f317502c;
        Context context = this.f317501b;
        return i16 != 1 ? i16 != 2 ? i16 != 4 ? i16 != 5 ? i16 != 6 ? new View(context) : new bb2.d(context, m0Var, o0Var) : new bb2.a(context, m0Var, o0Var) : new hb2.j(context, m0Var, o0Var) : new hb2.b(context, m0Var, o0Var) : new hb2.a(context, m0Var, o0Var);
    }

    @Override // oa2.b
    public String i(l92.a data) {
        o.g(data, "data");
        String strI = super.i(data);
        l92.h hVar = data.f296807b;
        return strI + (hVar.f296838h ? hVar.toString() : "");
    }

    @Override // oa2.b
    public String l() {
        return "CrossRoomPkRatioAdapter";
    }
}

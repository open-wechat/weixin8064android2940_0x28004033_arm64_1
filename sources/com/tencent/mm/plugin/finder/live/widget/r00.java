package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import wq4.fv6;
import wq4.gk1;
import wq4.hk1;
import wq4.ok1;
import wq4.qx2;
import wq4.uy0;

/* loaded from: classes3.dex */
public final class r00 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f112976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ok1 f112977e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gk1 f112978f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qx2 f112979g;

    public r00(k20 k20Var, ok1 ok1Var, gk1 gk1Var, qx2 qx2Var) {
        this.f112976d = k20Var;
        this.f112977e = ok1Var;
        this.f112978f = gk1Var;
        this.f112979g = qx2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fv6 fv6Var;
        k20 k20Var = this.f112976d;
        k20Var.f112261J = true;
        ok1 ok1Var = this.f112977e;
        uy0 uy0Var = (uy0) ok1Var.getCustom(21);
        String string = null;
        String string2 = uy0Var != null ? uy0Var.getString(1) : null;
        if (string2 == null || string2.length() == 0) {
            gk1 gk1Var = this.f112978f;
            if (gk1Var != null) {
                string = gk1Var.getString(3);
            }
        } else {
            uy0 uy0Var2 = (uy0) ok1Var.getCustom(21);
            if (uy0Var2 != null) {
                string = uy0Var2.getString(1);
            }
        }
        n00 n00Var = k20.R;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = k20Var.f112264c;
        Context context = k20Var.f112262a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        gk1 gk1Var2 = this.f112978f;
        ok1 ok1Var2 = this.f112977e;
        String string3 = ok1Var2.getString(4);
        if (string3 == null) {
            string3 = "";
        }
        com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
        boolean zA = n00Var.a(ok1Var);
        String str = (!n00Var.a(ok1Var) ? string == null : (fv6Var = (fv6) ok1Var.getCustom(18)) == null || (string = fv6Var.getString(4)) == null) ? string : "";
        Context context2 = k20Var.f112262a.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        hk1 hk1Var = ((zd2.v0) k20Var.f112264c.P0(zd2.v0.class)).S5;
        n00Var.b(iVar, context, gk1Var2, ok1Var2, string3, b3Var.g(zA, 7, str, context2, hk1Var != null ? hk1Var.getInteger(5) : -1), new q00(this.f112979g, k20Var), ((zd2.v0) k20Var.f112264c.P0(zd2.v0.class)).D2);
    }
}

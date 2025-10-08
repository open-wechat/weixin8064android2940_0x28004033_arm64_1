package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes3.dex */
public final class y10 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f109069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h21.b5 f109070e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f109071f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qd2.b0 f109072g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y10(kotlin.jvm.internal.h0 h0Var, h21.b5 b5Var, Context context, qd2.b0 b0Var) {
        super(0);
        this.f109069d = h0Var;
        this.f109070e = b5Var;
        this.f109071f = context;
        this.f109072g = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        ((qp2.f) this.f109069d.f292782d).b();
        oh5.f0 f0Var = oh5.f0.f319900a;
        qd2.b0 b0Var = this.f109072g;
        Context context = this.f109071f;
        oh5.f0 f0Var2 = null;
        h21.b5 b5Var = this.f109070e;
        if (b5Var != null && (str = b5Var.field_nickname) != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null) {
                com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                aVar.f198335s = context.getString(R.string.m3r, str);
                aVar.A = false;
                aVar.f198338v = context.getString(R.string.m3p);
                aVar.f198339w = context.getString(R.string.m3q);
                aVar.E = new w10(context, b0Var);
                aVar.F = x10.f108940d;
                com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
                g0Var.e(aVar);
                com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
                if (a0Var != null) {
                    a0Var.a(g0Var.f198412r);
                }
                g0Var.show();
                f0Var2 = f0Var;
            }
        }
        if (f0Var2 == null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            FinderJumpInfo info = b0Var.f335569v;
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(info, "info");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(info);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
        return f0Var;
    }
}

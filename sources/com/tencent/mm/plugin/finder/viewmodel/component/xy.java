package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class xy extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ry f128339d;

    /* renamed from: e */
    public final /* synthetic */ Context f128340e;

    /* renamed from: f */
    public final /* synthetic */ int f128341f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy(ry ryVar, Context context, int i16) {
        super(0);
        this.f128339d = ryVar;
        this.f128340e = context;
        this.f128341f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("[goVerify] ");
        ry ryVar = this.f128339d;
        sb6.append(ryVar);
        sb6.append(" \u89c6\u9891\u53f7=");
        k12.b bVar = k12.b.f285577e;
        sb6.append(bVar.m0());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PublishSecurityCheck", sb6.toString(), null);
        kotlin.jvm.internal.m0.c(az.f125794b).remove(ryVar.f127706a);
        boolean zL3 = com.tencent.mm.storage.d3.L3(ryVar.f127706a);
        Context context = this.f128340e;
        int i16 = this.f128341f;
        if (zL3) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
            Resources resources = context.getResources();
            String string = i16 == 1 ? resources.getString(R.string.le8) : resources.getString(R.string.le9);
            kotlin.jvm.internal.o.d(string);
            r1Var.g(string);
            r1Var.a(true);
            r1Var.n(context.getString(R.string.le_));
            r1Var.j(context.getString(R.string.sg));
            r1Var.l(new wy(ryVar, context));
            r1Var.o();
        } else {
            if (bVar.m0().length() > 0) {
                com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(context);
                Resources resources2 = context.getResources();
                String string2 = i16 == 1 ? resources2.getString(R.string.le8) : resources2.getString(R.string.le9);
                kotlin.jvm.internal.o.d(string2);
                r1Var2.g(string2);
                r1Var2.a(true);
                r1Var2.n(context.getString(R.string.le_));
                r1Var2.j(context.getString(R.string.sg));
                r1Var2.l(new ty(ryVar, context));
                r1Var2.o();
            } else {
                String string3 = context.getString(i16 == 1 ? R.string.le3 : R.string.le4);
                kotlin.jvm.internal.o.d(string3);
                com.tencent.mm.plugin.finder.assist.q1.f97009a.a(context, context.getString(R.string.crv), string3, context.getString(R.string.crr), context.getString(R.string.crl), new uy(context), vy.f128139d, null);
            }
        }
        return oh5.f0.f319900a;
    }
}

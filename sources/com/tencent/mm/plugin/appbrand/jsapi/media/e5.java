package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class e5 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76942a;

    /* renamed from: b */
    public final /* synthetic */ int f76943b;

    /* renamed from: c */
    public final /* synthetic */ g5 f76944c;

    /* renamed from: d */
    public final /* synthetic */ boolean f76945d;

    public e5(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, g5 g5Var, boolean z16) {
        this.f76942a = lVar;
        this.f76943b = i16;
        this.f76944c = g5Var;
        this.f76945d = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        wd1.g1 g1Var;
        y yVar = (y) obj;
        boolean z16 = yVar instanceof w;
        g5 g5Var = this.f76944c;
        int i16 = this.f76943b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76942a;
        if (z16) {
            String str = ((w) yVar).f77256a;
            if (str == null) {
                str = "";
            }
            lVar.a(i16, g5Var.o("fail ".concat(str)));
        } else if (yVar instanceof x) {
            if (lVar.isRunning()) {
                boolean z17 = this.f76945d;
                if (z17) {
                    g1Var = new wd1.g1(lVar.getF139119d());
                    g1Var.setMessage(lVar.getF139119d().getString(R.string.kc));
                    g1Var.setCanceledOnTouchOutside(false);
                    wd1.g2 dialogContainer = lVar.getDialogContainer();
                    if (dialogContainer != null) {
                        dialogContainer.b(g1Var);
                    }
                } else {
                    g1Var = null;
                }
                ma5.g gVarC = ma5.h.c(((x) yVar).f77272a.get(0));
                gVarC.H(new z4(lVar, z17));
                gVarC.K(new a5(lVar, i16, g5Var, yVar));
                gVarC.s(new b5(g1Var)).p(new d5(g1Var));
            }
        } else if (kotlin.jvm.internal.o.b(yVar, v.f77244a)) {
            lVar.a(i16, g5Var.o("fail user canceled"));
        }
        return oh5.f0.f319900a;
    }
}

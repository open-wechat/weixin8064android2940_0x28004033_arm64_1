package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class a1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f163021a;

    /* renamed from: b */
    public final /* synthetic */ BindGuardianUI f163022b;

    /* renamed from: c */
    public final /* synthetic */ String f163023c;

    /* renamed from: d */
    public final /* synthetic */ int f163024d;

    public a1(com.tencent.mm.ui.widget.dialog.r3 r3Var, BindGuardianUI bindGuardianUI, String str, int i16) {
        this.f163021a = r3Var;
        this.f163022b = bindGuardianUI;
        this.f163023c = str;
        this.f163024d = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f163021a.dismiss();
        int i16 = fVar.f66521b;
        BindGuardianUI bindGuardianUI = this.f163022b;
        if (i16 == 0 && fVar.f66520a == 0) {
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            BindGuardianUI bindGuardianUI2 = this.f163022b;
            String str = this.f163023c;
            String str2 = bindGuardianUI.getString(R.string.jqi) + bindGuardianUI.getString(R.string.jra);
            String string = bindGuardianUI.getString(R.string.ya);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            ((dz0.w6) f5Var).vg(bindGuardianUI2, str, str2, true, string, new z0(bindGuardianUI, this.f163023c, this.f163024d, fVar), null);
        } else {
            BindGuardianUI.K6(bindGuardianUI, fVar.f66522c);
        }
        return oh5.f0.f319900a;
    }
}

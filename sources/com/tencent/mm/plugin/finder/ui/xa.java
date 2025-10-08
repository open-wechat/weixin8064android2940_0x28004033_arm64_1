package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import wq4.al2;
import wq4.gt0;
import wq4.il4;

/* loaded from: classes2.dex */
public final class xa implements bw.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ab f122243a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.h3 f122244b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f122245c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPostAtUI f122246d;

    public xa(ab abVar, androidx.recyclerview.widget.h3 h3Var, int i16, FinderPostAtUI finderPostAtUI) {
        this.f122243a = abVar;
        this.f122244b = h3Var;
        this.f122245c = i16;
        this.f122246d = finderPostAtUI;
    }

    @Override // bw.i1
    public void onResult(Object obj) {
        Boolean bool = (Boolean) obj;
        int i16 = FinderPostAtUI.A;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostAtUI", "privacy result " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue()) {
            this.f122243a.v(this.f122244b, this.f122245c);
            FinderPostAtUI finderPostAtUI = this.f122246d;
            if (finderPostAtUI.f120994w == 0) {
                return;
            }
            AppCompatActivity context = finderPostAtUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = (jz) d05.z.f207384a.a(context).e(jz.class);
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ap.i iVar = (ap.i) mVarC;
            AppCompatActivity context2 = finderPostAtUI.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            String strE = np2.c.e(context2);
            il4 il4Var = new il4();
            il4Var.set(0, 1);
            gt0 gt0Var = new gt0();
            gt0Var.set(0, Long.valueOf(finderPostAtUI.f120994w));
            il4Var.set(1, j42.b.a(gt0Var));
            ap.m0.c(iVar, al2VarJ3, strE, il4Var, new ua(finderPostAtUI), new wa(finderPostAtUI));
        }
    }
}

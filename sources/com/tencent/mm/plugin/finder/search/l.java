package com.tencent.mm.plugin.finder.search;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import wq4.al2;
import wq4.gt0;
import wq4.il4;
import wq4.wl2;

/* loaded from: classes2.dex */
public final class l implements bw.i1 {

    /* renamed from: a */
    public final /* synthetic */ FinderContactSearchIncludeFollowUI f118314a;

    /* renamed from: b */
    public final /* synthetic */ wl2 f118315b;

    /* renamed from: c */
    public final /* synthetic */ int f118316c;

    public l(FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI, wl2 wl2Var, int i16) {
        this.f118314a = finderContactSearchIncludeFollowUI;
        this.f118315b = wl2Var;
        this.f118316c = i16;
    }

    @Override // bw.i1
    public void onResult(Object obj) {
        Boolean bool = (Boolean) obj;
        int i16 = FinderContactSearchIncludeFollowUI.F;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContactSearchIncludeFollowUI", "privacy result " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI = this.f118314a;
        if (zBooleanValue) {
            finderContactSearchIncludeFollowUI.O6(this.f118315b, this.f118316c);
        }
        if (finderContactSearchIncludeFollowUI.f118067u == 0) {
            return;
        }
        AppCompatActivity context = finderContactSearchIncludeFollowUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = (jz) d05.z.f207384a.a(context).e(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ap.i iVar = (ap.i) mVarC;
        AppCompatActivity context2 = finderContactSearchIncludeFollowUI.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        String strE = np2.c.e(context2);
        il4 il4Var = new il4();
        il4Var.set(0, 1);
        gt0 gt0Var = new gt0();
        gt0Var.set(0, Long.valueOf(finderContactSearchIncludeFollowUI.f118067u));
        il4Var.set(1, j42.b.a(gt0Var));
        ap.m0.c(iVar, al2VarJ3, strE, il4Var, new i(finderContactSearchIncludeFollowUI), new k(finderContactSearchIncludeFollowUI));
    }
}

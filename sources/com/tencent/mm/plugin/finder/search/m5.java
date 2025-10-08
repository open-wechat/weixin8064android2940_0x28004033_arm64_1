package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.sdk.platformtools.x8;
import g32.x6;
import java.util.List;

/* loaded from: classes6.dex */
public final class m5 implements q35.l {

    /* renamed from: d */
    public final /* synthetic */ t5 f118343d;

    public m5(t5 t5Var) {
        this.f118343d = t5Var;
    }

    @Override // q35.l
    public final void p2(String str, String str2, List list, q35.n nVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchSuggestion", "totalText :" + str + " inEditText:" + str2 + " tagList.size:" + list.size() + " textChangeStatus:" + nVar, null);
        t5 t5Var = this.f118343d;
        if (!x8.K0(t5Var.f118449m) && kotlin.jvm.internal.o.b(wk5.n0.q0(t5Var.f118449m).toString(), str2)) {
            t5Var.b();
            return;
        }
        t5Var.f118448i = str2;
        if (x8.K0(str2)) {
            q5 q5Var = t5Var.f118447h;
            q5Var.f118390d = null;
            q5Var.notifyDataSetChanged();
            t5Var.a();
            return;
        }
        rg0.j1.d().d(t5Var.f118450n);
        kotlin.jvm.internal.o.d(str2);
        t5Var.f118450n = new x6(str2);
        rg0.j1.d().g(t5Var.f118450n);
    }
}

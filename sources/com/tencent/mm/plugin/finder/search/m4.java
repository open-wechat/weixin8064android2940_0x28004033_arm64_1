package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.List;

/* loaded from: classes6.dex */
public final class m4 implements q35.l {

    /* renamed from: d */
    public final /* synthetic */ t4 f118342d;

    public m4(t4 t4Var) {
        this.f118342d = t4Var;
    }

    @Override // q35.l
    public final void p2(String str, String str2, List list, q35.n nVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchSuggestion", "totalText :" + str + " inEditText:" + str2 + " tagList.size:" + list.size() + " textChangeStatus:" + nVar, null);
        t4 t4Var = this.f118342d;
        if (!x8.K0(t4Var.f118440l) && kotlin.jvm.internal.o.b(wk5.n0.q0(t4Var.f118440l).toString(), str2)) {
            t4Var.b();
            return;
        }
        t4Var.f118439k = str2;
        if (x8.K0(str2)) {
            t4Var.f118438j = null;
            q4 q4Var = t4Var.f118437i;
            q4Var.f118388d = null;
            q4Var.notifyDataSetChanged();
            t4Var.a();
            return;
        }
        zo.s0 s0Var = t4Var.f118441m;
        if (s0Var != null) {
            s0Var.e();
        }
        kotlin.jvm.internal.o.d(str2);
        com.tencent.mm.protobuf.g gVar = t4Var.f118438j;
        MMActivity context = t4Var.f118429a;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        zo.s0 s0Var2 = new zo.s0(str2, gVar, t4Var.f118431c, jzVar != null ? jzVar.J3() : null);
        t4Var.f118441m = s0Var2;
        ah0.v.S(s0Var2.j(), new l4(t4Var, str2));
    }
}

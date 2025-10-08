package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class u extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f127955a;

    /* renamed from: b */
    public final /* synthetic */ String f127956b;

    public u(c75.s0 s0Var, String str) {
        this.f127955a = s0Var;
        this.f127956b = str;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            c75.s0 s0Var = this.f127955a;
            String username = ((x) s0Var.f20435i).f128233d.getUsername();
            if (username == null) {
                username = "";
            }
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            ah0.v.J(null, new t(username, jzVar != null ? jzVar.J3() : null, this.f127956b));
        }
    }
}

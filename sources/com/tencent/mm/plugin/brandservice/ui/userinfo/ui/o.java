package com.tencent.mm.plugin.brandservice.ui.userinfo.ui;

import android.content.Intent;
import android.view.View;
import c75.u;
import com.google.android.gms.common.Scopes;
import wq4.jl;

/* loaded from: classes4.dex */
public final class o implements u {
    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        a data = (a) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        if (data.f89190e) {
            return;
        }
        Intent intent = new Intent();
        jl jlVar = data.f89189d;
        String str = jlVar.f402500g;
        if (str == null) {
            str = "";
        }
        intent.putExtra("Contact_User", str);
        String str2 = jlVar.f402501h;
        intent.putExtra("Contact_Nick", str2 != null ? str2 : "");
        oq4.l.j(itemView.getContext(), Scopes.PROFILE, ".ui.newbizinfo.NewBizInfoSettingUI", intent, null);
    }
}

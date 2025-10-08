package com.tencent.mm.plugin.finder.ui.at;

import android.view.View;
import com.tencent.mm.storage.d3;

/* loaded from: classes.dex */
public final class i implements c75.u {

    /* renamed from: d */
    public final /* synthetic */ k f121217d;

    public i(k kVar) {
        this.f121217d = kVar;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        s data = (s) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        if (data.f121235f != 4) {
            k kVar = this.f121217d;
            d3 d3Var = data.f121234e;
            String strD = kVar.D(d3Var);
            String strH1 = d3Var.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            kVar.dismiss();
            kVar.f121220s.a(strD, strH1);
        }
    }
}

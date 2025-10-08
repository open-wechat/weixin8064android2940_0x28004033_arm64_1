package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import wq4.al2;

/* loaded from: classes9.dex */
public final class e implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ ug2.b f114711d;

    /* renamed from: e */
    public final /* synthetic */ f f114712e;

    public e(ug2.b bVar, f fVar) {
        this.f114711d = bVar;
        this.f114712e = fVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        String string;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return;
        }
        int i17 = i16 - iX;
        ug2.b bVar = this.f114711d;
        Object obj = bVar.f372831e.get(i17);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        sf2.j5 j5Var = (sf2.j5) obj;
        f fVar = this.f114712e;
        al2 al2Var = fVar.f114727f;
        if (al2Var == null || (string = al2Var.getString(2)) == null) {
            string = "";
        }
        sg2.e eVar = fVar.f114726e;
        if (eVar != null) {
            sg2.e.d(eVar, j5Var, i16, i17, view, bVar.f372831e, string, 4, null, null, null, 0L, 1920, null);
        }
    }
}

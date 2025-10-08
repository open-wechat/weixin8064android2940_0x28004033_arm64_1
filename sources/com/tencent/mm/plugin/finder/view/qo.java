package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class qo implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ to f124868d;

    public qo(to toVar) {
        this.f124868d = toVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
        no noVar = (no) obj;
        to toVar = this.f124868d;
        toVar.getClass();
        ArrayList arrayList = toVar.f125099d;
        if (i16 != arrayList.size() - 1) {
            toVar.f125097b.invoke(Integer.valueOf(noVar.f124689d));
            com.tencent.mm.ui.widget.dialog.v1 v1Var = toVar.f125098c;
            if (v1Var != null) {
                v1Var.o();
            }
        } else {
            com.tencent.mm.ui.widget.dialog.v1 v1Var2 = toVar.f125098c;
            ap apVar = toVar.f125101f;
            apVar.f198375d = v1Var2;
            if (v1Var2 != null) {
                v1Var2.h(apVar);
            }
        }
        arrayList.size();
    }
}

package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class tm implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ wm f125094d;

    public tm(wm wmVar) {
        this.f125094d = wmVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
        qm qmVar = (qm) obj;
        wm wmVar = this.f125094d;
        wmVar.getClass();
        ArrayList arrayList = wmVar.f125282g;
        int size = arrayList.size() - 1;
        pm pmVar = wmVar.f125280e;
        if (i16 != size) {
            ((em) pmVar).d(qmVar.f124866d);
        } else {
            em emVar = (em) pmVar;
            emVar.b().h(emVar.f124133f);
        }
        arrayList.size();
    }
}

package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.a80;
import wq4.jy2;
import wq4.qs3;

/* loaded from: classes.dex */
public final class ii implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ki f124359d;

    public ii(ki kiVar) {
        this.f124359d = kiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.ArrayList] */
    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        Object next;
        ?? linkedList;
        LinkedList list;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
        ki kiVar = this.f124359d;
        em emVar = (em) kiVar;
        emVar.getClass();
        Object obj2 = ((gi) obj).f124252d;
        qs3 qs3Var = (qs3) obj2;
        if (qs3Var.getInteger(1) == 7) {
            com.tencent.mm.ui.widget.dialog.v1 v1VarB = emVar.b();
            wm wmVar = emVar.f124132e;
            v1VarB.h(wmVar);
            Iterator it = emVar.f124503c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((qs3) ((gi) next).f124252d).getInteger(1) == 7) {
                        break;
                    }
                }
            }
            gi giVar = (gi) next;
            if (giVar != null) {
                qs3 qs3Var2 = (qs3) giVar.f124252d;
                jy2 jy2Var = (jy2) qs3Var2.getCustom(2);
                if (jy2Var == null || (list = jy2Var.getList(2)) == null) {
                    linkedList = new LinkedList();
                } else {
                    linkedList = new ArrayList(ph5.d0.q(list, 10));
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        linkedList.add(Integer.valueOf(((a80) it5.next()).getInteger(1)));
                    }
                }
                wmVar.getClass();
                ArrayList arrayList = wmVar.f125282g;
                arrayList.clear();
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
                Iterator it6 = linkedList.iterator();
                while (it6.hasNext()) {
                    arrayList2.add(new qm(((Number) it6.next()).intValue()));
                }
                arrayList.addAll(arrayList2);
                arrayList.add(new qm(0));
                WxRecyclerAdapter wxRecyclerAdapter = wmVar.f125283h;
                if (wxRecyclerAdapter != null) {
                    wxRecyclerAdapter.notifyDataSetChanged();
                }
                jy2 jy2Var2 = (jy2) qs3Var2.getCustom(2);
                emVar.f124133f.f124772h = jy2Var2 != null ? jy2Var2.getInteger(0) : 0;
            }
        } else {
            emVar.f124131d.invoke(obj2, 0);
        }
        if (qs3Var.getInteger(1) != 7) {
            kiVar.b().o();
        }
    }
}

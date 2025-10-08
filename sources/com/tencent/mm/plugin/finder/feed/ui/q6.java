package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class q6 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ y6 f104651d;

    public q6(y6 y6Var) {
        this.f104651d = y6Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        sf2.f5 f5Var = (sf2.f5) holder.f20435i;
        kotlin.jvm.internal.o.d(f5Var);
        y6 y6Var = this.f104651d;
        y6Var.getClass();
        List listC = ph5.b0.c(new k6(f5Var));
        FTSSearchView fTSSearchView = y6Var.f104922q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        String inEditTextQuery = fTSSearchView.getFtsEditText().getInEditTextQuery();
        FTSSearchView fTSSearchView2 = y6Var.f104922q;
        if (fTSSearchView2 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().n(inEditTextQuery, listC);
        LinkedList linkedList = new LinkedList();
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            String string = ((k6) it.next()).f104472d.f355352d.getString(0);
            if (string == null) {
                string = "";
            }
            linkedList.add(string);
        }
        y6Var.f104912d.hideVKB();
        kotlin.jvm.internal.o.d(inEditTextQuery);
        y6Var.f104913e.i(inEditTextQuery, linkedList);
    }
}

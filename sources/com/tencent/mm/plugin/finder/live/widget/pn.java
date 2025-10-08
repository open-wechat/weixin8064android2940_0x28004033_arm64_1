package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.th1;

/* loaded from: classes3.dex */
public final class pn implements RecyclerView.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ un f112836d;

    public pn(un unVar) {
        this.f112836d = unVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void V1(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void h2(View view) {
        th1 th1Var;
        FinderContact finderContact;
        String username;
        kotlin.jvm.internal.o.g(view, "view");
        un unVar = this.f112836d;
        int iT0 = unVar.f113327d.t0(view);
        if (unVar.f113329f.size() <= iT0 || (th1Var = ((ga2.e) unVar.f113329f.get(iT0)).f236964d) == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null || (username = finderContact.getUsername()) == null) {
            return;
        }
        unVar.f113333j.add(username);
    }
}

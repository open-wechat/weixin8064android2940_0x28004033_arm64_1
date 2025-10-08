package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.th1;

/* loaded from: classes3.dex */
public final class jn implements RecyclerView.a {

    /* renamed from: d */
    public final /* synthetic */ mn f112223d;

    public jn(mn mnVar) {
        this.f112223d = mnVar;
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
        mn mnVar = this.f112223d;
        int iT0 = mnVar.f112515f.t0(view);
        if (mnVar.f112517h.size() <= iT0 || (th1Var = ((ga2.e) mnVar.f112517h.get(iT0)).f236964d) == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null || (username = finderContact.getUsername()) == null) {
            return;
        }
        mnVar.f112524r.add(username);
    }
}

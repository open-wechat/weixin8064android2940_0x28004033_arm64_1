package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes.dex */
public final class s1 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ FinderBlockListSearchUI f122056d;

    public s1(FinderBlockListSearchUI finderBlockListSearchUI) {
        this.f122056d = finderBlockListSearchUI;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX >= 0) {
            FinderBlockListSearchUI finderBlockListSearchUI = this.f122056d;
            if (iX < finderBlockListSearchUI.f120830s.size()) {
                FinderContact finderContact = ((sf2.i0) finderBlockListSearchUI.f120830s.get(iX)).f355403d;
                if (!com.tencent.mm.storage.d3.L3(finderContact.getUsername())) {
                    com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    String username = finderContact.getUsername();
                    AppCompatActivity context = finderBlockListSearchUI.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    j0Var.Ye(username, context);
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("finder_username", finderContact.getUsername());
                com.tencent.mm.plugin.finder.assist.j0 j0Var2 = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                Context context2 = holder.f20431e;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                j0Var2.pe(context2, intent);
            }
        }
    }
}

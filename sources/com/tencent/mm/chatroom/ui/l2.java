package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f61354d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f61355e;

    public l2(n2 n2Var, com.tencent.mm.storage.d3 d3Var) {
        this.f61354d = n2Var;
        this.f61355e = d3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/GroupAdminMemberViewHolder$fillContent$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n2 n2Var = this.f61354d;
        k2 k2Var = n2Var.f61401f;
        if (k2Var != null) {
            com.tencent.mm.storage.d3 d3Var = this.f61355e;
            String strH1 = d3Var.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            GroupAdminManagerUI groupAdminManagerUI = (GroupAdminManagerUI) k2Var;
            String string = groupAdminManagerUI.getContext().getString(R.string.lnr, n2.h(n2Var, d3Var));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) groupAdminManagerUI.getContext(), 1, true);
            i1Var.q(string, 17, 0);
            i1Var.f198461i = new f2(groupAdminManagerUI);
            i1Var.f198469q = new g2(groupAdminManagerUI, strH1);
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/GroupAdminMemberViewHolder$fillContent$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

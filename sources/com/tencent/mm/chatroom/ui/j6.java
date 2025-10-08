package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l6 f61319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f61320e;

    public j6(l6 l6Var, com.tencent.mm.storage.d3 d3Var) {
        this.f61319d = l6Var;
        this.f61320e = d3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/RoomFollowMemberViewHolder$fillContent$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l6 l6Var = this.f61319d;
        i6 i6Var = l6Var.f61362f;
        if (i6Var != null) {
            com.tencent.mm.storage.d3 d3Var = this.f61320e;
            String strH1 = d3Var.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            i6Var.M0(strH1, l6.h(l6Var, d3Var));
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/RoomFollowMemberViewHolder$fillContent$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

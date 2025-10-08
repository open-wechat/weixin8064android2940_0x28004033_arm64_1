package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GroupAdminManagerUI f61084d;

    public a2(GroupAdminManagerUI groupAdminManagerUI) {
        this.f61084d = groupAdminManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/GroupAdminManagerUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d90.e1 e1Var = (d90.e1) bv4.n0.c(d90.e1.class);
        GroupAdminManagerUI groupAdminManagerUI = this.f61084d;
        String string = groupAdminManagerUI.getString(R.string.lns);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        GroupAdminManagerUI groupAdminManagerUI2 = this.f61084d;
        String str = groupAdminManagerUI2.f60816f;
        kotlin.jvm.internal.o.d(str);
        Intent intentDa = ((c90.r0) e1Var).da(groupAdminManagerUI, string, str, groupAdminManagerUI2.f60818h, groupAdminManagerUI2.f60819i, false);
        intentDa.putExtra("block_contact", nt0.w1.s());
        int i16 = GroupAdminManagerUI.f60814r;
        intentDa.putExtra("max_limit_num", 3 - groupAdminManagerUI2.f60818h.size());
        intentDa.putExtra("too_many_member_tip_string", groupAdminManagerUI2.getString(R.string.lno));
        intentDa.putExtra("too_many_member_tip_ok_string", groupAdminManagerUI2.getString(R.string.vi));
        groupAdminManagerUI2.startActivityForResult(intentDa, 0);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/GroupAdminManagerUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

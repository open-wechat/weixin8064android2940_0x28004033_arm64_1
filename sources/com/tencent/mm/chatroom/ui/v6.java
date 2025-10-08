package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class v6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomSpecialFollowMemberManagerUI f61581d;

    public v6(RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI) {
        this.f61581d = roomSpecialFollowMemberManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/RoomSpecialFollowMemberManagerUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d90.e1 e1Var = (d90.e1) bv4.n0.c(d90.e1.class);
        RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI = this.f61581d;
        String string = roomSpecialFollowMemberManagerUI.getString(R.string.lns);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI2 = this.f61581d;
        String str = roomSpecialFollowMemberManagerUI2.f60920f;
        kotlin.jvm.internal.o.d(str);
        Intent intentDa = ((c90.r0) e1Var).da(roomSpecialFollowMemberManagerUI, string, str, roomSpecialFollowMemberManagerUI2.f60925n, roomSpecialFollowMemberManagerUI2.f60926o, true);
        intentDa.putExtra("block_contact", nt0.w1.s());
        s6 s6Var = RoomSpecialFollowMemberManagerUI.f60918v;
        intentDa.putExtra("max_limit_num", s6Var.a() - roomSpecialFollowMemberManagerUI2.f60925n.size());
        intentDa.putExtra("too_many_member_tip_string", roomSpecialFollowMemberManagerUI2.getString(R.string.i6k, String.valueOf(s6Var.a())));
        intentDa.putExtra("too_many_member_tip_ok_string", roomSpecialFollowMemberManagerUI2.getString(R.string.f46425vi));
        int i16 = GroupAdminManagerUI.f60814r;
        roomSpecialFollowMemberManagerUI2.startActivityForResult(intentDa, 0);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/RoomSpecialFollowMemberManagerUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

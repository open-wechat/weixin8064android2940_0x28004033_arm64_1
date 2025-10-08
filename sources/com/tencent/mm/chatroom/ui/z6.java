package com.tencent.mm.chatroom.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class z6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RoomSpecialFollowMemberManagerUI f61651a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedList f61652b;

    public z6(RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI, LinkedList linkedList) {
        this.f61651a = roomSpecialFollowMemberManagerUI;
        this.f61652b = linkedList;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        s6 s6Var = RoomSpecialFollowMemberManagerUI.f60918v;
        Object[] objArr = new Object[4];
        objArr[0] = 447;
        objArr[1] = Integer.valueOf(fVar.f66521b);
        objArr[2] = Integer.valueOf(fVar.f66520a);
        String str = fVar.f66522c;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomSpecialFollowMemberManagerUI", "scene type:%s errCode:%s, errType:%s, errMsg:%s", objArr);
        RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI = this.f61651a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = roomSpecialFollowMemberManagerUI.f60927p;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            RoomSpecialFollowMemberManagerUI.K6(roomSpecialFollowMemberManagerUI, this.f61652b);
            return null;
        }
        AppCompatActivity context = roomSpecialFollowMemberManagerUI.getContext();
        String str2 = fVar.f66522c;
        String string = roomSpecialFollowMemberManagerUI.getString(R.string.f49147k22);
        if (str2 == null) {
            str2 = string;
        }
        tw4.e1.r(context, str2, roomSpecialFollowMemberManagerUI.getString(R.string.f46545yv));
        return null;
    }
}

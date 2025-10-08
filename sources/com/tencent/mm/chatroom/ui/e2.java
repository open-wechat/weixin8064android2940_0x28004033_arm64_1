package com.tencent.mm.chatroom.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class e2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ GroupAdminManagerUI f61210a;

    /* renamed from: b */
    public final /* synthetic */ LinkedList f61211b;

    public e2(GroupAdminManagerUI groupAdminManagerUI, LinkedList linkedList) {
        this.f61210a = groupAdminManagerUI;
        this.f61211b = linkedList;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        GroupAdminManagerUI groupAdminManagerUI = this.f61210a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = groupAdminManagerUI.f60820m;
        if (r3Var != null && r3Var.isShowing()) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = groupAdminManagerUI.f60820m;
            kotlin.jvm.internal.o.d(r3Var2);
            r3Var2.dismiss();
        }
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            GroupAdminManagerUI.K6(groupAdminManagerUI, this.f61211b);
            return null;
        }
        if (fVar.f66524e.getType() != 889) {
            return null;
        }
        int i16 = GroupAdminManagerUI.f60814r;
        Object[] objArr = new Object[4];
        objArr[0] = 774;
        objArr[1] = Integer.valueOf(fVar.f66521b);
        objArr[2] = Integer.valueOf(fVar.f66520a);
        String str = fVar.f66522c;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GroupAdminManagerUI", "CgiOpenImAddChatRoomAdmin scene type:%s errCode:%s, errType:%s, errMsg:%s", objArr);
        AppCompatActivity context = groupAdminManagerUI.getContext();
        String str2 = fVar.f66522c;
        String string = groupAdminManagerUI.getString(R.string.d0);
        if (str2 == null) {
            str2 = string;
        }
        tw4.e1.r(context, str2, groupAdminManagerUI.getString(R.string.yv));
        return null;
    }
}

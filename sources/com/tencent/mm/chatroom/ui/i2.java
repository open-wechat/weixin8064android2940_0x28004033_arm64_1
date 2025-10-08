package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class i2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GroupAdminManagerUI f61288a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f61289b;

    public i2(GroupAdminManagerUI groupAdminManagerUI, String str) {
        this.f61288a = groupAdminManagerUI;
        this.f61289b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        GroupAdminManagerUI groupAdminManagerUI = this.f61288a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = groupAdminManagerUI.f60820m;
        if (r3Var != null && r3Var.isShowing()) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = groupAdminManagerUI.f60820m;
            kotlin.jvm.internal.o.d(r3Var2);
            r3Var2.dismiss();
        }
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            GroupAdminManagerUI.L6(groupAdminManagerUI, this.f61289b);
            return null;
        }
        if (fVar.f66524e.getType() != 259) {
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GroupAdminManagerUI", "scene type:%s errCode:%s, errType:%s, errMsg:%s", objArr);
        tw4.e1.r(groupAdminManagerUI.getContext(), groupAdminManagerUI.getString(R.string.bo6), groupAdminManagerUI.getString(R.string.f46545yv));
        return null;
    }
}

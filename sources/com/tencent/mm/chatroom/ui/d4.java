package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class d4 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f61190d;

    /* renamed from: e */
    public final /* synthetic */ ManagerRoomByWeworkUI f61191e;

    public d4(ManagerRoomByWeworkUI managerRoomByWeworkUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f61191e = managerRoomByWeworkUI;
        this.f61190d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.modelbase.n1 n1Var = this.f61190d;
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "dialog onCancel scene is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "dialog onCancel scene:%s", Integer.valueOf(n1Var.getType()));
        rg0.j1.d().d(n1Var);
        if (n1Var instanceof km.r) {
            this.f61191e.finish();
        }
    }
}

package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import com.google.android.gms.common.Scopes;

/* loaded from: classes7.dex */
public class t5 implements gr.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u5 f134539a;

    public t5(u5 u5Var) {
        this.f134539a = u5Var;
    }

    @Override // gr.f
    public boolean a(String str, String str2, String str3, int i16, String str4) {
        Intent intent = new Intent();
        u5 u5Var = this.f134539a;
        intent.putExtra("Contact_User", u5Var.f134551d.f134259t);
        intent.putExtra("Contact_Scene", 13);
        intent.putExtra("AntispamTicket", str3);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_set_default_chatonly, 2);
        oq4.l.j(u5Var.f134551d, Scopes.PROFILE, (com.tencent.mm.storage.d3.d4(u5Var.f134551d.f134259t) || iSa != 1) ? (com.tencent.mm.storage.d3.d4(u5Var.f134551d.f134259t) || iSa != 2 || nt0.b2.i() < ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_add_friends_without_choose_permission_threshold, 5000)) ? ".ui.SayHiWithSnsPermissionUI" : ".ui.SayHiWithSnsPermissionUI3" : ".ui.SayHiWithSnsPermissionUI2", intent, null);
        return true;
    }
}

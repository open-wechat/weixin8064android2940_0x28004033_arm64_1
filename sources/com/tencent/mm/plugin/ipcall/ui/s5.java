package com.tencent.mm.plugin.ipcall.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class s5 implements gr.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u5 f134532d;

    public s5(u5 u5Var) {
        this.f134532d = u5Var;
    }

    @Override // gr.e
    public void a(boolean z16, boolean z17, String str, String str2) {
        if (z16) {
            u5 u5Var = this.f134532d;
            u5Var.f134551d.f134257r.setVisibility(8);
            u5Var.f134551d.f134256q.setVisibility(8);
            IPCallUserProfileUI iPCallUserProfileUI = u5Var.f134551d;
            if (x8.K0(iPCallUserProfileUI.f134260u) || x8.K0(str) || str.endsWith("@stranger")) {
                return;
            }
            bz2.c cVarO0 = com.tencent.mm.plugin.ipcall.model.r.aa().O0(iPCallUserProfileUI.f134260u);
            if (cVarO0.systemRowid > 0) {
                cVarO0.field_wechatUsername = str;
                com.tencent.mm.plugin.ipcall.model.r.aa().update(cVarO0.systemRowid, cVarO0);
            }
        }
    }
}

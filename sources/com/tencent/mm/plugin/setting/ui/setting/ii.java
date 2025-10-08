package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class ii implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsNetStatUI f151671d;

    public ii(SettingsNetStatUI settingsNetStatUI) {
        this.f151671d = settingsNetStatUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((i50.s) ((j50.w) bv4.n0.c(j50.w.class))).getClass();
        com.tencent.mm.modelstat.d0 d0VarDa = com.tencent.mm.modelstat.w0.da();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        int iCurrentTimeMillis = (int) (((System.currentTimeMillis() / 86400000) * 86400000) / 86400000);
        com.tencent.mm.sdk.platformtools.t6 t6Var = d0VarDa.f67354f;
        synchronized (t6Var) {
            t6Var.f182507a.c(-1);
            t6Var.f182508b.clear();
            t6Var.f182510d.d();
            t6Var.f182511e.d();
            t6Var.f182516j = true;
        }
        d0VarDa.f67352d.delete("netstat", null, null);
        com.tencent.mm.modelstat.v vVar = new com.tencent.mm.modelstat.v();
        vVar.f67436c = iCurrentTimeMillis;
        vVar.f67435b = -1;
        d0VarDa.t0(vVar);
        SettingsNetStatUI settingsNetStatUI = this.f151671d;
        int i17 = SettingsNetStatUI.f151179g;
        settingsNetStatUI.M6();
    }
}

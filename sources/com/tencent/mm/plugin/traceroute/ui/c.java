package com.tencent.mm.plugin.traceroute.ui;

import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes10.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f165346d;

    public c(e eVar) {
        this.f165346d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f165346d;
        eVar.f165348d.f165310f.setEnabled(true);
        r3 r3Var = eVar.f165348d.f165316o;
        if (r3Var != null && r3Var.isShowing()) {
            eVar.f165348d.f165316o.dismiss();
        }
        NetworkDiagnoseAllInOneUI networkDiagnoseAllInOneUI = eVar.f165348d;
        networkDiagnoseAllInOneUI.f165309e = 6;
        networkDiagnoseAllInOneUI.K6();
    }
}

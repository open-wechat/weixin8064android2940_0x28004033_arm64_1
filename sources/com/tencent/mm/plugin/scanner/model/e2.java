package com.tencent.mm.plugin.scanner.model;

import android.os.Bundle;
import com.tencent.mm.plugin.scanner.ui.BaseScanUI;

/* loaded from: classes13.dex */
public final class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f149521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xn3.z f149522e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g2 f149523f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c2 f149524g;

    public e2(y yVar, xn3.z zVar, g2 g2Var, c2 c2Var) {
        this.f149521d = yVar;
        this.f149522e = zVar;
        this.f149523f = g2Var;
        this.f149524g = c2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseScanUI baseScanUI = (BaseScanUI) this.f149521d;
        if (baseScanUI.isFinishing() || baseScanUI.isDestroyed()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("template_type", 1);
        xn3.z zVar = this.f149522e;
        bundle.putString("req_key", zVar.f425607i);
        bundle.putString("enter_session", l2.f149651b);
        bundle.putString("tab_session", l2.e(1));
        bundle.putString("scan_session", l2.d(1));
        bundle.putString("detect_session", String.valueOf(zVar.f425600b));
        bundle.putString("scanTabMerge", "1");
        if (zVar.f425599a == 3) {
            bundle.putFloat("fixed_dialog_height_rate", 0.75f);
            rg0.j1.d().g(new e0(ph5.c0.d(zVar.f425607i), true, null, 4, null));
        }
        baseScanUI.getClass();
        an3.j0 j0VarB = an3.n0.b(baseScanUI, bundle, this.f149523f.f149548a);
        c2 c2Var = this.f149524g;
        if (c2Var != null) {
            c2Var.a(j0VarB);
        }
    }
}

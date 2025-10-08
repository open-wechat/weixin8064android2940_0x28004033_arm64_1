package com.tencent.mm.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes9.dex */
public class l6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface f195914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m6 f195915e;

    public l6(m6 m6Var, DialogInterface dialogInterface) {
        this.f195915e = m6Var;
        this.f195914d = dialogInterface;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zF = nt0.n8.b().F();
        m6 m6Var = this.f195915e;
        if (zF) {
            Intent intent = new Intent();
            intent.putExtra("had_detected_no_sdcard_space", true);
            oq4.l.j(m6Var.f195948d.f195460a, "clean", ".ui.CleanUI", intent, null);
        } else {
            tw4.u7.k(m6Var.f195948d.f195460a, null);
        }
        this.f195914d.dismiss();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(282L, 1L, 1L, false);
    }
}

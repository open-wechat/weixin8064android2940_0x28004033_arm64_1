package com.tencent.mm.ui;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes9.dex */
public class h6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface f195626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i6 f195627e;

    public h6(i6 i6Var, DialogInterface dialogInterface) {
        this.f195627e = i6Var;
        this.f195626d = dialogInterface;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zF = nt0.n8.b().F();
        i6 i6Var = this.f195627e;
        if (zF) {
            Intent intent = new Intent();
            intent.putExtra("had_detected_no_sdcard_space", true);
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
            oq4.l.j(i6Var.f195736d.f195460a, "clean", ".ui.CleanUI", intent, null);
        } else {
            tw4.u7.k(i6Var.f195736d.f195460a, null);
        }
        this.f195626d.dismiss();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(282L, 1L, 1L, false);
    }
}

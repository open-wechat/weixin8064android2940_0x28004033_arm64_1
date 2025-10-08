package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class c3 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fs2.c f68399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68400e;

    public c3(LaunchAAUI launchAAUI, fs2.c cVar) {
        this.f68400e = launchAAUI;
        this.f68399d = cVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        LaunchAAUI launchAAUI = this.f68400e;
        Dialog dialog = launchAAUI.f68337t1;
        if (dialog != null && dialog.isShowing()) {
            launchAAUI.f68337t1.dismiss();
        }
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(this.f68399d);
        launchAAUI.f68339u1 = false;
    }
}

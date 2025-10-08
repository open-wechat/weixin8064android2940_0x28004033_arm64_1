package com.tencent.mm.ui;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class gc implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f195531d;

    public gc(Activity activity) {
        this.f195531d = activity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 37L, 1L, true);
        Activity activity = this.f195531d;
        activity.finish();
        nb.c(activity);
    }
}
